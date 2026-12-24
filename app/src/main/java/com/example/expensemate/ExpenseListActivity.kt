package com.example.expensemate

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExpenseListActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var rvExpenses: RecyclerView
    private lateinit var layoutEmptyState: LinearLayout
    private lateinit var btnAddExpenseList: Button
    private lateinit var adapter: ExpenseAdapter
    private var userId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expense_list)

        dbHelper = DatabaseHelper(this)
        userId = intent.getIntExtra("USER_ID", -1)

        rvExpenses = findViewById(R.id.rvExpenses)
        layoutEmptyState = findViewById(R.id.layoutEmptyState)
        btnAddExpenseList = findViewById(R.id.btnAddExpenseList)

        rvExpenses.layoutManager = LinearLayoutManager(this)
        adapter = ExpenseAdapter(emptyList()) { expense ->
            val intent = Intent(this, ExpenseDetailActivity::class.java).apply {
                putExtra("EXTRA_TID", expense.tid)
                putExtra("EXTRA_TITLE", expense.title)
                putExtra("EXTRA_AMOUNT", expense.amount)
                putExtra("EXTRA_CATEGORY", expense.category)
                putExtra("EXTRA_DATE", expense.date)
                putExtra("EXTRA_NOTE", expense.note)
                putExtra("USER_ID", userId)
            }
            startActivity(intent)
        }
        rvExpenses.adapter = adapter

        btnAddExpenseList.setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java).apply {
                putExtra("USER_ID", userId)
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadExpenses()
    }

    private fun loadExpenses() {
        val expenses = dbHelper.getExpensesList(userId)
        adapter.updateList(expenses)

        if (expenses.isEmpty()) {
            rvExpenses.visibility = View.GONE
            layoutEmptyState.visibility = View.VISIBLE
        } else {
            rvExpenses.visibility = View.VISIBLE
            layoutEmptyState.visibility = View.GONE
        }
    }
}
