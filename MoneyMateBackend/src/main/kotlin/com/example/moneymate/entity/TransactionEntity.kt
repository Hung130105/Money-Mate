package com.example.moneymate.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import com.fasterxml.jackson.databind.JsonNode
import com.example.moneymate.utils.JsonNodeConverter

@Entity
@Table(name = "transactions")
@IdClass(TransactionId::class)
data class TransactionEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column(name = "user_id", nullable = false)
    val userId: UUID,

    @Column(name = "wallet_id", nullable = false)
    val walletId: UUID,

    @Column(name = "category_id", nullable = false)
    val categoryId: UUID,

    @Column(nullable = false)
    var amount: BigDecimal,

    @Column(nullable = false, length = 3)
    var type: String,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    @Id
    @Column(name = "transaction_date", nullable = false)
    var transactionDate: LocalDate,

    @Column(name = "month_year", insertable = false, updatable = false)
    val monthYear: String? = null,

    @Convert(converter = JsonNodeConverter::class)
    @Column(name = "recurring_rule", columnDefinition = "jsonb")
    var recurringRule: JsonNode? = null,

    @Convert(converter = JsonNodeConverter::class)
    @Column(name = "metadata", columnDefinition = "jsonb")
    var metadata: JsonNode? = null,

    @Column(name = "deleted_at")
    var deletedAt: OffsetDateTime? = null,

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    val createdAt: OffsetDateTime? = null,

    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: OffsetDateTime? = null
)

data class TransactionId(
    val id: UUID? = null,
    val transactionDate: LocalDate? = null
) : java.io.Serializable
