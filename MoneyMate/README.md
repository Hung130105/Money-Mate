# Money Mate - Personal Finance Manager

Money Mate is a full-stack personal finance management application with a Spring Boot backend and an Android (Jetpack Compose) frontend.

## Features
- **User Authentication**: Secure JWT-based login and registration.
- **Initial Setup**: Personalized onboarding flow for language, currency, and financial goals.
- **Dashboard**: Real-time balance tracking, AI insights, and spending trends.
- **Wallet Management**: Track multiple accounts (Cash, Bank, E-Wallets).
- **Transaction History**: Daily logs with income/expense classification.
- **Reports**: Visual analytics with Donut and Bar charts.
- **Security**: Data encryption and secure token storage.

## Tech Stack
### Backend
- **Framework**: Spring Boot 3.2.4
- **Database**: PostgreSQL 15+ (with Partitioning & Triggers)
- **Security**: Spring Security + JWT
- **Language**: Kotlin

### Android
- **UI**: Jetpack Compose (Material 3)
- **Architecture**: Clean Architecture + MVVM
- **Dependency Injection**: Hilt
- **Local DB**: Room
- **Networking**: Retrofit + OkHttp
- **Serialization**: Kotlinx Serialization

## Setup Instructions

### Backend
1. Ensure PostgreSQL is running.
2. Execute the provided `MoneyMateSQL.sql` to initialize the database schema.
3. Configure `application.properties` with your DB credentials.
4. Run `./gradlew bootRun` from the `MoneyMateBackend` directory.

### Android
1. Open the project in Android Studio.
2. Update the `baseUrl` in `NetworkModule.kt` if not using the emulator.
3. Build and Run the app on an emulator or physical device.

## License
MIT License
