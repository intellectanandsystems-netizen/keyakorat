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
    private var selectedPhotoUri: String? = null

    private val photoPicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                findViewById<ImageView>(R.id.imgProfile).setImageURI(uri)
                selectedPhotoUri = uri.toString()
                photoSelected = true
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val mobile = findViewById<EditText>(R.id.etMobile)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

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

            if (studentName.isEmpty() ||
                studentEmail.isEmpty() ||
                studentMobile.isEmpty() ||
                studentPassword.isEmpty() ||
                confirmPass.isEmpty()
            ) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(studentEmail).matches()) {
                email.error = "Enter valid email address"
                return@setOnClickListener
            }

            if (studentMobile.length != 10) {
                mobile.error = "Enter valid 10 digit mobile number"
                return@setOnClickListener
            }

            if (studentPassword.length < 6) {
                password.error = "Password must contain at least 6 characters"
                return@setOnClickListener
            }

            if (studentPassword != confirmPass) {
                confirmPassword.error = "Password does not match"
                return@setOnClickListener
            }

            if (course.selectedItemPosition == 0) {
                Toast.makeText(this, "Please select course", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (semester.selectedItemPosition == 0) {
                Toast.makeText(this, "Please select semester", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (genderId == -1) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (dob.text.toString() == "Select Date of Birth") {
                Toast.makeText(this, "Please select date of birth", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!photoSelected || selectedPhotoUri == null) {
                Toast.makeText(this, "Please select profile photo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedGender =
                findViewById<RadioButton>(genderId).text.toString()

            // Save to StudentProfile preferences
            getSharedPreferences("StudentProfile", MODE_PRIVATE).edit().apply {
                putString("studentId", "CC" + (100..999).random())
                putString("studentName", studentName)
                putString("email", studentEmail)
                putString("mobile", studentMobile)
                putString("course", course.selectedItem.toString())
                putString("semester", semester.selectedItem.toString())
                putString("gender", selectedGender)
                putString("dob", dob.text.toString())
                putString("password", studentPassword)
                putString("profilePhotoUri", selectedPhotoUri)
                apply()
            }

            Toast.makeText(
                this,
                "Registration Successful!",
                Toast.LENGTH_LONG
            ).show()

            val loginIntent = Intent(this, LoginActivity::class.java)
            loginIntent.putExtra("email", studentEmail)
            loginIntent.putExtra("photoUri", selectedPhotoUri)

            startActivity(loginIntent)
            finish()
        }
    }
}
