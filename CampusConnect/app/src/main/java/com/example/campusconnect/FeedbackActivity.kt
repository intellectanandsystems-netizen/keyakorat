
package com.example.campusconnect

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FeedbackActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feedback)

        val etSubject = findViewById<EditText>(R.id.etSubject)
        val etFaculty = findViewById<EditText>(R.id.etFaculty)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val etFeedback = findViewById<EditText>(R.id.etFeedback)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitFeedback)

        btnSubmit.setOnClickListener {

            val subject = etSubject.text.toString().trim()
            val faculty = etFaculty.text.toString().trim()
            val feedback = etFeedback.text.toString().trim()
            val rating = ratingBar.rating

            if (subject.isEmpty()) {
                etSubject.error = "Enter subject name"
                etSubject.requestFocus()
                return@setOnClickListener
            }

            if (faculty.isEmpty()) {
                etFaculty.error = "Enter faculty name"
                etFaculty.requestFocus()
                return@setOnClickListener
            }

            if (feedback.isEmpty()) {
                etFeedback.error = "Enter your feedback"
                etFeedback.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Feedback submitted successfully! Thank you.",
                Toast.LENGTH_LONG
            ).show()

            etSubject.text.clear()
            etFaculty.text.clear()
            etFeedback.text.clear()
            ratingBar.rating = 4f
        }
    }
}
