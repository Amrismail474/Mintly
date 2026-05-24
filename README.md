# Mintly 💰

A personal finance tracker Android app built for everyday Nigerians. Track your income and expenses, monitor your balance, and stay in control of your money — all stored locally on your device.

## Screenshots
* Home Screen
* Add Income
* Add Expense
* Custom Numpad

app/<img width="688" height="1568" alt="preview 5" src="https://github.com/user-attachments/assets/eb530ad7-8260-4801-99c3-9fa7574fda8d" />
<img width="688" height="1568" alt="preview 6" src="https://github.com/user-attachments/assets/c6edf0e9-6ade-4ca6-82a8-6227eb159058" />
<img width="688" height="1568" alt="preview" src="https://github.com/user-attachments/assets/ece44bef-2105-4855-9adf-be11b3ee0bb7" />
<img width="688" height="1568" alt="preview 2" src="https://github.com/user-attachments/assets/e6d08b58-9971-4267-979f-d71cb607d69d" />
<img width="688" height="1568" alt="preview 3" src="https://github.com/user-attachments/assets/5f7d89f3-9aae-45d4-a318-49949c787062" />
<img width="688" height="1568" alt="preview 4" src="https://github.com/user-attachments/assets/0084485e-da53-499d-b125-06452d1fb400" />

## Features
* **Track Income & Expenses** — Switch between Income and Expense tabs when adding a transaction.
* **Live Summary Card** — See your total income, total expenses, and balance update in real time.
* **Custom Numpad** — Tap the amount field to open a clean built-in numpad — no system keyboard.
* **Category Picker** — Choose from Food, Transport, Data, Airtime, Housing, Entertainment, Salary, and more.
* **Account Type** — Tag transactions to Cash, Bank Account, or Card.
* **Date Picker** — Defaults to today's date with option to change.
* **Delete Transactions** — Remove any transaction with one tap.
* **Offline First** — All data stored locally, no internet required.

## Tech Stack
| Category | Technology |
| :--- | :--- |
| **Language** | Kotlin |
| **UI** | Jetpack Compose + Material3 |
| **Architecture** | MVVM (Model-View-ViewModel) |
| **Database** | Room |
| **Dependency Injection** | Hilt |
| **Async** | Coroutines + StateFlow |
| **Navigation** | Navigation Component (Type-Safe Routes) |
| **State Management** | UiState + UiEvent pattern |

## Architecture
Clean MVVM architecture with strict separation of concerns:

## Architecture
Clean MVVM architecture utilizing a "Package by Feature" structure for the presentation layer:


```text
com.example.mintly/
├── navigation/      # Navigation Component and type-safe routes
├── presentation/    # UI Layer (Package by Feature)
│   ├── AddScreen/   # AddPage UI, ViewModel, UiState, and UiEvents
│   ├── homeScreen/  # HomePage UI, ViewModel, UiState, and UiEvents
│   └── onBoarding/  # Onboarding screen
├── repo/            # TransactionRepository implementation
├── room/            # Local Room Database, DAO, and TransactionEntity
├── ui.theme/        # Material3 Theme, Colors, and Typography
├── AppModule.kt     # Hilt Dependency Injection module
└── MainActivity.kt  # Single activity entry point

### Data Flow

`UI (Compose) → ViewModel → Repository → Room Database`
`↑ │ └──────────────── Flow/StateFlow ───────────────┘`

```

Getting Started
Prerequisites
Android Studio Hedgehog or later

Android SDK 26+

Kotlin 1.9+

Run Locally
Clone the repository:

Bash
git clone [https://github.com/Amrismail474/Mintly.git](https://github.com/Amrismail474/Mintly.git)
Open in Android Studio.

Sync Gradle.

Run on emulator or physical device (API 26+).

Download APK
Download the latest APK from the Releases tab to install directly on your Android device.

Project Description
Problem Statement
Most Nigerians track expenses mentally or on paper. Digital solutions either require internet, cost money, or are too complex. Mintly is a simple, offline-first expense tracker built specifically for the Nigerian context — Naira currency, familiar categories, clean UI.

Target Users
Everyday Nigerians who want to track spending.

Students managing allowances.

Small business owners tracking daily cash flow.

Developer
Ammaar — Android Developer

GitHub: @Amrismail474

Available for Android development projects.

License
This project is open for portfolio and educational purposes. © 2026 Ammaar. All rights reserved.
