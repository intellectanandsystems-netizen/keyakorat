
package com.example.expensemate

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar

class AddExpenseActivity : AppCompatActivity() {

    private lateinit var etTitle: EditText
    private lateinit var etAmount: EditText
    private lateinit var etDate: EditText
    private lateinit var etNote: EditText
    private lateinit var spCategory: Spinner
    private lateinit var btnSave: Button

    private lateinit var dbHelper: DatabaseHelper

    private var selectedDate = ""
    private var editTid = -1
    private var userId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        dbHelper = DatabaseHelper(this)

        etTitle = findViewById(R.id.etTitle)
        etAmount = findViewById(R.id.etAmount)
        etDate = findViewById(R.id.etDate)
        etNote = findViewById(R.id.etNote)
        spCategory = findViewById(R.id.spCategory)
        btnSave = findViewById(R.id.btnSaveExpense)

        userId = intent.getIntExtra("USER_ID", -1)
        editTid = intent.getIntExtra("EXTRA_TID", -1)

        // Category List
        val categories = arrayOf(
            "Food",
            "Travel",
            "Bills",
            "Shopping",
            "Other"
        )

        // Custom Dark Purple Spinner Adapter
        val adapter = ArrayAdapter(
            this,
            R.layout.spinner_category_item,
            categories
        )

        adapter.setDropDownViewResource(
            R.layout.spinner_category_dropdown
        )

        spCategory.adapter = adapter

        // Edit Existing Expense
        if (editTid != -1) {

            supportActionBar?.title = "Edit Expense"

            btnSave.text = "Update Expense 💜"

            etTitle.setText(
                intent.getStringExtra("EXTRA_TITLE") ?: ""
            )

            val amount = intent.getDoubleExtra("EXTRA_AMOUNT", 0.0)

            if (amount > 0) {
                etAmount.setText(amount.toString())
            }

            selectedDate = intent.getStringExtra("EXTRA_DATE") ?: ""
            etDate.setText(selectedDate)

            etNote.setText(
                intent.getStringExtra("EXTRA_NOTE") ?: ""
            )

            val category = intent.getStringExtra("EXTRA_CATEGORY") ?: "Other"
            val categoryIndex = categories.indexOf(category)

            if (categoryIndex >= 0) {
                spCategory.setSelection(categoryIndex)
            }

        } else {

            // Default Date = Today
            val calendar = Calendar.getInstance()

            selectedDate = String.format(
                "%04d-%02d-%02d",
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH) + 1,
                calendar.get(Calendar.DAY_OF_MONTH)
            )

            etDate.setText(selectedDate)
        }

        // Date Picker
        etDate.setOnClickListener {
            showDatePicker()
        }

        // Save Button
        btnSave.setOnClickListener {
            saveExpense()
        }
    }

    // =================================
    // DATE PICKER
    // =================================

    private fun showDatePicker() {

        val calendar = Calendar.getInstance()

        val dialog = DatePickerDialog(
            this,
            { _, year, month, day ->

                selectedDate = String.format(
                    "%04d-%02d-%02d",
                    year,
                    month + 1,
                    day
                )

                etDate.setText(selectedDate)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        dialog.datePicker.maxDate = System.currentTimeMillis()

        dialog.show()
    }

    // =================================
    // SAVE / UPDATE EXPENSE
    // =================================

    private fun saveExpense() {

        val title = etTitle.text.toString().trim()
        val amountText = etAmount.text.toString().trim()
        val note = etNote.text.toString().trim()
        val category = spCategory.selectedItem.toString()

        // Validate Title
        if (title.isEmpty()) {
            etTitle.error = "Enter expense title"
            etTitle.requestFocus()
            return
        }

        // Validate Amount
        val amount = amountText.toDoubleOrNull()

        if (amount == null || !amount.isFinite() || amount <= 0) {
            etAmount.error = "Enter an amount greater than zero"
            etAmount.requestFocus()
            return
        }

        // Validate Date
        if (selectedDate.isEmpty()) {
            Toast.makeText(
                this,
                "Please select a date",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        // Validate User
        if (editTid == -1 && userId <= 0) {
            Toast.makeText(
                this,
                "User session not found. Please login again.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        btnSave.isEnabled = false
        btnSave.text = if (editTid != -1) {
            "Updating..."
        } else {
            "Saving..."
        }

        // Background Database Operation
        lifecycleScope.launch {

            val success = withContext(Dispatchers.IO) {

                if (editTid != -1) {

                    dbHelper.updateExpense(
                        editTid,
                        title,
                        amount,
                        category,
                        selectedDate,
                        note
                    )

                } else {

                    dbHelper.addExpense(
                        userId,
                        title,
                        amount,
                        category,
                        selectedDate,
                        note
                    )
                }
            }

            if (success) {

                Toast.makeText(
                    this@AddExpenseActivity,
                    if (editTid != -1) {
                        "Expense updated successfully! 💜"
                    } else {
                        "Expense saved successfully! 💜"
                    },
                    Toast.LENGTH_SHORT
                ).show()

                finish()

            } else {

                btnSave.isEnabled = true

                btnSave.text = if (editTid != -1) {
                    "Update Expense 💜"
                } else {
                    "Save Expense 💜"
                }

                Toast.makeText(
                    this@AddExpenseActivity,
                    "Failed to save expense. Please try again.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        dbHelper.close()
    }
}
