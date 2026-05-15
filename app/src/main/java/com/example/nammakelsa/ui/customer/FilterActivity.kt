package com.example.nammakelsa.ui.customer

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class FilterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = AppUi.screen(this, "Filters", "Choose skill, distance, rate and availability.")
        val chips = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        AppUi.skills.forEach { skill -> chips.addView(AppUi.chip(this, skill) { AppUi.toast(this, "$skill selected") }) }
        root.addView(chips)
        root.addView(TextView(this).apply { text = "Distance: 1 km / 2 km / 5 km / 10 km"; textSize = 16f })
        root.addView(TextView(this).apply { text = "Daily rate range: Rs.500 - Rs.1200"; textSize = 16f })
        root.addView(Switch(this).apply {
            text = "Available only"
            isChecked = true
        })
        root.addView(AppUi.button(this, "Apply Filters") { finish() })
        setContentView(root)
    }
}
