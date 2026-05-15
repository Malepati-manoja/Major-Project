package com.example.nammakelsa.ui.customer

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.ui.AppUi

class SavedWorkersActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = AppUi.screen(this, "Saved Workers", "Quickly call favorite workers.")
        AppUi.demoWorkers.take(2).forEach { worker ->
            root.addView(AppUi.workerCard(this, worker) {
                startActivity(Intent(this, WorkerDetailsActivity::class.java).putExtra("workerId", worker.workerId))
            })
        }
        setContentView(root)
    }
}
