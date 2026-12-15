
package com.example.registration1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val welcomeText = findViewById<TextView>(R.id.tvWelcome)

        val username = intent.getStringExtra("username") ?: "User"

        welcomeText.text = "Welcome, $username! 💚"
    }
}
