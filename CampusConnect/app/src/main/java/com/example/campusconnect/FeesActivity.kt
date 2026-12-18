
package com.example.campusconnect

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class FeeHistoryItem(
    val title: String,
    val amount: String,
    val date: String
)

class FeesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fees)

        val btnPayNow = findViewById<Button>(R.id.btnPayNow)
        val recyclerView = findViewById<RecyclerView>(R.id.rvFeeHistory)

        val feeList = listOf(
            FeeHistoryItem("Semester IV Tuition Fees", "₹45,000", "Paid"),
            FeeHistoryItem("Library Fees", "₹2,500", "Paid"),
            FeeHistoryItem("Examination Fees", "₹2,500", "Paid")
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = FeeHistoryAdapter(feeList)

        btnPayNow.setOnClickListener {
            Toast.makeText(
                this,
                "Payment gateway is not connected yet.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    class FeeHistoryAdapter(
        private val list: List<FeeHistoryItem>
    ) : RecyclerView.Adapter<FeeHistoryAdapter.FeeViewHolder>() {

        class FeeViewHolder(itemView: View) :
            RecyclerView.ViewHolder(itemView) {

            val feeDetails: TextView = itemView as TextView
        }

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): FeeViewHolder {

            val textView = TextView(parent.context).apply {
                textSize = 15f
                setTextColor(android.graphics.Color.rgb(23, 43, 77))
                setPadding(18, 20, 18, 20)
                setBackgroundColor(android.graphics.Color.WHITE)

                layoutParams = RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 12
                }
            }

            return FeeViewHolder(textView)
        }

        override fun onBindViewHolder(
            holder: FeeViewHolder,
            position: Int
        ) {
            val item = list[position]

            holder.feeDetails.text =
                "${item.title}\nAmount: ${item.amount}\nStatus: ${item.date}"
        }

        override fun getItemCount(): Int {
            return list.size
        }
    }
}
