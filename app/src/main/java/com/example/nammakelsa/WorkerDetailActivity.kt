package com.example.nammakelsa

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.nammakelsa.data.Worker

class WorkerDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_detail)

        val worker = intent.getSerializableExtra("worker") as? Worker ?: return

        val ivDetailProfile = findViewById<ImageView>(R.id.ivDetailProfile)
        val tvDetailName = findViewById<TextView>(R.id.tvDetailName)
        val tvDetailCategory = findViewById<TextView>(R.id.tvDetailCategory)
        val tvDetailBio = findViewById<TextView>(R.id.tvDetailBio)
        val btnCall = findViewById<Button>(R.id.btnCall)

        tvDetailName.text = worker.name
        tvDetailCategory.text = "${worker.category} - ${worker.location}"
        tvDetailBio.text = worker.bio

        if (worker.profileImageUrl.isNotEmpty()) {
            Glide.with(this).load(worker.profileImageUrl).into(ivDetailProfile)
        }

        btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:${worker.phoneNumber}")
            startActivity(intent)
        }
    }
}
