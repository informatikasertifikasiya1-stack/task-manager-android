<div align="center">

# 💰 Finance Tracker — Expense Manager

**A clean, offline-first personal finance app for Android**

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpack-compose&logoColor=white)
![Room](https://img.shields.io/badge/DB-Room-3DDC84?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

</div>

---

## 📖 Overview

**Finance Tracker** is a modern Android application that helps users take control of their personal finances. Track income, expenses, and transfers across multiple accounts, visualise spending with monthly charts, manage budgets by category, and get average & projected spend insights — all stored locally with no internet required.

---

## 📸 Screenshots

<div align="center">

| Home | Transactions | Analysis | New Transaction |
|:----:|:------------:|:--------:|:---------------:|
| <img src="screenshots/finance_screen4_home.png" width="180"/> | <img src="screenshots/finance_screen2_transactions.png" width="180"/> | <img src="screenshots/finance_screen3_analysis.png" width="180"/> | <img src="screenshots/finance_screen1_new_transaction.png" width="180"/> |

</div>

---

## ✨ Features

### 🏠 Home Dashboard
- **Monthly summary** — Income, Expense, and Total balance at a glance
- **Account cards** — Cash balance and Card accounts with available credit limit
- **Category breakdown** — Donut chart showing spend per category
- **Budgets section** — Quick overview of budget usage
- **Month navigation** — Browse any month with prev/next arrows

### 💸 Transactions
- **Full transaction list** — Grouped by date with daily totals
- **Income & Expense** — Color-coded green/red amounts
- **Account tagging** — Each transaction linked to an account (Cash, Card, etc.)
- **Month filter** — Navigate month by month
- **Add transaction** — Floating action button for quick entry

### ➕ Add / Edit Transaction
- **Transaction types** — Income, Expense, and Transfer
- **Amount input** — Built-in calculator for easy entry
- **Date & Time picker** — Full datetime selection
- **Category selection** — Choose from existing categories with icons
- **Add new category** — Create custom categories on the fly

### 📊 Analysis
- **Line chart** — Income/Expense trend over the selected month
- **Monthly summary card** — Income vs Expense vs Total
- **Average & Projected** — Daily/weekly projected spend and income
- **Month navigation** — Compare across any month

### 🗂️ Categories
- **Custom categories** — Create categories with icons and colours
- **Category-level tracking** — See exactly where money goes

### 💳 Accounts
- **Multiple accounts** — Cash, bank cards, and more
- **Credit limit tracking** — Available limit shown for card accounts
- **Per-account balance** — Real-time balance per account

---

## 🛠️ Tech Stack

### Language & UI

| Technology | Purpose |
|-----------|---------|
| **Kotlin** | Primary language |
| **Jetpack Compose** | Declarative UI — all screens built with Compose |
| **Material Design 3** | Dark theme, cards, bottom navigation |

### Architecture & Jetpack

| Component | Purpose |
|-----------|---------|
| **MVVM** | Presentation layer pattern |
| **ViewModel** | Lifecycle-aware state management |
| **LiveData / StateFlow** | Reactive UI updates |
| **Room Database** | Local SQLite persistence for all financial data |
| **Navigation Component** | Bottom nav — Home, Analysis, Transaction, Categories |

### Data Layer

| Component | Purpose |
|-----------|---------|
| **Room Entities** | Transaction, Account, Category, Budget tables |
| **DAOs** | Queries for monthly summaries, category totals, projections |
| **Repository** | Single source of truth between ViewModel and Room |

---

## 🏗️ Architecture

```
┌────────────────────────────────────────────────┐
│              Compose UI Layer                   │
│  HomeScreen · AnalysisScreen · TransactionScreen│
│  NewTransactionScreen · CategoriesScreen        │
└───────────────────┬────────────────────────────┘
                    │ observes StateFlow / LiveData
┌───────────────────▼────────────────────────────┐
│               ViewModel Layer                   │
│   HomeViewModel · AnalysisViewModel             │
│   TransactionViewModel · CategoryViewModel      │
└───────────────────┬────────────────────────────┘
                    │
┌───────────────────▼────────────────────────────┐
│             Repository Layer                    │
│        Single source of truth for data          │
└───────────────────┬────────────────────────────┘
                    │
┌───────────────────▼────────────────────────────┐
│              Room Database                      │
│  Transactions · Accounts · Categories · Budgets │
└────────────────────────────────────────────────┘
```

---

## 📁 Project Structure

```
task-manager-android/
├── app/
│   └── src/main/
│       ├── java/
│       │   ├── ui/
│       │   │   ├── home/           # Home dashboard screen
│       │   │   ├── analysis/       # Chart & summary screen
│       │   │   ├── transaction/    # Transaction list & add screen
│       │   │   └── categories/     # Category management
│       │   ├── viewmodel/          # ViewModels per screen
│       │   ├── repository/         # Data repositories
│       │   ├── database/
│       │   │   ├── entities/       # Transaction, Account, Category, Budget
│       │   │   └── dao/            # Room DAOs
│       │   └── model/              # Domain models
│       └── res/
│           ├── values/             # Colors, strings, themes (dark)
│           └── drawable/           # Icons & assets
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

---

## 🚀 Getting Started

### Prerequisites

- Android Studio **Hedgehog** or later
- Android SDK **26+**
- JDK **11** or higher

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/informatikasertifikasiya1-stack/task-manager-android.git
   ```

2. **Open in Android Studio**
   - **File → Open** → select the cloned folder

3. **Sync Gradle**
   - Let Android Studio download all dependencies

4. **Run the App**
   - Connect a device or start an emulator
   - Press **▶ Run** or `Shift + F10`

> No API keys or external services needed — fully offline.

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. Fork the project
2. Create your branch: `git checkout -b feature/YourFeature`
3. Commit: `git commit -m 'Add YourFeature'`
4. Push: `git push origin feature/YourFeature`
5. Open a Pull Request

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

<div align="center">

Made with ❤️ by [informatikasertifikasiya1-stack](https://github.com/informatikasertifikasiya1-stack)

⭐ Star this repo if you found it helpful!

</div>
