
package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val drawer = findViewById<DrawerLayout>(R.id.drawerLayout)

        val studentName = intent.getStringExtra("studentName")
            ?: "Student"

        findViewById<TextView>(R.id.tvWelcome).text =
            "Welcome, $studentName!"

        findViewById<ImageButton>(R.id.btnMenu)
            .setOnClickListener {
                drawer.openDrawer(
                    findViewById(R.id.navigationDrawer)
                )
            }

        // Quick navigation cards

        findViewById<LinearLayout>(R.id.cardProfile)
            .setOnClickListener {
                showMessage("Student Profile")
            }

        findViewById<LinearLayout>(R.id.cardAttendance)
            .setOnClickListener {
                showMessage("Your Attendance: 85%")
            }

        findViewById<LinearLayout>(R.id.cardAssignments)
            .setOnClickListener {
                showMessage("You have 3 pending assignments")
            }

        findViewById<LinearLayout>(R.id.cardExams)
            .setOnClickListener {
                showMessage("Upcoming examinations")
            }

        // Navigation drawer items

        findViewById<TextView>(R.id.navHome)
            .setOnClickListener {
                drawer.closeDrawers()
            }

        findViewById<TextView>(R.id.navProfile)
            .setOnClickListener {
                showMessage("Student Profile")
                drawer.closeDrawers()
            }

        findViewById<TextView>(R.id.navAttendance)
            .setOnClickListener {
                showMessage("Attendance: 85%")
                drawer.closeDrawers()
            }

        findViewById<TextView>(R.id.navAssignments)
            .setOnClickListener {
                showMessage("Pending Assignments: 3")
                drawer.closeDrawers()
            }

        findViewById<TextView>(R.id.navExams)
            .setOnClickListener {
                showMessage("Upcoming Examinations")
                drawer.closeDrawers()
            }

        findViewById<TextView>(R.id.navLogout)
            .setOnClickListener {

                val intent = Intent(
                    this, LoginActivity::class.java
                )

                intent.flags =
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)
                finish()
            }
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
