package com.example.nammakelsa.ui.customer

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi
import com.example.nammakelsa.ui.settings.SettingsActivity

class CustomerHomeActivity : AppCompatActivity() {
    private var selectedSkill = "Painter"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = AppUi.screen(this, "Find Workers", "Search worker near you.")
        root.addView(AppUi.field(this, "Search by skill or worker name"))
        root.addView(TextView(this).apply { text = "Skill categories"; textSize = 16f })
        val chips = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        AppUi.skills.take(4).forEach { skill ->
            chips.addView(AppUi.chip(this, skill) {
                selectedSkill = skill
                AppUi.toast(this, "$skill selected")
            })
        }
        root.addView(chips)
        root.addView(TextView(this).apply { text = "Distance: 1 km  |  2 km  |  5 km  |  10 km"; textSize = 16f })
        root.addView(AppUi.button(this, "Search Available Workers") {
            startActivity(Intent(this, WorkerListActivity::class.java).putExtra("skill", selectedSkill))
        })
        root.addView(AppUi.button(this, "Filters") { startActivity(Intent(this, FilterActivity::class.java)) })
        root.addView(AppUi.button(this, "Saved Workers") { startActivity(Intent(this, SavedWorkersActivity::class.java)) })
        root.addView(AppUi.button(this, "Profile / Settings") { startActivity(Intent(this, SettingsActivity::class.java)) })
        setContentView(root)
    }
}
