package com.example.nammakelsa.ui.worker

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.R
import com.example.nammakelsa.ui.AppUi
import com.google.android.material.textfield.TextInputEditText

class WorkerRegStep1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_reg_step1)

        val actvRole = findViewById<AutoCompleteTextView>(R.id.actvRole)
        val etSalary = findViewById<TextInputEditText>(R.id.etSalary)
        val etExperience = findViewById<TextInputEditText>(R.id.etExperience)
        val btnNext = findViewById<Button>(R.id.btnNext)

        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, AppUi.skills)
        actvRole.setAdapter(adapter)

        btnNext.setOnClickListener {
            val role = actvRole.text.toString()
            val salary = etSalary.text.toString()
            val exp = etExperience.text.toString()

            if (role.isEmpty() || salary.isEmpty() || exp.isEmpty()) {
                AppUi.toast(this, "Please fill all details")
            } else {
                val intent = Intent(this, WorkerRegStep2Activity::class.java)
                // Pass data to next step or use a ViewModel
                startActivity(intent)
            }
        }
    }
}
