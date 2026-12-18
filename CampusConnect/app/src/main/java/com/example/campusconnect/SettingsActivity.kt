
package com.example.campusconnect

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class SettingsActivity : AppCompatActivity() {

    private val profilePrefs by lazy {
        getSharedPreferences("StudentProfile", MODE_PRIVATE)
    }

    private val settingsPrefs by lazy {
        getSharedPreferences("CampusSettings", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // EDIT PROFILE
        findViewById<TextView>(R.id.btnEditProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // CHANGE PASSWORD
        findViewById<TextView>(R.id.btnChangePassword).setOnClickListener {
            showChangePasswordDialog()
        }

        // NOTIFICATION SETTINGS
        findViewById<TextView>(R.id.btnNotifications).setOnClickListener {
            showNotificationSettings()
        }

        // DARK MODE
        findViewById<TextView>(R.id.btnDarkMode).setOnClickListener {
            showDarkModeSettings()
        }

        // ABOUT
        findViewById<TextView>(R.id.btnAbout).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("CampusConnect")
                .setMessage("CampusConnect - Your Academic Hub")
                .setPositiveButton("OK", null)
                .show()
        }

        // LOGOUT
        findViewById<TextView>(R.id.btnLogout).setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Logout") { _, _ ->

                    val intent = Intent(this, LoginActivity::class.java)

                    intent.flags =
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)
                    finish()
                }
                .show()
        }
    }

    // CHANGE PASSWORD
    private fun showChangePasswordDialog() {

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL

            val padding = (20 * resources.displayMetrics.density).toInt()
            setPadding(padding, 10, padding, 0)
        }

        val oldPassword = EditText(this).apply {
            hint = "Enter current password"
            inputType = InputType.TYPE_CLASS_TEXT or
                    InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        val newPassword = EditText(this).apply {
            hint = "Enter new password"
            inputType = InputType.TYPE_CLASS_TEXT or
                    InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        val confirmPassword = EditText(this).apply {
            hint = "Confirm new password"
            inputType = InputType.TYPE_CLASS_TEXT or
                    InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        layout.addView(oldPassword)
        layout.addView(newPassword)
        layout.addView(confirmPassword)

        AlertDialog.Builder(this)
            .setTitle("Change Password")
            .setView(layout)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Update") { _, _ ->

                val old = oldPassword.text.toString()
                val new = newPassword.text.toString()
                val confirm = confirmPassword.text.toString()

                val savedPassword = profilePrefs.getString("password", null)

                when {
                    old.isEmpty() || new.isEmpty() || confirm.isEmpty() -> {
                        Toast.makeText(
                            this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    savedPassword == null || old != savedPassword -> {
                        Toast.makeText(
                            this,
                            "Current password is incorrect",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    new.length < 6 -> {
                        Toast.makeText(
                            this,
                            "Password must contain at least 6 characters",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    new != confirm -> {
                        Toast.makeText(
                            this,
                            "New passwords do not match",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    else -> {
                        profilePrefs.edit()
                            .putString("password", new)
                            .apply()

                        Toast.makeText(
                            this,
                            "Password updated successfully!",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
            .show()
    }

    // NOTIFICATION SETTINGS
    private fun showNotificationSettings() {

        val isEnabled =
            settingsPrefs.getBoolean("notifications_enabled", true)

        val options = arrayOf(
            "Notifications ON",
            "Notifications OFF"
        )

        AlertDialog.Builder(this)
            .setTitle("Notification Settings")
            .setSingleChoiceItems(options, if (isEnabled) 0 else 1) {
                    dialog, which ->

                val enabled = which == 0

                settingsPrefs.edit()
                    .putBoolean("notifications_enabled", enabled)
                    .apply()

                Toast.makeText(
                    this,
                    if (enabled) "Notifications enabled"
                    else "Notifications disabled",
                    Toast.LENGTH_SHORT
                ).show()

                dialog.dismiss()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // DARK MODE SETTINGS
    private fun showDarkModeSettings() {

        val options = arrayOf(
            "Light Mode",
            "Dark Mode",
            "System Default"
        )

        val savedMode = settingsPrefs.getString("app_theme", "system")

        val selected = when (savedMode) {
            "light" -> 0
            "dark" -> 1
            else -> 2
        }

        AlertDialog.Builder(this)
            .setTitle("Choose App Theme")
            .setSingleChoiceItems(options, selected) { dialog, which ->

                val mode = when (which) {

                    0 -> {
                        settingsPrefs.edit()
                            .putString("app_theme", "light")
                            .apply()

                        AppCompatDelegate.MODE_NIGHT_NO
                    }

                    1 -> {
                        settingsPrefs.edit()
                            .putString("app_theme", "dark")
                            .apply()

                        AppCompatDelegate.MODE_NIGHT_YES
                    }

                    else -> {
                        settingsPrefs.edit()
                            .putString("app_theme", "system")
                            .apply()

                        AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                    }
                }

                AppCompatDelegate.setDefaultNightMode(mode)
                dialog.dismiss()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
