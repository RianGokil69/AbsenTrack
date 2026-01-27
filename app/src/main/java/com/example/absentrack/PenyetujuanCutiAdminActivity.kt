package com.example.absentrack

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class PenyetujuanCutiAdminActivity : AppCompatActivity() {

    private lateinit var adapter: PengajuanCutiAdapter
    private lateinit var tvEmptyState: TextView
    private var fullDataList = mutableListOf<PengajuanCuti>()
    private var filteredList = mutableListOf<PengajuanCuti>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_penyetujuan_cuti_admin)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_penyetujuan_cuti_admin)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        tvEmptyState = findViewById(R.id.tv_empty_state)
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view_pengajuan_cuti)
        recyclerView.layoutManager = LinearLayoutManager(this)

        fullDataList = CutiRepository.getDaftarPengajuan().toMutableList()
        filteredList.addAll(fullDataList)

        adapter = PengajuanCutiAdapter(filteredList,
            onApprove = { pengajuan ->
                CutiRepository.setujuiPengajuan(pengajuan)
                removeItem(pengajuan)
                Toast.makeText(this, "Pengajuan disetujui", Toast.LENGTH_SHORT).show()
            },
            onReject = { pengajuan ->
                AlertDialog.Builder(this)
                    .setTitle("Konfirmasi")
                    .setMessage("Yakin tolak?")
                    .setPositiveButton("Ya") { _, _ ->
                        CutiRepository.tolakPengajuan(pengajuan)
                        removeItem(pengajuan)
                        Toast.makeText(this, "Pengajuan ditolak", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Tidak", null)
                    .show()
            }
        )
        recyclerView.adapter = adapter
        updateVisibility()

        val searchView = findViewById<SearchView>(R.id.search_view)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })
    }

    private fun filter(query: String?) {
        val searchText = query?.lowercase(Locale.getDefault()) ?: ""
        filteredList.clear()
        if (searchText.isEmpty()) {
            filteredList.addAll(fullDataList)
        } else {
            for (item in fullDataList) {
                if (item.tanggalMulai.lowercase().contains(searchText) || 
                    item.tanggalSelesai.lowercase().contains(searchText)) {
                    filteredList.add(item)
                }
            }
        }
        adapter.notifyDataSetChanged()
        updateVisibility()
    }

    private fun removeItem(item: PengajuanCuti) {
        fullDataList.remove(item)
        val index = filteredList.indexOf(item)
        if (index != -1) {
            filteredList.removeAt(index)
            adapter.notifyItemRemoved(index)
        }
        updateVisibility()
    }

    private fun updateVisibility() {
        if (filteredList.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
            findViewById<RecyclerView>(R.id.recycler_view_pengajuan_cuti).visibility = View.GONE
        } else {
            tvEmptyState.visibility = View.GONE
            findViewById<RecyclerView>(R.id.recycler_view_pengajuan_cuti).visibility = View.VISIBLE
        }
    }
}