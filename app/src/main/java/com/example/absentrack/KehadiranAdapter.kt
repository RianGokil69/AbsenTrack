package com.example.absentrack

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class KehadiranAdapter(private val data: List<Kehadiran>) : RecyclerView.Adapter<KehadiranAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tanggal: TextView = view.findViewById(R.id.text_view_tanggal)
        val waktu: TextView = view.findViewById(R.id.text_view_waktu)
        val status: TextView = view.findViewById(R.id.text_view_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kehadiran, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]
        holder.tanggal.text = item.tanggal
        holder.waktu.text = item.waktu
        holder.status.text = item.status
    }

    override fun getItemCount() = data.size
}