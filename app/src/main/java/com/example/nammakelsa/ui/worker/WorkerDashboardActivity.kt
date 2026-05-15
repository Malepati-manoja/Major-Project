package com.example.nammakelsa.ui.worker

import android.content.Intent
import android.os.Bundle
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.nammakelsa.data.FirebaseRepository
import com.example.nammakelsa.ui.AppUi
import kotlinx.coroutines.launch

class WorkerDashboardActivity : AppCompatActivity() {
    private val repository = FirebaseRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val worker = AppUi.demoWorkers.first()
        val root = AppUi.screen(this, "Worker Dashboard", "Manage availability, profile and work photos.")
        root.addView(AppUi.photoPlaceholder(this, "Profile photo"))
        root.addView(TextView(this).apply {
            text = "${worker.name}\n${worker.skill}\nRs.${worker.dailyRate}/day\n${worker.experience}"
            textSize = 18f
        })
        root.addView(Switch(this).apply {
            text = "Available for Work Today"
            isChecked = worker.available
            setOnCheckedChangeListener { _, checked ->
                lifecycleScope.launch {
                    repository.updateAvailability(worker.workerId, checked)
                }
                AppUi.toast(this@WorkerDashboardActivity, if (checked) "Customers can now find you" else "You are hidden from available search")
            }
        })
        root.addView(AppUi.button(this, "Edit Profile") { startActivity(Intent(this, EditWorkerProfileActivity::class.java)) })
        root.addView(AppUi.button(this, "Work Gallery") { startActivity(Intent(this, WorkGalleryActivity::class.java)) })
        root.addView(AppUi.button(this, "Preview Public Profile") { startActivity(Intent(this, WorkerPublicPreviewActivity::class.java)) })
        setContentView(root)
    }
}
