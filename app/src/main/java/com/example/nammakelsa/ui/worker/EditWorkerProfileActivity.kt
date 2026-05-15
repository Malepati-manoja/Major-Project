package com.example.nammakelsa.ui.worker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class EditWorkerProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val worker = AppUi.demoWorkers.first()
        val root = AppUi.screen(this, "Edit Worker Profile", "Update details customers see.")
        listOf(
            AppUi.field(this, "Name", worker.name),
            AppUi.field(this, "Skill type", worker.skill),
            AppUi.field(this, "Daily rate", worker.dailyRate.toString()),
            AppUi.field(this, "Location", worker.location),
            AppUi.field(this, "Experience", worker.experience),
            AppUi.field(this, "Phone number", worker.phone)
        ).forEach(root::addView)
        root.addView(AppUi.button(this, "Save Changes") {
            AppUi.toast(this, "Profile saved")
            finish()
        })
        root.addView(AppUi.button(this, "Cancel") { finish() })
        setContentView(root)
    }
}
