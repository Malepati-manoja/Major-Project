package com.example.nammakelsa.ui.worker

import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class WorkGalleryActivity : AppCompatActivity() {
    private var uploadedCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    private fun render() {
        val root = AppUi.screen(this, "Work Gallery", "Upload up to 3 recent work photos.")
        val grid = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        repeat(3) { index ->
            grid.addView(AppUi.photoPlaceholder(this, if (index < uploadedCount) "Work photo ${index + 1}" else "Empty photo slot"))
        }
        root.addView(grid)
        root.addView(AppUi.button(this, "Select Image") {
            if (uploadedCount < 3) {
                uploadedCount += 1
                AppUi.toast(this, "Photo slot added. Connect Firebase Storage for real upload.")
                render()
            } else AppUi.toast(this, "Only 3 work photos are allowed")
        })
        root.addView(AppUi.button(this, "Delete Last Photo") {
            if (uploadedCount > 0) uploadedCount -= 1
            render()
        })
        setContentView(root)
    }
}
