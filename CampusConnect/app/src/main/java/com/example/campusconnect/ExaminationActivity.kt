
package com.example.campusconnect

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExaminationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_examination)

        val recyclerView =
            findViewById<RecyclerView>(R.id.rvExaminations)

        val examList = listOf(

            ExamModel(
                "Database Management System",
                "20 December 2026",
                "10:00 AM - 01:00 PM",
                "1205",
                "Block A, Room 204"
            ),

            ExamModel(
                "Java Programming",
                "22 December 2026",
                "10:00 AM - 01:00 PM",
                "1205",
                "Block B, Room 105"
            ),

            ExamModel(
                "Operating System",
                "24 December 2026",
                "02:00 PM - 05:00 PM",
                "1205",
                "Block A, Room 302"
            ),

            ExamModel(
                "Mobile Application Development",
                "26 December 2026",
                "10:00 AM - 01:00 PM",
                "1205",
                "Block C, Room 201"
            )
        )

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = ExamAdapter(examList)
    }
}
