package com.example.pixora.ui

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.pixora.MainActivity
import com.example.pixora.databinding.ActivitySplashScreenBinding
import com.example.pixora.ui.auth.RegisterActivity

@SuppressLint("CustomSplashScreen")
class SplashScreen : AppCompatActivity() {

    private lateinit var binding: ActivitySplashScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val sharedPreferences = getSharedPreferences("login", Context.MODE_PRIVATE)
        val isLoggedIn = sharedPreferences.getBoolean("loginStatus", false)

        Handler(Looper.getMainLooper()).postDelayed({

            if (isLoggedIn) {
                // ✅ User already logged in
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                // ❌ User not logged in
                startActivity(Intent(this, RegisterActivity::class.java))
            }

            finish()

        }, 3000)
    }
}