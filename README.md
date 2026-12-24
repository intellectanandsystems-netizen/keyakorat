# ExpenseMate 💜

ExpenseMate is a modern, lightweight Android application designed to help users effortlessly track their personal expenses, manage categories, and monitor spending summaries in real-time.

---

## 🌟 App Features

- **User Authentication**: Secure user registration and login with password hashing (SHA-256) and persistent local sessions.
- **Add & Edit Expenses**: Record expenses with title, amount (with validation), category selection (Food, Travel, Bills, Shopping, Other), date picker, and optional notes. Edit or update existing records easily.
- **Expense History List**: RecyclerView-based list displaying saved expenses sorted by recent date with friendly empty states.
- **Expense Details & Deletion**: View detailed info for any transaction and delete records with a confirmation dialog.
- **Dashboard Summary**: Real-time calculation of total expenses, transaction counts, and category-wise spending breakdowns.
- **Polished UI / UX**: Clean Material Design styling with pastel purple themes (`#8060B5`, `#F8F5FF`) and keyboard resize behavior.

---

## 🏗️ Architecture Note

ExpenseMate follows a clean Model-View architecture using native Android components and SQLite:

1. **Database & Persistence (`DatabaseHelper`)**:
   - Built on `SQLiteOpenHelper` (`expensemate.db`).
   - Manages relational tables for `users` and `transactions` with foreign key cascade deletion.
2. **Activities & UI**:
   - [`SplashActivity`](file:///app/src/main/java/com/example/expensemate/SplashActivity.kt): Checks login session and routes users.
   - [`LoginActivity`](file:///app/src/main/java/com/example/expensemate/LoginActivity.kt`) & [`RegisterActivity`](file:///app/src/main/java/com/example/expensemate/RegisterActivity.kt`): Handles authentication flow and validation.
   - [`DashboardActivity`](file:///app/src/main/java/com/example/expensemate/DashboardActivity.kt`): Displays real-time dashboard totals, category breakdown, and quick actions.
   - [`AddExpenseActivity`](file:///app/src/main/java/com/example/expensemate/AddExpenseActivity.kt`): Handles expense creation and updates.
   - [`ExpenseListActivity`](file:///app/src/main/java/com/example/expensemate/ExpenseListActivity.kt`) & [`ExpenseAdapter`](file:///app/src/main/java/com/example/expensemate/ExpenseAdapter.kt`): Displays the RecyclerView transaction list.
   - [`ExpenseDetailActivity`](file:///app/src/main/java/com/example/expensemate/ExpenseDetailActivity.kt`): Manages viewing, editing, and deleting individual transactions.

---

## 🗄️ Database Fields & Schema

### Table: `users`
- `uid`: `INTEGER PRIMARY KEY AUTOINCREMENT`
- `name`: `TEXT NOT NULL`
- `email`: `TEXT NOT NULL UNIQUE`
- `password`: `TEXT NOT NULL` (SHA-256 hashed)

### Table: `transactions`
- `tid`: `INTEGER PRIMARY KEY AUTOINCREMENT`
- `uid`: `INTEGER NOT NULL` (Foreign Key referencing `users(uid)`)
- `amount`: `REAL NOT NULL`
- `type`: `TEXT NOT NULL` ('Expense')
- `category`: `TEXT` ('Food', 'Travel', 'Bills', 'Shopping', 'Other')
- `date`: `TEXT` (YYYY-MM-DD)
- `description`: `TEXT` (`title | note`)

---

## 🚀 Setup & Build Instructions

1. **Prerequisites**:
   - Android Studio (Koala or newer recommended).
   - Android SDK (Compile SDK 37, Min SDK 26).
2. **Opening Project**:
   - Clone or open the repository folder `ExpenseMate` in Android Studio.
   - Allow Gradle sync to complete.
3. **Running the App**:
   - Connect an Android device or start an emulator (API 26+).
   - Click the **Run** (`▶`) button in Android Studio to build and launch the app.

---

## ✅ Testing & Verification Checklist (Days 05–10)

- [x] **Day 05**: Add expense screen, amount validation (>0), category selector, and DB insertion.
- [x] **Day 06**: Expense list RecyclerView, item layout, observe database data, empty state, and details screen.
- [x] **Day 07**: Edit expense action, prefill form, DAO update, and confirmation dialog for deletion.
- [x] **Day 08**: Dashboard calculations (total expenses, transaction count, category breakdown).
- [x] **Day 09**: Form validation, error handling, edge cases (empty database, decimals), and UI polish.
- [x] **Day 10**: Final integration, documentation (`README.md`), and project handover.
