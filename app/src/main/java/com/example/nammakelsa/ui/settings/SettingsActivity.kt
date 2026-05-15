package com.example.nammakelsa.ui.settings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = AppUi.screen(this, "Profile / Settings", "Manage account and app preferences.")
        listOf("Edit account", "Change language", "Help", "About app", "Logout").forEach { label ->
            root.addView(AppUi.button(this, label) { AppUi.toast(this, label) })
        }
        setContentView(root)
    }
}
