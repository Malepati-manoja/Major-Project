package com.example.nammakelsa.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.tasks.await

class FirebaseRepository {
    
    private val db: FirebaseFirestore? by lazy {
        try {
            FirebaseFirestore.getInstance()
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Firebase not initialized: ${e.message}")
            null
        }
    }
    
    private val workersCollection = db?.collection("workers")

    suspend fun getWorkers(): List<Worker> {
        val firestore = db
        if (firestore == null) return getDemoWorkers()

        return try {
            val snapshot = workersCollection?.get()?.await()
            if (snapshot == null || snapshot.isEmpty) {
                getDemoWorkers()
            } else {
                snapshot.toObjects(Worker::class.java)
            }
        } catch (e: Exception) {
            getDemoWorkers()
        }
    }

    fun listenAvailableWorkers(role: String?, onUpdate: (List<Worker>) -> Unit): ListenerRegistration? {
        val query = if (role != null) {
            workersCollection?.whereEqualTo("role", role)?.whereEqualTo("available", true)
        } else {
            workersCollection?.whereEqualTo("available", true)
        }
        
        return query?.addSnapshotListener { snapshot, error ->
            if (error != null) return@addSnapshotListener
            val workers = snapshot?.toObjects(Worker::class.java) ?: emptyList()
            onUpdate(workers)
        }
    }

    suspend fun updateAvailability(workerId: String, available: Boolean) {
        try {
            workersCollection?.document(workerId)?.update("available", available)?.await()
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Error updating availability: ${e.message}")
        }
    }

    suspend fun addWorker(worker: Worker): Boolean {
        val firestore = db ?: return false
        return try {
            val docRef = firestore.collection("workers").document()
            val workerWithId = worker.copy(id = docRef.id)
            docRef.set(workerWithId).await()
            true
        } catch (e: Exception) {
            false
        }
    }

    fun getDemoWorkers(): List<Worker> {
        return listOf(
            Worker(id = "W001", name = "Ramesh Kumar", phone = "9876543210", role = "Painter", salary = 800, city = "Bangalore", area = "Jayanagar", experience = "5 years", description = "Expert in interior painting.", available = true),
            Worker(id = "W002", name = "Suresh Gowda", phone = "9876543211", role = "Plumber", salary = 700, city = "Bangalore", area = "Indiranagar", experience = "4 years", description = "Leakage and pipe specialist.", available = true),
            Worker(id = "W003", name = "Anitha", phone = "9876543212", role = "Gardener", salary = 650, city = "Bangalore", area = "Koramangala", experience = "6 years", description = "Garden maintenance expert.", available = true),
            Worker(id = "W004", name = "Mahesh", phone = "9876543213", role = "Electrician", salary = 900, city = "Bangalore", area = "Whitefield", experience = "7 years", description = "Home electrical wiring specialist.", available = false)
        )
    }
}
