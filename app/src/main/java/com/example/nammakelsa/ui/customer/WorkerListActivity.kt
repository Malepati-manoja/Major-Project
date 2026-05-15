package com.example.nammakelsa.ui.customer

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.nammakelsa.data.FirebaseRepository
import com.example.nammakelsa.ui.AppUi
import com.google.firebase.firestore.ListenerRegistration

class WorkerListActivity : AppCompatActivity() {
    private val repository = FirebaseRepository()
    private var registration: ListenerRegistration? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val skill = intent.getStringExtra("skill").orEmpty()
        renderDemo(skill)
        registration = repository.listenAvailableWorkers(skill.ifBlank { null }, { workers ->
            if (workers.isNotEmpty()) renderWorkers(skill, workers)
        })
    }

    private fun renderDemo(skill: String) {
        val workers = AppUi.demoWorkers.filter { it.available && (skill.isBlank() || it.skill == skill) }
        renderWorkers(skill, workers)
    }

    private fun renderWorkers(skill: String, workers: List<com.example.nammakelsa.data.Worker>) {
        val root = AppUi.screen(this, "Search Results", if (skill.isBlank()) "Available workers near you" else "$skill workers near you")
        workers.forEach { worker ->
            root.addView(AppUi.workerCard(this, worker) {
                startActivity(Intent(this, WorkerDetailsActivity::class.java).putExtra("workerId", worker.workerId))
            })
        }
        if (workers.isEmpty()) root.addView(AppUi.button(this, "No workers found. Change Filters") { finish() })
        setContentView(root)
    }

    override fun onDestroy() {
        registration?.remove()
        super.onDestroy()
    }
}
