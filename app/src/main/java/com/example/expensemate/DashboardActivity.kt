package com.example.expensemate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var userId = -1

    private lateinit var tvWelcome: TextView
    private lateinit var tvTotalExpense: TextView
    private lateinit var tvOverviewCount: TextView
    private lateinit var tvOverviewBreakdown: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        dbHelper = DatabaseHelper(this)
        userId = intent.getIntExtra("USER_ID", -1)

        // Fallback to shared preferences if userId not in intent
        if (userId == -1) {
            val prefs = getSharedPreferences("ExpenseMateSession", MODE_PRIVATE)
            userId = prefs.getInt("USER_ID", -1)
        }

        tvWelcome = findViewById(R.id.tvWelcome)
        tvTotalExpense = findViewById(R.id.tvTotalExpense)
        tvOverviewCount = findViewById(R.id.tvOverviewCount)
        tvOverviewBreakdown = findViewById(R.id.tvOverviewBreakdown)

        val btnAddExpense = findViewById<Button>(R.id.btnAddExpense)
        val btnExpenseHistory = findViewById<Button>(R.id.btnExpenseHistory)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnAddExpense.setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java).apply {
                putExtra("USER_ID", userId)
            }
            startActivity(intent)
        }

        btnExpenseHistory.setOnClickListener {
            val intent = Intent(this, ExpenseListActivity::class.java).apply {
                putExtra("USER_ID", userId)
            }
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            val sharedPreferences = getSharedPreferences(
                "ExpenseMateSession",
                MODE_PRIVATE
            )
            sharedPreferences.edit().clear().apply()

            val intent = Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        loadDashboardData()
    }

    private fun loadDashboardData() {
        if (userId != -1) {
            val name = dbHelper.getUserName(userId)
            tvWelcome.text = "Hello, $name! 👋"

            val total = dbHelper.getTotalExpenses(userId)
            tvTotalExpense.text = String.format("₹ %.2f", total)

            val count = dbHelper.getTransactionCount(userId)
            tvOverviewCount.text = "Total Transactions: $count"

            val categoryTotals = dbHelper.getCategoryTotals(userId)
            if (categoryTotals.isNotEmpty()) {
                val sb = StringBuilder("Category Breakdown:\n")
                for ((cat, amt) in categoryTotals) {
                    sb.append("• $cat: ₹ ").append(String.format("%.2f", amt)).append("\n")
                }
                tvOverviewBreakdown.text = sb.toString().trim()
            } else {
                tvOverviewBreakdown.text = "No expenses recorded yet. Start adding!"
            }
        } else {
            tvWelcome.text = "Hello, Welcome! 👋"
            tvTotalExpense.text = "₹ 0.00"
            tvOverviewCount.text = "Total Transactions: 0"
            tvOverviewBreakdown.text = "No expenses recorded yet."
        }
    }
}
