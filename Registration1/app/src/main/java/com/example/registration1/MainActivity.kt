package com.example.registration1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val login = findViewById<Button>(R.id.btnLogin)
        val register = findViewById<TextView>(R.id.tvRegister)

        register.setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
        }

        login.setOnClickListener {
            val enteredEmail = email.text.toString().trim()
            val enteredPassword = password.text.toString()

            val prefs = getSharedPreferences("UserData", MODE_PRIVATE)
            val savedEmail = prefs.getString("email", "")
            val savedPassword = prefs.getString("password", "")
            val savedName = prefs.getString("name", "User")

            if (enteredEmail.isEmpty() || enteredPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if (enteredEmail == savedEmail && enteredPassword == savedPassword) {
                val intent = Intent(this, WelcomeActivity::class.java)
                intent.putExtra("username", savedName)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(
                    this,
                    "Invalid email or password. Please register first.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
