package com.example.nammakelsa.ui.customer

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class WorkerDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val workerId = intent.getStringExtra("workerId")
        val worker = AppUi.demoWorkers.firstOrNull { it.workerId == workerId } ?: AppUi.demoWorkers.first()
        val root = AppUi.screen(this, worker.name, "Full worker profile")
        root.addView(AppUi.photoPlaceholder(this, "Profile photo"))
        root.addView(TextView(this).apply {
            text = "${worker.skill}\nRs.${worker.dailyRate}/day\n${worker.location}\n1.5 km away\n${worker.experience}\n${if (worker.available) "Available Today" else "Not available"}\nVerified badge\n${worker.description}"
            textSize = 17f
        })
        repeat(3) { root.addView(AppUi.photoPlaceholder(this, "Work gallery photo ${it + 1}")) }
        root.addView(AppUi.button(this, "Call Worker") { AppUi.dial(this, worker.phone) })
        root.addView(AppUi.button(this, "Save Worker") { AppUi.toast(this, "Saved worker") })
        setContentView(root)
    }
}
