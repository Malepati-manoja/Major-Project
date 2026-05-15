package com.example.nammakelsa.ui.worker

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class WorkerProfileSetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scrollView = AppUi.scrollScreen(this, "Worker Profile Setup", "Create your digital work identity.")
        val root = scrollView.getChildAt(0) as LinearLayout
        val name = AppUi.field(this, "Full name", "Ramesh")
        val phone = AppUi.field(this, "Phone number", "9876543210")
        val age = AppUi.field(this, "Age", "32")
        val location = AppUi.field(this, "Location", "Bangalore")
        val skill = AppUi.field(this, "Skill type", "Painter")
        val rate = AppUi.field(this, "Daily rate", "800")
        val experience = AppUi.field(this, "Experience", "5 years")
        val description = AppUi.field(this, "Short description", "Experienced home service worker")
        listOf(name, phone, age, location, skill, rate, experience, description).forEach(root::addView)
        root.addView(AppUi.button(this, "Upload Profile Photo") { AppUi.toast(this, "Connect gallery picker here") })
        root.addView(AppUi.button(this, "Save Profile") {
            startActivity(Intent(this, WorkerDashboardActivity::class.java))
            finish()
        })
        setContentView(scrollView)
    }
}
