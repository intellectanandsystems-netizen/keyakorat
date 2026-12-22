
package com.example.expensemate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        dbHelper = DatabaseHelper(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        // Autofill registered email
        val registeredEmail = intent.getStringExtra("registered_email")

        if (!registeredEmail.isNullOrEmpty()) {
            etEmail.setText(registeredEmail)
        }

        // Login Button
        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter email and password",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val userId = dbHelper.loginUser(email, password)

            if (userId != -1) {

                // Save login session
                val sharedPreferences = getSharedPreferences(
                    "ExpenseMateSession",
                    MODE_PRIVATE
                )

                sharedPreferences.edit()
                    .putBoolean("isLoggedIn", true)
                    .putInt("USER_ID", userId)
                    .apply()

                Toast.makeText(
                    this,
                    "Login Successful!",
                    Toast.LENGTH_SHORT
                ).show()

                // Navigate to Dashboard
                val dashboardIntent = Intent(
                    this,
                    DashboardActivity::class.java
                )

                dashboardIntent.putExtra("USER_ID", userId)
                startActivity(dashboardIntent)
                finish()

            } else {

                Toast.makeText(
                    this,
                    "Invalid Email or Password",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Register Navigation
        tvRegister.setOnClickListener {
            startActivity(
                Intent(this, RegisterActivity::class.java)
            )
        }
    }
}
