package com.example.expensemate

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Base64
import java.security.MessageDigest

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "expensemate.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_USERS = "users"
        const val TABLE_TRANSACTIONS = "transactions"
    }

    override fun onCreate(db: SQLiteDatabase) {

        // Users Table
        val createUsersTable = """
            CREATE TABLE $TABLE_USERS (
                uid INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                email TEXT NOT NULL UNIQUE,
                password TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(createUsersTable)

        // Transactions Table
        val createTransactionsTable = """
            CREATE TABLE $TABLE_TRANSACTIONS (
                tid INTEGER PRIMARY KEY AUTOINCREMENT,
                uid INTEGER NOT NULL,
                amount REAL NOT NULL,
                type TEXT NOT NULL,
                category TEXT,
                date TEXT,
                description TEXT,
                FOREIGN KEY(uid) REFERENCES $TABLE_USERS(uid)
                ON DELETE CASCADE
            )
        """.trimIndent()

        db.execSQL("PRAGMA foreign_keys = ON")
        db.execSQL(createTransactionsTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_TRANSACTIONS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    // Password hashing
    private fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(password.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(hash, Base64.NO_WRAP)
    }

    // Check whether email already exists
    fun checkEmail(email: String): Boolean {
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT uid FROM $TABLE_USERS WHERE email = ?",
            arrayOf(email)
        )

        val exists = cursor.count > 0
        cursor.close()

        return exists
    }

    // Register User
    fun registerUser(
        name: String,
        email: String,
        password: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("name", name)
            put("email", email)
            put("password", hashPassword(password))
        }

        val result = db.insert(TABLE_USERS, null, values)

        return result != -1L
    }

    // Login User
    fun loginUser(
        email: String,
        password: String
    ): Int {

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT uid FROM $TABLE_USERS WHERE email = ? AND password = ?",
            arrayOf(email, hashPassword(password))
        )

        var userId = -1

        if (cursor.moveToFirst()) {
            userId = cursor.getInt(0)
        }

        cursor.close()

        return userId
    }

    // Get User Name
    fun getUserName(userId: Int): String {

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT name FROM $TABLE_USERS WHERE uid = ?",
            arrayOf(userId.toString())
        )

        var userName = "User"

        if (cursor.moveToFirst()) {
            userName = cursor.getString(0)
        }

        cursor.close()

        return userName
    }

    // Get Total Expenses
    fun getTotalExpenses(userId: Int): Double {

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT SUM(amount)
            FROM $TABLE_TRANSACTIONS
            WHERE uid = ? AND type = 'Expense'
            """.trimIndent(),
            arrayOf(userId.toString())
        )

        var total = 0.0

        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0)
        }

        cursor.close()

        return total
    }

    // Get Transaction Count
    fun getTransactionCount(userId: Int): Int {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT COUNT(tid) FROM $TABLE_TRANSACTIONS WHERE uid = ? AND type = 'Expense'",
            arrayOf(userId.toString())
        )
        var count = 0
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0)
        }
        cursor.close()
        return count
    }

    // Get Category Totals
    fun getCategoryTotals(userId: Int): Map<String, Double> {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT category, SUM(amount) FROM $TABLE_TRANSACTIONS WHERE uid = ? AND type = 'Expense' GROUP BY category",
            arrayOf(userId.toString())
        )
        val totals = mutableMapOf<String, Double>()
        while (cursor.moveToNext()) {
            val category = cursor.getString(0) ?: "Other"
            val total = cursor.getDouble(1)
            totals[category] = total
        }
        cursor.close()
        return totals
    }

    // Save Expense
    fun addExpense(
        userId: Int,
        title: String,
        amount: Double,
        category: String,
        date: String,
        note: String
    ): Boolean {

        if (
            userId <= 0 ||
            title.isBlank() ||
            amount <= 0 ||
            !amount.isFinite() ||
            date.isBlank()
        ) {
            return false
        }

        val db = writableDatabase

        val values = ContentValues().apply {
            put("uid", userId)
            put("amount", amount)
            put("type", "Expense")
            put("category", category)
            put("date", date)
            put("description", "$title | $note")
        }

        val result = db.insert(TABLE_TRANSACTIONS, null, values)

        return result != -1L
    }

    // Update Expense
    fun updateExpense(
        tid: Int,
        title: String,
        amount: Double,
        category: String,
        date: String,
        note: String
    ): Boolean {
        if (tid <= 0 || title.isBlank() || amount <= 0 || !amount.isFinite() || date.isBlank()) {
            return false
        }

        val db = writableDatabase
        val values = ContentValues().apply {
            put("amount", amount)
            put("category", category)
            put("date", date)
            put("description", "$title | $note")
        }

        val rows = db.update(TABLE_TRANSACTIONS, values, "tid = ?", arrayOf(tid.toString()))
        return rows > 0
    }

    // Delete Expense
    fun deleteExpense(tid: Int): Boolean {
        val db = writableDatabase
        val rows = db.delete(TABLE_TRANSACTIONS, "tid = ?", arrayOf(tid.toString()))
        return rows > 0
    }

    // Get All Expenses as ExpenseItem list
    fun getExpensesList(userId: Int): List<ExpenseItem> {
        val db = readableDatabase
        val cursor = db.rawQuery(
            """
            SELECT tid, amount, category, date, description
            FROM $TABLE_TRANSACTIONS
            WHERE uid = ? AND type = 'Expense'
            ORDER BY tid DESC
            """.trimIndent(),
            arrayOf(userId.toString())
        )

        val list = mutableListOf<ExpenseItem>()
        while (cursor.moveToNext()) {
            val tid = cursor.getInt(0)
            val amount = cursor.getDouble(1)
            val category = cursor.getString(2) ?: "Other"
            val date = cursor.getString(3) ?: ""
            val desc = cursor.getString(4) ?: ""

            var title = desc
            var note = ""
            if (desc.contains(" | ")) {
                val parts = desc.split(" | ", limit = 2)
                title = parts[0]
                if (parts.size > 1) {
                    note = parts[1]
                }
            }

            list.add(ExpenseItem(tid, amount, category, date, title, note))
        }
        cursor.close()
        return list
    }

    // Get All Expenses Cursor (for legacy support if needed)
    fun getAllExpenses(userId: Int): android.database.Cursor {
        val db = readableDatabase
        return db.rawQuery(
            """
            SELECT tid, amount, category, date, description
            FROM $TABLE_TRANSACTIONS
            WHERE uid = ? AND type = 'Expense'
            ORDER BY tid DESC
            """.trimIndent(),
            arrayOf(userId.toString())
        )
    }

}
