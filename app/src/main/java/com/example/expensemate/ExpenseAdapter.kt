package com.example.expensemate

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExpenseAdapter(
    private var expenses: List<ExpenseItem>,
    private val onItemClick: (ExpenseItem) -> Unit
) : RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder>() {

    class ExpenseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvItemTitle)
        val tvCategory: TextView = itemView.findViewById(R.id.tvItemCategory)
        val tvDate: TextView = itemView.findViewById(R.id.tvItemDate)
        val tvNote: TextView = itemView.findViewById(R.id.tvItemNote)
        val tvAmount: TextView = itemView.findViewById(R.id.tvItemAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_expense, parent, false)
        return ExpenseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = expenses[position]
        holder.tvTitle.text = expense.title
        holder.tvCategory.text = expense.category
        holder.tvDate.text = expense.date
        holder.tvAmount.text = String.format("₹ %.2f", expense.amount)

        if (expense.note.isNotBlank()) {
            holder.tvNote.text = expense.note
            holder.tvNote.visibility = View.VISIBLE
        } else {
            holder.tvNote.visibility = View.GONE
        }

        holder.itemView.setOnClickListener {
            onItemClick(expense)
        }
    }

    override fun getItemCount(): Int = expenses.size

    fun updateList(newExpenses: List<ExpenseItem>) {
        expenses = newExpenses
        notifyDataSetChanged()
    }
}
