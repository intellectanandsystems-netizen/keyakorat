
package com.example.campusconnect

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class ResultModel(
    val subject: String,
    val marksObtained: Int,
    val totalMarks: Int,
    val grade: String
)

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val resultList = listOf(
            ResultModel("Android Application Development", 92, 100, "A+"),
            ResultModel("Java Programming", 88, 100, "A"),
            ResultModel("Database Management System", 90, 100, "A+"),
            ResultModel("Operating Systems", 85, 100, "B+"),
            ResultModel("Software Engineering", 87, 100, "A")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvResults)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ResultAdapter(resultList)
    }

    class ResultAdapter(
        private val list: List<ResultModel>
    ) : RecyclerView.Adapter<ResultAdapter.ViewHolder>() {

        class ViewHolder(val textView: TextView) :
            RecyclerView.ViewHolder(textView)

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): ViewHolder {

            val textView = TextView(parent.context).apply {
                textSize = 15f
                setTextColor(android.graphics.Color.rgb(23, 43, 77))
                setPadding(18, 22, 18, 22)
                setBackgroundColor(android.graphics.Color.WHITE)
                layoutParams = RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 12
                }
            }

            return ViewHolder(textView)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]

            holder.textView.text =
                "${item.subject}\n\n" +
                        "Marks: ${item.marksObtained} / ${item.totalMarks}\n" +
                        "Grade: ${item.grade}"
        }

        override fun getItemCount(): Int = list.size
    }
}
