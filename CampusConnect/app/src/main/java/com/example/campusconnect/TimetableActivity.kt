
package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class TimetableItem(
    val day: String,
    val subject: String,
    val timing: String,
    val faculty: String,
    val room: String
)

class TimetableActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timetable)

        val timetableList = listOf(
            TimetableItem("Monday", "Android Development",
                "10:00 AM - 11:00 AM", "Prof. Sharma", "Room 204"),

            TimetableItem("Tuesday", "Java Programming",
                "11:00 AM - 12:00 PM", "Prof. Patel", "Room 105"),

            TimetableItem("Wednesday", "Database Management",
                "09:00 AM - 10:00 AM", "Prof. Shah", "Room 202"),

            TimetableItem("Thursday", "Python Programming",
                "10:00 AM - 11:00 AM", "Prof. Mehta", "Room 106"),

            TimetableItem("Friday", "Software Engineering",
                "12:00 PM - 01:00 PM", "Prof. Desai", "Room 205")
        )

        val recyclerView =
            findViewById<RecyclerView>(R.id.rvTimetable)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = TimetableAdapter(timetableList)
    }

    class TimetableAdapter(
        private val list: List<TimetableItem>
    ) : RecyclerView.Adapter<TimetableAdapter.TimetableViewHolder>() {

        class TimetableViewHolder(itemView: View) :
            RecyclerView.ViewHolder(itemView) {

            val day: TextView = itemView.findViewById(R.id.tvDay)
            val subject: TextView = itemView.findViewById(R.id.tvSubject)
            val timing: TextView = itemView.findViewById(R.id.tvTiming)
            val faculty: TextView = itemView.findViewById(R.id.tvFaculty)
            val room: TextView = itemView.findViewById(R.id.tvRoom)
        }

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): TimetableViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_timetable, parent, false)

            return TimetableViewHolder(view)
        }

        override fun onBindViewHolder(
            holder: TimetableViewHolder,
            position: Int
        ) {
            val item = list[position]

            holder.day.text = item.day
            holder.subject.text = item.subject
            holder.timing.text = "Time: ${item.timing}"
            holder.faculty.text = "Faculty: ${item.faculty}"
            holder.room.text = "Classroom: ${item.room}"
        }

        override fun getItemCount(): Int = list.size
    }
}
