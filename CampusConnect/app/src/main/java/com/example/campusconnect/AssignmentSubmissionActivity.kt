package com.example.campusconnect

import android.app.AlertDialog
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class AssignmentSubmissionActivity : AppCompatActivity() {

    private lateinit var tvFileName: TextView
    private lateinit var etRemarks: EditText

    private var selectedFileUri: Uri? = null

    // PDF and document picker
    private val filePicker =
        registerForActivityResult(
            ActivityResultContracts.OpenDocument()
        ) { uri: Uri? ->

            if (uri != null) {

                selectedFileUri = uri

                tvFileName.text =
                    uri.lastPathSegment?.substringAfterLast('/')
                        ?: "Selected document"

                Toast.makeText(
                    this,
                    "File selected successfully!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_assignment_submission)

        // Connect XML views
        tvFileName = findViewById(R.id.tvFileName)
        etRemarks = findViewById(R.id.etRemarks)

        val tvTitle = findViewById<TextView>(R.id.tvSubmissionTitle)
        val tvSubject = findViewById<TextView>(R.id.tvSubmissionSubject)
        val tvDueDate = findViewById<TextView>(R.id.tvSubmissionDueDate)

        // Populate details if passed in intent
        intent.getStringExtra("title")?.let { tvTitle.text = it }
        intent.getStringExtra("subject")?.let { tvSubject.text = it }
        intent.getStringExtra("deadline")?.let { tvDueDate.text = "Due Date: $it" }

        val btnUpload = findViewById<Button>(R.id.btnUpload)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // Upload document
        btnUpload.setOnClickListener {

            filePicker.launch(
                arrayOf(
                    "application/pdf",
                    "application/msword",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                )
            )
        }

        // Submit assignment
        btnSubmit.setOnClickListener {

            if (selectedFileUri == null) {

                Toast.makeText(
                    this,
                    "Please upload your assignment first!",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val remarks = etRemarks.text.toString().trim()

            AlertDialog.Builder(this)
                .setTitle("Submission Successful!")
                .setMessage(
                    "Your assignment has been submitted successfully.\n\n" +
                            "File: ${tvFileName.text}\n\n" +
                            "Remarks: ${remarks.ifEmpty { "No remarks" }}"
                )
                .setPositiveButton("Done") { dialog, _ ->
                    dialog.dismiss()
                    finish()
                }
                .show()
        }
    }
}
