package com.example.nammakelsa.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.R
import com.example.nammakelsa.ui.auth.LoginActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            // In a real app, check if user is logged in via Firebase Auth
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }, 2000)
    }
}
