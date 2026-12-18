package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class FeeModel(val title: String, val amount: String, val date: String, val status: String)

class FeeDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fee_details)

        val feeList = listOf(
            FeeModel("Tuition Fee - Semester IV", "$45,000", "10 Jan 2026", "Paid"),
            FeeModel("Library & Lab Fee", "$5,000", "12 Jan 2026", "Paid"),
            FeeModel("Examination Fee", "$2,500", "15 Feb 2026", "Paid"),
            FeeModel("Hostel & Mess Fee", "$30,000", "Pending", "Due")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvFees)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = FeeAdapter(feeList)
    }

    class FeeAdapter(private val list: List<FeeModel>) : RecyclerView.Adapter<FeeAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = view.findViewById(R.id.tvFeeTitle)
            val amount: TextView = view.findViewById(R.id.tvFeeAmount)
            val date: TextView = view.findViewById(R.id.tvFeeDate)
            val status: TextView = view.findViewById(R.id.tvFeeStatus)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_fee, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]
            holder.title.text = item.title
            holder.amount.text = "Amount: ${item.amount}"
            holder.date.text = "Date/Due: ${item.date}"
            holder.status.text = item.status
            if (item.status == "Paid") {
                holder.status.setTextColor(android.graphics.Color.rgb(40, 122, 80))
            } else {
                holder.status.setTextColor(android.graphics.Color.rgb(214, 138, 40))
            }
        }

        override fun getItemCount() = list.size
    }
}
