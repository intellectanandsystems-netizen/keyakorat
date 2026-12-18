package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class NoticeModel(val title: String, val date: String, val content: String, val publisher: String)

class NoticeBoardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notice_board)

        val noticeList = listOf(
            NoticeModel("Semester Exam Schedule Released", "18 Dec 2026", "Examinations begin from 20 December 2026.", "Controller of Examinations"),
            NoticeModel("Holiday Announcement", "22 Dec 2026", "College will remain closed on 25 Dec for Christmas.", "Principal Office"),
            NoticeModel("Library Timing Extension", "15 Dec 2026", "Library open till 10 PM during exams.", "Head Librarian")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvNotices)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = NoticeAdapter(noticeList)
    }

    class NoticeAdapter(private val list: List<NoticeModel>) : RecyclerView.Adapter<NoticeAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = view.findViewById(R.id.tvNoticeTitle)
            val date: TextView = view.findViewById(R.id.tvNoticeDate)
            val content: TextView = view.findViewById(R.id.tvNoticeContent)
            val publisher: TextView = view.findViewById(R.id.tvNoticePublisher)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_notice, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]
            holder.title.text = item.title
            holder.date.text = item.date
            holder.content.text = item.content
            holder.publisher.text = "Issued by: ${item.publisher}"
        }

        override fun getItemCount() = list.size
    }
}
