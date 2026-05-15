package com.example.nammakelsa.ui.onboarding

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi
import com.example.nammakelsa.ui.auth.LoginActivity

class OnboardingActivity : AppCompatActivity() {
    private var page = 0
    private val pages = listOf(
        "Discover Skilled Workers" to "Find painters, tilers, gardeners, plumbers and more near your location.",
        "Digital Identity for Workers" to "Workers can create profiles with skills, photos, rates and availability.",
        "Direct Hiring" to "Customers can call workers directly without middlemen."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    private fun render() {
        val root = AppUi.screen(this, pages[page].first, pages[page].second)
        root.addView(TextView(this).apply {
            text = "${page + 1} / ${pages.size}"
            textSize = 16f
        })
        root.addView(AppUi.button(this, if (page == pages.lastIndex) "Get Started" else "Next") {
            if (page == pages.lastIndex) openLogin() else {
                page += 1
                render()
            }
        })
        root.addView(AppUi.button(this, "Skip") { openLogin() })
        setContentView(root)
    }

    private fun openLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
