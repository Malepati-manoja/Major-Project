package com.example.nammakelsa.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.R
import com.example.nammakelsa.ui.worker.WorkerRegStep1Activity
import com.google.android.material.card.MaterialCardView

class UserTypeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_type)

        findViewById<MaterialCardView>(R.id.cardWorker).setOnClickListener {
            startActivity(Intent(this, WorkerRegStep1Activity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardCustomer).setOnClickListener {
            // Redirect to Customer Home
            // startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
