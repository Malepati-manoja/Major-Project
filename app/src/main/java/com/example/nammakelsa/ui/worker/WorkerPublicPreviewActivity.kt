package com.example.nammakelsa.ui.worker

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class WorkerPublicPreviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val worker = AppUi.demoWorkers.first()
        val root = AppUi.screen(this, "Public Profile Preview", "This is how customers see your profile.")
        root.addView(AppUi.photoPlaceholder(this, "Profile photo"))
        root.addView(TextView(this).apply {
            text = "${worker.name}\n${worker.skill} badge\nRs.${worker.dailyRate}/day\n${worker.location}\n${worker.experience}\nVerified photos\n${worker.description}"
            textSize = 17f
        })
        repeat(3) { root.addView(AppUi.photoPlaceholder(this, "Verified work photo ${it + 1}")) }
        setContentView(root)
    }
}
