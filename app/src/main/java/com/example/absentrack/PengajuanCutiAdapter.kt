package com.example.absentrack

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PengajuanCutiAdapter(
    private val dataList: MutableList<PengajuanCuti>,
    private val onApprove: (PengajuanCuti) -> Unit,
    private val onReject: (PengajuanCuti) -> Unit
) : RecyclerView.Adapter<PengajuanCutiAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTanggal: TextView = itemView.findViewById(R.id.tv_tanggal_cuti)
        val tvJenis: TextView = itemView.findViewById(R.id.tv_jenis_cuti)
        val btnSetuju: Button = itemView.findViewById(R.id.btn_setuju)
        val btnTolak: Button = itemView.findViewById(R.id.btn_tolak)
        val btnFavorite: ImageButton = itemView.findViewById(R.id.btn_favorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pengajuan_cuti_admin, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pengajuan = dataList[position]
        holder.tvTanggal.text = "${pengajuan.tanggalMulai} - ${pengajuan.tanggalSelesai}"
        holder.tvJenis.text = pengajuan.jenisCuti

        // Set state icon favorite
        if (CutiRepository.isFavorite(pengajuan)) {
            holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off)
        }

        holder.btnSetuju.setOnClickListener {
            onApprove(pengajuan)
        }

        holder.btnTolak.setOnClickListener {
            onReject(pengajuan)
        }

        holder.btnFavorite.setOnClickListener {
            CutiRepository.toggleFavorite(pengajuan)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = dataList.size
}