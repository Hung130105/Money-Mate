-- ============================================================
--               SCRIPT HOÀN CHỈNH MONEY MATE
--       PostgreSQL 15+ | Đã sửa lỗi GENERATED COLUMN
-- ============================================================

-- 1. KÍCH HOẠT EXTENSION HỖ TRỢ UUID
-- ============================================================
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- 2. BẢNG: NGƯỜI DÙNG (USERS)
-- ============================================================
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash TEXT NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    timezone VARCHAR(50) DEFAULT 'Asia/Ho_Chi_Minh',
    currency VARCHAR(3) DEFAULT 'VND',
    deleted_at TIMESTAMPTZ NULL,        -- Soft delete
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 3. BẢNG: VÍ / TÀI KHOẢN (WALLETS)
-- ============================================================
CREATE TABLE wallets (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL CHECK (type IN ('CASH', 'CARD', 'E_WALLET', 'BANK')),
    currency VARCHAR(3) DEFAULT 'VND',
    current_balance DECIMAL(15,2) DEFAULT 0,
    deleted_at TIMESTAMPTZ NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 4. BẢNG: DANH MỤC (CATEGORIES) – HỖ TRỢ CHA-CON
-- ============================================================
CREATE TABLE categories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NULL REFERENCES users(id) ON DELETE CASCADE,  -- NULL = danh mục hệ thống
    parent_id UUID NULL REFERENCES categories(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(10) NOT NULL CHECK (type IN ('IN', 'OUT')),
    icon VARCHAR(50) DEFAULT '💰',
    is_system BOOLEAN DEFAULT FALSE,
    deleted_at TIMESTAMPTZ NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 5. BẢNG: GIAO DỊCH (TRANSACTIONS) - ĐÃ SỬA LỖI GENERATED COLUMN
-- ============================================================
-- Tạo bảng chính (Master Table) với Partition theo ngày
CREATE TABLE transactions (
    id UUID DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,               -- Logical FK (không ràng buộc cứng để tránh lỗi Partition)
    wallet_id UUID NOT NULL,             -- Logical FK
    category_id UUID NOT NULL,           -- Logical FK
    amount DECIMAL(15,2) NOT NULL CHECK (amount > 0),
    type VARCHAR(3) NOT NULL CHECK (type IN ('IN', 'OUT')),
    description TEXT,
    transaction_date DATE NOT NULL,
    
    -- ======== CỘT GENERATED ĐÃ SỬA ========
    -- Sử dụng EXTRACT + LPAD thay vì to_char để đảm bảo IMMUTABLE
    month_year VARCHAR(7) GENERATED ALWAYS AS (
        EXTRACT(YEAR FROM transaction_date)::text || '-' || LPAD(EXTRACT(MONTH FROM transaction_date)::text, 2, '0')
    ) STORED,
    -- ======================================
    
    recurring_rule JSONB NULL,           -- {"frequency": "monthly", "day": 15}
    metadata JSONB NULL,                 -- {"location": "Hanoi", "bill_image": "url"}
    deleted_at TIMESTAMPTZ NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id, transaction_date)   -- Bắt buộc phải có PK kèm Partition Key
) PARTITION BY RANGE (transaction_date);

-- Tạo Partition cụ thể cho tháng 6 và 7 năm 2026
CREATE TABLE transactions_2026_06 PARTITION OF transactions
    FOR VALUES FROM ('2026-06-01') TO ('2026-07-01');

CREATE TABLE transactions_2026_07 PARTITION OF transactions
    FOR VALUES FROM ('2026-07-01') TO ('2026-08-01');

-- 6. BẢNG: NGÂN SÁCH (BUDGETS)
-- ============================================================
CREATE TABLE budgets (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    category_id UUID NOT NULL REFERENCES categories(id) ON DELETE CASCADE,
    month_year VARCHAR(7) NOT NULL,      -- Định dạng 'YYYY-MM'
    limit_amount DECIMAL(15,2) NOT NULL CHECK (limit_amount > 0),
    deleted_at TIMESTAMPTZ NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (user_id, category_id, month_year)
);

-- 7. BẢNG: MỤC TIÊU TIẾT KIỆM (SAVINGS_GOALS)
-- ============================================================
CREATE TABLE savings_goals (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    target_amount DECIMAL(15,2) NOT NULL CHECK (target_amount > 0),
    saved_amount DECIMAL(15,2) DEFAULT 0,
    deadline DATE NULL,
    deleted_at TIMESTAMPTZ NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 8. BẢNG: THÔNG BÁO / NHẮC NHỞ (NOTIFICATIONS)
-- ============================================================
CREATE TABLE notifications (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    type VARCHAR(30) NOT NULL CHECK (type IN ('BUDGET_WARNING', 'INCOME_RECEIVED', 'INSIGHT_TIP', 'OVERDRAFT_ALERT')),
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    sent_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- 9. CHỈ MỤC (INDEXES) - TỐI ƯU CHO AI VÀ TRACKING
-- ============================================================
CREATE INDEX idx_transactions_user_date ON transactions (user_id, transaction_date DESC);
CREATE INDEX idx_transactions_user_category ON transactions (user_id, category_id);
CREATE INDEX idx_transactions_recurring ON transactions USING GIN (recurring_rule);
CREATE INDEX idx_transactions_metadata ON transactions USING GIN (metadata);

CREATE INDEX idx_wallets_user ON wallets (user_id);
CREATE INDEX idx_categories_user ON categories (user_id);
CREATE INDEX idx_budgets_user ON budgets (user_id);
CREATE INDEX idx_savings_goals_user ON savings_goals (user_id);
CREATE INDEX idx_notifications_user_read ON notifications (user_id, is_read);

-- Index Partial (chỉ lọc bản ghi chưa xóa) cho transactions
CREATE INDEX idx_transactions_active ON transactions (user_id, transaction_date DESC) WHERE deleted_at IS NULL;

-- 10. TRIGGER + HÀM: TỰ ĐỘNG CẬP NHẬT SỐ DƯ VÍ
-- ============================================================
CREATE OR REPLACE FUNCTION func_update_wallet_balance()
RETURNS TRIGGER AS $$
BEGIN
    IF TG_OP = 'INSERT' THEN
        IF NEW.type = 'IN' THEN
            UPDATE wallets SET current_balance = current_balance + NEW.amount, updated_at = NOW()
            WHERE id = NEW.wallet_id;
        ELSE
            UPDATE wallets SET current_balance = current_balance - NEW.amount, updated_at = NOW()
            WHERE id = NEW.wallet_id;
        END IF;
        RETURN NEW;

    ELSIF TG_OP = 'UPDATE' THEN
        -- Hoàn lại tiền cũ
        IF OLD.type = 'IN' THEN
            UPDATE wallets SET current_balance = current_balance - OLD.amount, updated_at = NOW()
            WHERE id = OLD.wallet_id;
        ELSE
            UPDATE wallets SET current_balance = current_balance + OLD.amount, updated_at = NOW()
            WHERE id = OLD.wallet_id;
        END IF;
        -- Cộng tiền mới
        IF NEW.type = 'IN' THEN
            UPDATE wallets SET current_balance = current_balance + NEW.amount, updated_at = NOW()
            WHERE id = NEW.wallet_id;
        ELSE
            UPDATE wallets SET current_balance = current_balance - NEW.amount, updated_at = NOW()
            WHERE id = NEW.wallet_id;
        END IF;
        RETURN NEW;

    ELSIF TG_OP = 'DELETE' THEN
        IF OLD.type = 'IN' THEN
            UPDATE wallets SET current_balance = current_balance - OLD.amount, updated_at = NOW()
            WHERE id = OLD.wallet_id;
        ELSE
            UPDATE wallets SET current_balance = current_balance + OLD.amount, updated_at = NOW()
            WHERE id = OLD.wallet_id;
        END IF;
        RETURN OLD;
    END IF;
    RETURN NULL;
END;
$$ LANGUAGE plpgsql;

-- Tạo Trigger kích hoạt sau INSERT, UPDATE, DELETE trên transactions
CREATE TRIGGER trigger_update_wallet_balance
AFTER INSERT OR UPDATE OR DELETE ON transactions
FOR EACH ROW EXECUTE FUNCTION func_update_wallet_balance();

-- 11. DỮ LIỆU MẪU (SEED DATA)
-- ============================================================
-- Danh mục hệ thống (user_id = NULL)
INSERT INTO categories (id, user_id, name, type, icon, is_system) VALUES
(gen_random_uuid(), NULL, 'Lương & Thưởng', 'IN', '💼', TRUE),
(gen_random_uuid(), NULL, 'Đầu tư/Lãi', 'IN', '📈', TRUE),
(gen_random_uuid(), NULL, 'Quà tặng', 'IN', '🎁', TRUE),
(gen_random_uuid(), NULL, 'Ăn uống', 'OUT', '🍽️', TRUE),
(gen_random_uuid(), NULL, 'Di chuyển (Xăng/Xe)', 'OUT', '🚗', TRUE),
(gen_random_uuid(), NULL, 'Nhà cửa (Điện/nước)', 'OUT', '🏠', TRUE),
(gen_random_uuid(), NULL, 'Mua sắm & Giải trí', 'OUT', '🛍️', TRUE),
(gen_random_uuid(), NULL, 'Sức khỏe & Bảo hiểm', 'OUT', '🏥', TRUE),
(gen_random_uuid(), NULL, 'Học tập & Giáo dục', 'OUT', '📚', TRUE),
(gen_random_uuid(), NULL, 'Tiết kiệm/Dự phòng', 'OUT', '💰', TRUE);

-- Tạo 1 User demo
INSERT INTO users (id, email, password_hash, full_name, currency) VALUES
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'demo@moneymate.com', 'hashed_password_here', 'Nguyễn Văn Demo', 'VND');

-- Tạo 2 Ví demo cho User trên
INSERT INTO wallets (id, user_id, name, type, current_balance) VALUES
(gen_random_uuid(), 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'Tiền mặt', 'CASH', 5000000),
(gen_random_uuid(), 'a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'Thẻ tín dụng', 'CARD', 2000000);

-- 12. THỦ TỤC TẠO PARTITION HÀNG THÁNG (DÙNG KHI CẦN)
-- ============================================================
CREATE OR REPLACE PROCEDURE create_monthly_transaction_partition(month_start DATE)
LANGUAGE plpgsql AS $$
DECLARE
    partition_name TEXT;
    month_end DATE;
BEGIN
    partition_name := 'transactions_' || to_char(month_start, 'YYYY_MM');
    month_end := month_start + INTERVAL '1 month';
    
    EXECUTE format('
        CREATE TABLE IF NOT EXISTS %I PARTITION OF transactions
        FOR VALUES FROM (%L) TO (%L)
    ', partition_name, month_start, month_end);
    
    RAISE NOTICE 'Partition % created successfully.', partition_name;
END;
$$;

-- ============================================================
--                      KẾT THÚC SCRIPT
-- ============================================================

SELECT table_name 
FROM information_schema.tables 
WHERE table_schema = 'public' 
ORDER BY table_name;

SELECT id, email, full_name, currency, created_at 
FROM users;

SELECT w.id, w.name, w.type, w.current_balance, u.full_name
FROM wallets w
JOIN users u ON w.user_id = u.id
WHERE u.email = 'demo@moneymate.com';