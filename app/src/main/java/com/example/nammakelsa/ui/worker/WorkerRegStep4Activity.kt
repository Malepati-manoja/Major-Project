package com.example.nammakelsa.ui.worker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.R
import com.example.nammakelsa.ui.AppUi

class WorkerRegStep4Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_reg_step4)

        findViewById<Button>(R.id.btnFinish).setOnClickListener {
            // In a real app, upload image to Firebase Storage and save worker details to Firestore
            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_LONG).show()
            
            // Redirect to Dashboard
            val intent = Intent(this, WorkerDashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
