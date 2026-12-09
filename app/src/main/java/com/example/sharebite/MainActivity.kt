
package com.example.sharebite

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val donateButton = findViewById<Button>(R.id.btnDonate)
        val exploreButton = findViewById<Button>(R.id.btnExplore)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        // Donate Food Button
        donateButton.setOnClickListener {
            Toast.makeText(
                this,
                "Donate Food selected 💚",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Explore Food Button
        exploreButton.setOnClickListener {
            Toast.makeText(
                this,
                "Explore Food selected 🥗",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Login Button - Open CustomerActivity
        loginButton.setOnClickListener {

            val intent = Intent(
                this,
                CustomerActivity::class.java
            )

            startActivity(intent)
        }
    }
}
