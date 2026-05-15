package com.example.nammakelsa

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nammakelsa.data.FirebaseRepository
import com.example.nammakelsa.data.Worker
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class RegisterWorkerActivity : AppCompatActivity() {

    private val repository = FirebaseRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_worker)

        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etCategory = findViewById<TextInputEditText>(R.id.etCategory)
        val etLocation = findViewById<TextInputEditText>(R.id.etLocation)
        val etPhone = findViewById<TextInputEditText>(R.id.etPhone)
        val etBio = findViewById<TextInputEditText>(R.id.etBio)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val nameText = etName.text.toString()
            val categoryText = etCategory.text.toString()
            val locationText = etLocation.text.toString()
            val phoneText = etPhone.text.toString()
            val bioText = etBio.text.toString()

            if (nameText.isEmpty() || categoryText.isEmpty() || locationText.isEmpty() || phoneText.isEmpty()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
            } else {
                val newWorker = Worker(
                    name = nameText,
                    skill = categoryText,
                    city = locationText,
                    phone = phoneText,
                    description = bioText,
                    available = true
                )
                
                lifecycleScope.launch {
                    val success = repository.addWorker(newWorker)
                    if (success) {
                        Toast.makeText(this@RegisterWorkerActivity, "Registration Successful!", Toast.LENGTH_LONG).show()
                        finish()
                    } else {
                        Toast.makeText(this@RegisterWorkerActivity, "Failed to register. Check internet or Firebase config.", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }
}
