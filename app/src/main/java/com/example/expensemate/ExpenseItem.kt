package com.example.expensemate

data class ExpenseItem(
    val tid: Int,
    val amount: Double,
    val category: String,
    val date: String,
    val title: String,
    val note: String
)
