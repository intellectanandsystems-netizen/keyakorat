package com.example.sharedpreference

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var ed1: EditText
    private lateinit var ed2: EditText
    private lateinit var btn1: Button
    private var cnt = 0

    private lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize SharedPreferences
        sp = getSharedPreferences("LoginData", Context.MODE_PRIVATE)

        // Retrieve stored login status
        val isLoggedIn = sp.getBoolean("isLoggedIn", false)

        // If already logged in, navigate to HomeActivity
        if (isLoggedIn) {
            navigateToHome()
            return
        }

        ed1 = findViewById(R.id.ed1)
        ed2 = findViewById(R.id.ed2)
        btn1 = findViewById(R.id.btn1)

        btn1.setOnClickListener {
            val user = ed1.text.toString()
            val pass = ed2.text.toString()

            if (user == "admin" && pass == "admin") {
                // Store login status and username
                sp.edit().apply {
                    putBoolean("isLoggedIn", true)
                    putString("username", user)
                    apply()
                }

                Toast.makeText(this, "Welcome", Toast.LENGTH_LONG).show()
                navigateToHome()
            } else {
                cnt++
                if (cnt >= 3) {
                    Toast.makeText(this, "All attempts completed", Toast.LENGTH_LONG).show()
                    btn1.isEnabled = false
                } else {
                    Toast.makeText(
                        this,
                        "Invalid Username or Password. Attempts left: ${3 - cnt}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }
}
