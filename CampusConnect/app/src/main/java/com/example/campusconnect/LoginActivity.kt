
package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val remember = findViewById<CheckBox>(R.id.cbRemember)

        val prefs = getSharedPreferences(
            "CampusPrefs", MODE_PRIVATE
        )

        email.setText(
            intent.getStringExtra("email")
                ?: prefs.getString("email", "")
        )

        remember.isChecked =
            prefs.getBoolean("remember", false)

        findViewById<Button>(R.id.btnLogin).setOnClickListener {

            val user = email.text.toString().trim()
            val pass = password.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(
                    this, "Enter email and password",
                    Toast.LENGTH_SHORT
                ).show()
            } else {

                prefs.edit().apply {
                    putBoolean("remember", remember.isChecked)
                    putString(
                        "email",
                        if (remember.isChecked) user else ""
                    )
                    apply()
                }

                val dashboard = Intent(
                    this, DashboardActivity::class.java
                )

                dashboard.putExtra("studentName", user)
                startActivity(dashboard)
                finish()
            }
        }

        findViewById<Button>(R.id.btnForgot).setOnClickListener {
            Toast.makeText(
                this,
                "Please contact college administration",
                Toast.LENGTH_SHORT
            ).show()
        }

        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            startActivity(
                Intent(this, RegistrationActivity::class.java)
            )
        }
    }
}
