
package com.example.expensemate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnLogout.setOnClickListener {

            // Clear saved login session
            val sharedPreferences = getSharedPreferences(
                "ExpenseMateSession",
                MODE_PRIVATE
            )

            sharedPreferences.edit().clear().apply()

            // Navigate to Login
            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()
        }
    }
}
