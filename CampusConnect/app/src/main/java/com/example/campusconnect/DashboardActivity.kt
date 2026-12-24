
package com.example.campusconnect

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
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

        findViewById<CardView>(R.id.cardProfile).setOnClickListener {
            openProfile(studentName)
        }

        findViewById<CardView>(R.id.cardAttendance).setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
        }

        findViewById<CardView>(R.id.cardAssignments).setOnClickListener {
            startActivity(Intent(this, AssignmentActivity::class.java))
        }

        findViewById<CardView>(R.id.cardExams).setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
        }

        findViewById<CardView>(R.id.cardExaminations).setOnClickListener {
            startActivity(Intent(this, ExaminationActivity::class.java))
        }

        // NEW DASHBOARD CARDS

        findViewById<CardView>(R.id.cardResult).setOnClickListener {
            startActivity(Intent(this, ResultActivity::class.java))
        }

        findViewById<CardView>(R.id.cardFees).setOnClickListener {
            startActivity(Intent(this, FeesActivity::class.java))
        }

        findViewById<CardView>(R.id.cardNotice).setOnClickListener {
            startActivity(Intent(this, NoticeActivity::class.java))
        }

        findViewById<CardView>(R.id.cardFeedback).setOnClickListener {
            startActivity(Intent(this, FeedbackActivity::class.java))
        }

        findViewById<CardView>(R.id.cardSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // NEW: PLACEMENT CELL DASHBOARD CARD
        findViewById<CardView>(R.id.cardPlacement).setOnClickListener {
            startActivity(Intent(this, PlacementCellActivity::class.java))
        }

        // NAVIGATION DRAWER - HOME

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            drawer.closeDrawers()
        }

        // NAVIGATION DRAWER - PROFILE

        findViewById<TextView>(R.id.navProfile).setOnClickListener {
            openProfile(studentName)
            drawer.closeDrawers()
        }

        // NAVIGATION DRAWER - ATTENDANCE

        findViewById<TextView>(R.id.navAttendance).setOnClickListener {
            startActivity(Intent(this, AttendanceActivity::class.java))
            drawer.closeDrawers()
        }

        // NAVIGATION DRAWER - ASSIGNMENTS

        findViewById<TextView>(R.id.navAssignments).setOnClickListener {
            startActivity(Intent(this, AssignmentActivity::class.java))
            drawer.closeDrawers()
        }

        // NAVIGATION DRAWER - TIMETABLE

        findViewById<TextView>(R.id.navExams).setOnClickListener {
            startActivity(Intent(this, TimetableActivity::class.java))
            drawer.closeDrawers()
        }

        // NAVIGATION DRAWER - EXAMINATIONS

        findViewById<TextView>(R.id.navExaminations).setOnClickListener {
            startActivity(Intent(this, ExaminationActivity::class.java))
            drawer.closeDrawers()
        }

        // NEW NAVIGATION DRAWER ITEMS

        findViewById<TextView>(R.id.navResult).setOnClickListener {
            startActivity(Intent(this, ResultActivity::class.java))
            drawer.closeDrawers()
        }

        findViewById<TextView>(R.id.navFees).setOnClickListener {
            startActivity(Intent(this, FeesActivity::class.java))
            drawer.closeDrawers()
        }

        findViewById<TextView>(R.id.navNotice).setOnClickListener {
            startActivity(Intent(this, NoticeActivity::class.java))
            drawer.closeDrawers()
        }

        findViewById<TextView>(R.id.navFeedback).setOnClickListener {
            startActivity(Intent(this, FeedbackActivity::class.java))
            drawer.closeDrawers()
        }

        findViewById<TextView>(R.id.navSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
            drawer.closeDrawers()
        }

        // NEW: PLACEMENT CELL DRAWER OPTION
        findViewById<TextView>(R.id.navPlacement).setOnClickListener {
            startActivity(Intent(this, PlacementCellActivity::class.java))
            drawer.closeDrawers()
        }

        // LOGOUT

        findViewById<TextView>(R.id.navLogout).setOnClickListener {

            val logoutIntent = Intent(this, LoginActivity::class.java)

            logoutIntent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(logoutIntent)
            finish()
        }
    }

    // OPEN PROFILE ACTIVITY

    private fun openProfile(studentName: String) {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("studentName", studentName)
        startActivity(intent)
    }
}
