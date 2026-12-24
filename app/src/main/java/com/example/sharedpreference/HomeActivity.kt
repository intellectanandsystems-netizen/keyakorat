package com.example.sharedpreference

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.example.sharedpreference.ui.HomeScreen
import com.example.sharedpreference.ui.theme.AppTheme

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (FeatureFlags.isHomeComposeEnabled) {
            val sp = getSharedPreferences("LoginData", Context.MODE_PRIVATE)
            val username = sp.getString("username", "admin") ?: "admin"

            setContent {
                AppTheme {
                    HomeScreen(
                        username = username,
                        onLogout = {
                            sp.edit().apply {
                                putBoolean("isLoggedIn", false)
                                remove("username")
                                apply()
                            }
                            val intent = Intent(this@HomeActivity, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                    )
                }
            }
        } else {
            setContentView(R.layout.activity_home)
        }
    }
}
