package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class EventModel(val title: String, val date: String, val venue: String, val description: String)

class CampusEventsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_campus_events)

        val eventList = listOf(
            EventModel("Annual Tech Fest 2026", "28 Dec 2026", "Main Auditorium", "Hackathons, coding challenges, and tech talks."),
            EventModel("AI & Machine Learning Workshop", "05 Jan 2027", "Seminar Hall B", "Hands-on PyTorch and Gemini Nano session."),
            EventModel("Cultural Night & Music Fest", "15 Jan 2027", "Open Air Theatre", "Music performances, dance, and drama competitions.")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvEvents)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = EventAdapter(eventList)
    }

    class EventAdapter(private val list: List<EventModel>) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = view.findViewById(R.id.tvEventTitle)
            val date: TextView = view.findViewById(R.id.tvEventDate)
            val venue: TextView = view.findViewById(R.id.tvEventVenue)
            val desc: TextView = view.findViewById(R.id.tvEventDesc)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_event, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list[position]
            holder.title.text = item.title
            holder.date.text = "Date: ${item.date}"
            holder.venue.text = "Venue: ${item.venue}"
            holder.desc.text = item.description
        }

        override fun getItemCount() = list.size
    }
}
