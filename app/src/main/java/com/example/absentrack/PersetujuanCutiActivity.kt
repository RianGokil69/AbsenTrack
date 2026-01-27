package com.example.absentrack

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PersetujuanCutiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_persetujuan_cuti)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_persetujuan_cuti)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view_persetujuan_cuti)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Mengambil data dari Repository (yang sudah disetujui admin)
        val listDisetujui = CutiRepository.getDaftarDisetujui()
        
        // Konversi dari PengajuanCuti ke PersetujuanCuti (model untuk adapter)
        val data = listDisetujui.map { pengajuan ->
            PersetujuanCuti(
                tanggal = "${pengajuan.tanggalMulai} - ${pengajuan.tanggalSelesai}",
                status = "Disetujui"
            )
        }

        // Tampilkan pesan kosong jika tidak ada data
        // (Opsional, jika ingin menambahkan TextView empty state di layout xml-nya nanti)
        // Untuk sekarang kita pasang adapter saja
        
        recyclerView.adapter = PersetujuanCutiAdapter(data)
    }
}