package com.example.nammakelsa

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.nammakelsa.data.FirebaseRepository
import com.example.nammakelsa.data.Worker
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var rvWorkers: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmptyState: TextView
    private lateinit var adapter: WorkerAdapter
    private val repository = FirebaseRepository()
    private var allWorkers: List<Worker> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvWorkers = findViewById(R.id.rvWorkers)
        progressBar = findViewById(R.id.progressBar)
        tvEmptyState = findViewById(R.id.tvEmptyState)
        val searchEdit = findViewById<EditText>(R.id.searchEdit)
        val fabRegister = findViewById<FloatingActionButton>(R.id.fabRegister)

        adapter = WorkerAdapter(emptyList()) { worker ->
            val intent = Intent(this, WorkerDetailActivity::class.java)
            intent.putExtra("worker", worker)
            startActivity(intent)
        }
        rvWorkers.adapter = adapter

        loadWorkers()

        searchEdit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterWorkers(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        fabRegister.setOnClickListener {
            val intent = Intent(this, RegisterWorkerActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadWorkers() {
        progressBar.visibility = View.VISIBLE
        rvWorkers.visibility = View.GONE
        tvEmptyState.visibility = View.GONE

        lifecycleScope.launch {
            allWorkers = repository.getWorkers()
            progressBar.visibility = View.GONE
            
            if (allWorkers.isEmpty()) {
                tvEmptyState.visibility = View.VISIBLE
                rvWorkers.visibility = View.GONE
            } else {
                tvEmptyState.visibility = View.GONE
                rvWorkers.visibility = View.VISIBLE
                adapter.updateList(allWorkers)
            }
        }
    }

    private fun filterWorkers(query: String) {
        val filtered = allWorkers.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.category.contains(query, ignoreCase = true) ||
            it.location.contains(query, ignoreCase = true)
        }
        adapter.updateList(filtered)
        
        if (filtered.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
            tvEmptyState.text = "No workers match your search."
        } else {
            tvEmptyState.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh list when returning from registration
        loadWorkers()
    }
}
