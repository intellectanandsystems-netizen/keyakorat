
package com.example.expensemate

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    private val navigateRunnable = Runnable {

        val sharedPreferences = getSharedPreferences(
            "ExpenseMateSession",
            MODE_PRIVATE
        )

        val isLoggedIn = sharedPreferences.getBoolean(
            "isLoggedIn",
            false
        )

        if (isLoggedIn) {

            val userId = sharedPreferences.getInt("USER_ID", -1)

            val intent = Intent(
                this,
                DashboardActivity::class.java
            )

            intent.putExtra("USER_ID", userId)
            startActivity(intent)

        } else {

            startActivity(
                Intent(this, LoginActivity::class.java)
            )
        }

        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        handler.postDelayed(navigateRunnable, 2000)
    }

    override fun onDestroy() {
        handler.removeCallbacks(navigateRunnable)
        super.onDestroy()
    }
}
