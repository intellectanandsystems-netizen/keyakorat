package com.example.campusconnect

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvStudentId: TextView
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvMobile: TextView
    private lateinit var tvCourse: TextView
    private lateinit var tvSemester: TextView
    private lateinit var imgProfile: ImageView

    private var studentId = "CC001"
    private var studentName = "Student Name"
    private var studentEmail = "student@email.com"
    private var studentMobile = "Not provided"
    private var studentCourse = "BCA"
    private var studentSemester = "Semester 5"

    private val prefs by lazy {
        getSharedPreferences("StudentProfile", MODE_PRIVATE)
    }

    // Select and save photo permanently in app storage
    private val photoPicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->

            if (uri != null) {
                try {
                    val photoFile = File(filesDir, "profile_photo.jpg")

                    contentResolver.openInputStream(uri)?.use { input ->
                        photoFile.outputStream().use { output ->
                            input.copyTo(output)
                        }
                    }

                    prefs.edit()
                        .putString("profilePhotoPath", photoFile.absolutePath)
                        .apply()

                    imgProfile.setImageURI(Uri.fromFile(photoFile))

                    Toast.makeText(
                        this,
                        "Photo saved successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Photo could not be saved",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvStudentId = findViewById(R.id.tvStudentId)
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        tvMobile = findViewById(R.id.tvMobile)
        tvCourse = findViewById(R.id.tvCourse)
        tvSemester = findViewById(R.id.tvSemester)
        imgProfile = findViewById(R.id.imgProfile)

        // Load saved details
        studentId = prefs.getString("studentId", "CC001") ?: "CC001"
        studentName = prefs.getString("studentName", "Student Name") ?: "Student Name"
        studentEmail = prefs.getString("email", "student@email.com") ?: "student@email.com"
        studentMobile = prefs.getString("mobile", "Not provided") ?: "Not provided"
        studentCourse = prefs.getString("course", "BCA") ?: "BCA"
        studentSemester = prefs.getString("semester", "Semester 5") ?: "Semester 5"

        displayProfile()

        // Load saved photo
        val photoPath = prefs.getString("profilePhotoPath", null)
        val photoUriStr = prefs.getString("profilePhotoUri", null)

        if (photoPath != null && File(photoPath).exists()) {
            imgProfile.setImageURI(Uri.fromFile(File(photoPath)))
        } else if (photoUriStr != null) {
            try {
                imgProfile.setImageURI(Uri.parse(photoUriStr))
            } catch (_: Exception) {
            }
        }

        // Select photo
        imgProfile.setOnClickListener {
            photoPicker.launch("image/*")
        }

        findViewById<Button>(R.id.btnEditProfile).setOnClickListener {
            editProfile()
        }

        findViewById<Button>(R.id.btnSaveProfile).setOnClickListener {
            saveProfile()
        }
    }

    private fun displayProfile() {
        tvStudentId.text = "Student ID: $studentId"
        tvName.text = "Name: $studentName"
        tvEmail.text = "Email: $studentEmail"
        tvMobile.text = "Mobile: $studentMobile"
        tvCourse.text = "Course: $studentCourse"
        tvSemester.text = "Semester: $studentSemester"
    }

    private fun editProfile() {

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 10, 40, 10)

        val nameInput = EditText(this)
        nameInput.hint = "Enter Name"
        nameInput.setText(studentName)

        val emailInput = EditText(this)
        emailInput.hint = "Enter Email"
        emailInput.inputType =
            android.text.InputType.TYPE_CLASS_TEXT or
                    android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        emailInput.setText(studentEmail)

        val mobileInput = EditText(this)
        mobileInput.hint = "Enter Mobile Number"
        mobileInput.inputType =
            android.text.InputType.TYPE_CLASS_PHONE
        mobileInput.setText(
            if (studentMobile == "Not provided") "" else studentMobile
        )

        val courseInput = EditText(this)
        courseInput.hint = "Enter Course"
        courseInput.setText(studentCourse)

        val semesterInput = EditText(this)
        semesterInput.hint = "Enter Semester"
        semesterInput.setText(studentSemester)

        layout.addView(nameInput)
        layout.addView(emailInput)
        layout.addView(mobileInput)
        layout.addView(courseInput)
        layout.addView(semesterInput)

        val dialog = AlertDialog.Builder(this)
            .setTitle("Edit Profile")
            .setView(layout)
            .setPositiveButton("Update", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener {

                    val newName = nameInput.text.toString().trim()
                    val newEmail = emailInput.text.toString().trim()
                    val newMobile = mobileInput.text.toString().trim()

                    if (newName.isEmpty() || newEmail.isEmpty()) {
                        Toast.makeText(
                            this,
                            "Please enter name and email",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    if (!android.util.Patterns.EMAIL_ADDRESS
                            .matcher(newEmail).matches()) {
                        emailInput.error = "Enter valid email"
                        return@setOnClickListener
                    }

                    if (newMobile.isNotEmpty() &&
                        (newMobile.length != 10 || !newMobile.all { it.isDigit() })) {
                        mobileInput.error = "Enter 10 digit mobile number"
                        return@setOnClickListener
                    }

                    studentName = newName
                    studentEmail = newEmail
                    studentMobile =
                        newMobile.ifEmpty { "Not provided" }

                    studentCourse = courseInput.text.toString().trim()
                    studentSemester = semesterInput.text.toString().trim()

                    displayProfile()

                    Toast.makeText(
                        this,
                        "Details updated! Click Save Profile.",
                        Toast.LENGTH_SHORT
                    ).show()

                    dialog.dismiss()
                }
        }

        dialog.show()
    }

    private fun saveProfile() {

        prefs.edit().apply {
            putString("studentId", studentId)
            putString("studentName", studentName)
            putString("email", studentEmail)
            putString("mobile", studentMobile)
            putString("course", studentCourse)
            putString("semester", studentSemester)
            apply()
        }

        Toast.makeText(
            this,
            "Profile Saved Successfully!",
            Toast.LENGTH_SHORT
        ).show()

        // Return to Dashboard
        val intent = Intent(this, DashboardActivity::class.java)
        intent.putExtra("studentName", studentName)

        intent.flags =
            Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP

        startActivity(intent)
        finish()
    }
}
