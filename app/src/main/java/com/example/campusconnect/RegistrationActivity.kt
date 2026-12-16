
package com.example.campusconnect

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class RegistrationActivity : AppCompatActivity() {

    private var photoSelected = false

    private val photoPicker =
        registerForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri ->

            if (uri != null) {
                findViewById<ImageView>(
                    R.id.imgProfile
                ).setImageURI(uri)

                photoSelected = true
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        // Find views
        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val mobile = findViewById<EditText>(R.id.etMobile)

        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword =
            findViewById<EditText>(R.id.etConfirmPassword)

        val course = findViewById<Spinner>(R.id.spCourse)
        val semester = findViewById<Spinner>(R.id.spSemester)

        val gender = findViewById<RadioGroup>(R.id.rgGender)
        val dob = findViewById<Button>(R.id.btnDOB)
        val profile = findViewById<ImageView>(R.id.imgProfile)
        val submit = findViewById<Button>(R.id.btnSubmit)

        // Course Spinner
        val courses = arrayOf(
            "Select Course", "BCA", "BBA",
            "B.Com", "B.Sc", "BA", "MCA", "MBA"
        )

        course.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            courses
        )

        // Semester Spinner
        val semesters = arrayOf(
            "Select Semester", "Semester 1",
            "Semester 2", "Semester 3",
            "Semester 4", "Semester 5", "Semester 6"
        )

        semester.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            semesters
        )

        // Date of Birth Picker
        dob.setOnClickListener {

            val cal = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, day ->

                    dob.text = "$day/${month + 1}/$year"

                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).apply {
                datePicker.maxDate = System.currentTimeMillis()
            }.show()
        }

        // Profile Photo Picker
        profile.setOnClickListener {
            photoPicker.launch("image/*")
        }

        // Submit Registration
        submit.setOnClickListener {

            val studentName = name.text.toString().trim()
            val studentEmail = email.text.toString().trim()
            val studentMobile = mobile.text.toString().trim()

            val studentPassword = password.text.toString()
            val confirmPass = confirmPassword.text.toString()

            val genderId = gender.checkedRadioButtonId

            // Empty field validation
            if (studentName.isEmpty() ||
                studentEmail.isEmpty() ||
                studentMobile.isEmpty() ||
                studentPassword.isEmpty() ||
                confirmPass.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Email validation
            if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(studentEmail).matches()) {

                email.error = "Enter valid email address"
                return@setOnClickListener
            }

            // Mobile validation
            if (studentMobile.length != 10) {
                mobile.error = "Enter valid 10 digit mobile number"
                return@setOnClickListener
            }

            // Password validation
            if (studentPassword.length < 6) {
                password.error = "Password must contain at least 6 characters"
                return@setOnClickListener
            }

            // Confirm Password validation
            if (studentPassword != confirmPass) {
                confirmPassword.error = "Password does not match"
                return@setOnClickListener
            }

            // Course validation
            if (course.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select course",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Semester validation
            if (semester.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select semester",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Gender validation
            if (genderId == -1) {
                Toast.makeText(
                    this,
                    "Please select gender",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // DOB validation
            if (dob.text.toString() == "Select Date of Birth") {
                Toast.makeText(
                    this,
                    "Please select date of birth",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Photo validation
            if (!photoSelected) {
                Toast.makeText(
                    this,
                    "Please select profile photo",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val selectedGender =
                findViewById<RadioButton>(genderId).text.toString()

            // Registration success (database not connected yet)
            Toast.makeText(
                this,
                "Registration Successful!",
                Toast.LENGTH_LONG
            ).show()

            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            intent.putExtra("email", studentEmail)

            startActivity(intent)
            finish()
        }
    }
}
