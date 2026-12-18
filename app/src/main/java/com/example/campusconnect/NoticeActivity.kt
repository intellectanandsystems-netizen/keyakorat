
package com.example.campusconnect

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class CampusNoticeItem(
    val title: String,
    val description: String,
    val date: String
)

class NoticeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notice)

        val recyclerView =
            findViewById<RecyclerView>(R.id.rvNoticesList)

        val noticeList = listOf(
            CampusNoticeItem(
                "Examination Notice",
                "Semester IV examination schedule is available.",
                "18 December 2026"
            ),
            CampusNoticeItem(
                "Holiday Announcement",
                "College will remain closed on the announced holidays.",
                "15 December 2026"
            ),
            CampusNoticeItem(
                "Assignment Submission",
                "Students are requested to submit pending assignments.",
                "12 December 2026"
            ),
            CampusNoticeItem(
                "College Event",
                "Annual college event registration is open.",
                "10 December 2026"
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = CampusNoticeAdapter(noticeList)
    }

    class CampusNoticeAdapter(
        private val list: List<CampusNoticeItem>
    ) : RecyclerView.Adapter<CampusNoticeAdapter.NoticeViewHolder>() {

        class NoticeViewHolder(itemView: View) :
            RecyclerView.ViewHolder(itemView) {

            val noticeText: TextView = itemView as TextView
        }

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): NoticeViewHolder {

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

            return NoticeViewHolder(textView)
        }

        override fun onBindViewHolder(
            holder: NoticeViewHolder,
            position: Int
        ) {
            val item = list[position]

            holder.noticeText.text =
                "${item.title}\n\n${item.description}\n\nDate: ${item.date}"
        }

        override fun getItemCount(): Int {
            return list.size
        }
    }
}
