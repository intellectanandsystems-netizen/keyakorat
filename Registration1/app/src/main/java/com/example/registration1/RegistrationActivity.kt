
package com.example.registration1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.CheckBox
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistrationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        // Find Views
        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val phone = findViewById<EditText>(R.id.etMobile)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword =
            findViewById<EditText>(R.id.etConfirmPassword)

        val gender = findViewById<RadioGroup>(R.id.rgGender)
        val course = findViewById<Spinner>(R.id.spCourse)
        val terms = findViewById<CheckBox>(R.id.cbTerms)

        val register = findViewById<Button>(R.id.btnRegister)
        val clear = findViewById<Button>(R.id.btnClear)

        // Course Spinner
        val courses = arrayOf(
            "Select Course",
            "BCA",
            "BBA",
            "B.Com",
            "B.Sc",
            "BA",
            "MCA",
            "MBA",
            "M.Sc",
            "Other"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            courses
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        course.adapter = adapter

        // Register Button
        register.setOnClickListener {

            val userName = name.text.toString().trim()
            val userEmail = email.text.toString().trim()
            val userPhone = phone.text.toString().trim()
            val userPassword = password.text.toString()
            val confirm = confirmPassword.text.toString()

            val selectedGender = when (gender.checkedRadioButtonId) {
                R.id.rbMale -> "Male"
                R.id.rbFemale -> "Female"
                R.id.rbOther -> "Other"
                else -> ""
            }

            val selectedCourse = course.selectedItem.toString()

            // Validation
            if (userName.isEmpty() || userEmail.isEmpty() ||
                userPhone.isEmpty() || userPassword.isEmpty() ||
                confirm.isEmpty()) {

                Toast.makeText(
                    this, "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(userEmail).matches()) {

                Toast.makeText(
                    this, "Enter a valid email",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (userPhone.length != 10) {

                Toast.makeText(
                    this, "Enter valid 10 digit mobile number",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (userPassword.length < 6) {

                Toast.makeText(
                    this, "Password must have at least 6 characters",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (userPassword != confirm) {

                Toast.makeText(
                    this, "Passwords do not match",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (selectedGender.isEmpty()) {

                Toast.makeText(
                    this, "Please select gender",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (course.selectedItemPosition == 0) {

                Toast.makeText(
                    this, "Please select a course",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (!terms.isChecked) {

                Toast.makeText(
                    this, "Please accept Terms and Conditions",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // Save Registration Data
                val prefs = getSharedPreferences(
                    "UserData", MODE_PRIVATE
                )

                prefs.edit().apply {
                    putString("name", userName)
                    putString("email", userEmail)
                    putString("phone", userPhone)
                    putString("password", userPassword)
                    putString("gender", selectedGender)
                    putString("course", selectedCourse)
                    apply()
                }

                Toast.makeText(
                    this,
                    "Registration successful! Please login.",
                    Toast.LENGTH_LONG
                ).show()

                finish()
            }
        }

        // Clear Button
        clear.setOnClickListener {

            name.text.clear()
            email.text.clear()
            phone.text.clear()
            password.text.clear()
            confirmPassword.text.clear()

            gender.clearCheck()
            course.setSelection(0)
            terms.isChecked = false

            Toast.makeText(
                this,
                "Form cleared successfully",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
