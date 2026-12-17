
package com.example.campusconnect

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout

class DashboardActivity : AppCompatActivity() {

    private lateinit var imgStudentPhoto: ImageView

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                imgStudentPhoto.setImageURI(uri)
            }
        }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val drawer = findViewById<DrawerLayout>(R.id.drawerLayout)
        val studentName = intent.getStringExtra("studentName") ?: "Student"

        findViewById<TextView>(R.id.tvWelcome).text =
            "Welcome, $studentName!"

        // Receive Registration Photo
        imgStudentPhoto = findViewById(R.id.imgStudentPhoto)

        val photoUri = intent.getStringExtra("photoUri")

        if (photoUri != null) {
            imgStudentPhoto.setImageURI(Uri.parse(photoUri))
        }

        // Change Photo from Gallery
        imgStudentPhoto.setOnClickListener {
            imagePicker.launch("image/*")
        }

        // Open Navigation Drawer
        findViewById<ImageButton>(R.id.btnMenu).setOnClickListener {
            drawer.openDrawer(findViewById<View>(R.id.navigationDrawer))
        }

        // Dashboard Cards
        findViewById<LinearLayout>(R.id.cardProfile).setOnClickListener {
            openProfile(studentName)
        }

        findViewById<LinearLayout>(R.id.cardAttendance).setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.cardAssignments).setOnClickListener {
            startActivity(Intent(this, AssignmentActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.cardExams).setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
        }

        // Quick Navigation
        findViewById<TextView>(R.id.quickProfile).setOnClickListener {
            openProfile(studentName)
        }

        findViewById<TextView>(R.id.quickAttendance).setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
        }

        findViewById<TextView>(R.id.quickAssignments).setOnClickListener {
            startActivity(Intent(this, AssignmentActivity::class.java))
        }

        findViewById<TextView>(R.id.quickTimetable).setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
        }

        // Navigation Drawer - Home
        findViewById<TextView>(R.id.navHome).setOnClickListener {
            drawer.closeDrawers()
        }

        // Navigation Drawer - Profile
        findViewById<TextView>(R.id.navProfile).setOnClickListener {
            openProfile(studentName)
            drawer.closeDrawers()
        }

        // Navigation Drawer - Attendance
        findViewById<TextView>(R.id.navAttendance).setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
            drawer.closeDrawers()
        }

        // Navigation Drawer - Assignments
        findViewById<TextView>(R.id.navAssignments).setOnClickListener {
            startActivity(Intent(this, AssignmentActivity::class.java))
            drawer.closeDrawers()
        }

        // Navigation Drawer - Timetable
        findViewById<TextView>(R.id.navExams).setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
            drawer.closeDrawers()
        }

        // Logout
        findViewById<TextView>(R.id.navLogout).setOnClickListener {
            val logoutIntent = Intent(this, LoginActivity::class.java)

            logoutIntent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(logoutIntent)
            finish()
        }
    }

    // Open Profile Activity
    private fun openProfile(studentName: String) {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("studentName", studentName)
        startActivity(intent)
    }
}
