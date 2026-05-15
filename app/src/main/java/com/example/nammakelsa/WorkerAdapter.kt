package com.example.nammakelsa

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nammakelsa.data.Worker

class WorkerAdapter(
    private var workers: List<Worker>,
    private val onItemClick: (Worker) -> Unit
) : RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder>() {

    class WorkerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivProfile: ImageView = view.findViewById(R.id.ivProfile)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvCategory: TextView = view.findViewById(R.id.tvCategory)
        val tvLocation: TextView = view.findViewById(R.id.tvLocation)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_worker, parent, false)
        return WorkerViewHolder(view)
    }

    override fun onBindViewHolder(holder: WorkerViewHolder, position: Int) {
        val worker = workers[position]
        holder.tvName.text = worker.name
        holder.tvCategory.text = worker.category
        holder.tvLocation.text = worker.location
        holder.tvRating.text = "⭐ ${worker.rating} (${worker.reviewCount})"
        holder.tvPrice.text = worker.hourlyRate

        if (worker.profileImageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context).load(worker.profileImageUrl).into(holder.ivProfile)
        } else {
            holder.ivProfile.setImageResource(android.R.drawable.sym_def_app_icon)
        }

        holder.itemView.setOnClickListener { onItemClick(worker) }
    }

    override fun getItemCount() = workers.size

    fun updateList(newWorkers: List<Worker>) {
        workers = newWorkers
        notifyDataSetChanged()
    }
}
