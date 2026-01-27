package com.example.absentrack

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PersetujuanCutiAdapter(private val data: List<PersetujuanCuti>) : RecyclerView.Adapter<PersetujuanCutiAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tanggal: TextView = view.findViewById(R.id.text_view_tanggal_cuti)
        val status: Button = view.findViewById(R.id.button_status_cuti)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_persetujuan_cuti, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]
        holder.tanggal.text = item.tanggal
        holder.status.text = item.status
    }

    override fun getItemCount() = data.size
}