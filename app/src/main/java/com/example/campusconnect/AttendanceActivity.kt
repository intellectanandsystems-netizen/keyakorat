
package com.example.campusconnect

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AttendanceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_attendance)

        val totalLectures = 100
        val present = 85
        val absent = totalLectures - present

        val percentage = (present * 100) / totalLectures

        findViewById<TextView>(R.id.tvOverall).text =
            "$percentage%"

        findViewById<TextView>(R.id.tvTotalLectures).text =
            "Total Lectures: $totalLectures"

        findViewById<TextView>(R.id.tvPresent).text =
            "Present: $present"

        findViewById<TextView>(R.id.tvAbsent).text =
            "Absent: $absent"

        findViewById<ProgressBar>(R.id.progressOverall)
            .progress = percentage
    }
}
