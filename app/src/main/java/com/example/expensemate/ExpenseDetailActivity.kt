package com.example.expensemate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ExpenseDetailActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var tid = -1
    private var userId = -1
    private var title = ""
    private var amount = 0.0
    private var category = ""
    private var date = ""
    private var note = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expense_detail)

        dbHelper = DatabaseHelper(this)

        tid = intent.getIntExtra("EXTRA_TID", -1)
        userId = intent.getIntExtra("USER_ID", -1)
        title = intent.getStringExtra("EXTRA_TITLE") ?: ""
        amount = intent.getDoubleExtra("EXTRA_AMOUNT", 0.0)
        category = intent.getStringExtra("EXTRA_CATEGORY") ?: "Other"
        date = intent.getStringExtra("EXTRA_DATE") ?: ""
        note = intent.getStringExtra("EXTRA_NOTE") ?: ""

        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvAmount = findViewById<TextView>(R.id.tvDetailAmount)
        val tvCategory = findViewById<TextView>(R.id.tvDetailCategory)
        val tvDate = findViewById<TextView>(R.id.tvDetailDate)
        val tvNote = findViewById<TextView>(R.id.tvDetailNote)
        val btnEdit = findViewById<Button>(R.id.btnEditExpense)
        val btnDelete = findViewById<Button>(R.id.btnDeleteExpense)

        tvTitle.text = title
        tvAmount.text = String.format("₹ %.2f", amount)
        tvCategory.text = category
        tvDate.text = date
        if (note.isNotBlank()) {
            tvNote.text = note
        } else {
            tvNote.text = "No note added"
        }

        btnEdit.setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java).apply {
                putExtra("EXTRA_TID", tid)
                putExtra("EXTRA_TITLE", title)
                putExtra("EXTRA_AMOUNT", amount)
                putExtra("EXTRA_CATEGORY", category)
                putExtra("EXTRA_DATE", date)
                putExtra("EXTRA_NOTE", note)
                putExtra("USER_ID", userId)
            }
            startActivity(intent)
            finish()
        }

        btnDelete.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Delete Expense")
                .setMessage("Are you sure you want to delete this expense?")
                .setPositiveButton("Delete") { _, _ ->
                    val success = dbHelper.deleteExpense(tid)
                    if (success) {
                        Toast.makeText(this, "Expense deleted successfully 🗑️", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this, "Failed to delete expense", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }
}
