
package com.example.sharebite

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.animation.ObjectAnimator
import android.animation.AnimatorSet
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<ImageView>(R.id.imgLogo)

        // Floating animation
        val floatAnimation = ObjectAnimator.ofFloat(
            logo, View.TRANSLATION_Y, 0f, -12f, 0f
        ).apply {
            duration = 1400
            repeatCount = ObjectAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
        }

        // Gentle zoom animation
        val scaleX = ObjectAnimator.ofFloat(
            logo, View.SCALE_X, 1f, 1.05f, 1f
        ).apply {
            duration = 1400
            repeatCount = ObjectAnimator.INFINITE
        }

        val scaleY = ObjectAnimator.ofFloat(
            logo, View.SCALE_Y, 1f, 1.05f, 1f
        ).apply {
            duration = 1400
            repeatCount = ObjectAnimator.INFINITE
        }

        // Play all animations together
        AnimatorSet().apply {
            playTogether(floatAnimation, scaleX, scaleY)
            start()
        }

        // Open home screen after 4 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
