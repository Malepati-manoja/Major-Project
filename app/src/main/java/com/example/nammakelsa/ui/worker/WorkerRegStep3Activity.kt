package com.example.nammakelsa.ui.worker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.R
import com.example.nammakelsa.ui.AppUi
import com.google.android.material.textfield.TextInputEditText

class WorkerRegStep3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_reg_step3)

        val etCity = findViewById<TextInputEditText>(R.id.etCity)
        val etArea = findViewById<TextInputEditText>(R.id.etArea)
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            val city = etCity.text.toString()
            val area = etArea.text.toString()

            if (city.isEmpty() || area.isEmpty()) {
                AppUi.toast(this, "Please fill location details")
            } else {
                val intent = Intent(this, WorkerRegStep4Activity::class.java)
                startActivity(intent)
            }
        }
    }
}
