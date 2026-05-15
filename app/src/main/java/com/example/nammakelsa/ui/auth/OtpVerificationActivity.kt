package com.example.nammakelsa.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class OtpVerificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val phone = intent.getStringExtra("phone").orEmpty()
        val root = AppUi.screen(this, "Verify OTP", "Demo mode: enter any 6 digit code sent to $phone.")
        root.addView(AppUi.field(this, "OTP"))
        root.addView(AppUi.button(this, "Verify OTP") {
            startActivity(Intent(this, UserTypeActivity::class.java))
            finish()
        })
        setContentView(root)
    }
}
