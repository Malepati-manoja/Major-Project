package com.example.nammakelsa.ui.worker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.R
import com.example.nammakelsa.ui.AppUi
import com.google.android.material.textfield.TextInputEditText

class WorkerRegStep2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_reg_step2)

        val etMobile = findViewById<TextInputEditText>(R.id.etMobile)
        val etWhatsapp = findViewById<TextInputEditText>(R.id.etWhatsapp)
        val cbSameAsMobile = findViewById<CheckBox>(R.id.cbSameAsMobile)
        val btnNext = findViewById<Button>(R.id.btnNext)

        cbSameAsMobile.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                etWhatsapp.setText(etMobile.text.toString())
                etWhatsapp.isEnabled = false
            } else {
                etWhatsapp.isEnabled = true
            }
        }

        btnNext.setOnClickListener {
            val mobile = etMobile.text.toString()
            val whatsapp = etWhatsapp.text.toString()

            if (mobile.isEmpty() || whatsapp.isEmpty()) {
                AppUi.toast(this, "Please fill contact details")
            } else {
                val intent = Intent(this, WorkerRegStep3Activity::class.java)
                startActivity(intent)
            }
        }
    }
}
