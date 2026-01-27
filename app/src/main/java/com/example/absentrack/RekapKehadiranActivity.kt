package com.example.absentrack

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RekapKehadiranActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: KehadiranAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rekap_kehadiran)

        val toolbar = findViewById<Toolbar>(R.id.toolbar_rekap)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        recyclerView = findViewById(R.id.recycler_view_kehadiran)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Ambil data dari AttendanceData, bukan data statis
        adapter = KehadiranAdapter(AttendanceData.logs)
        recyclerView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        // Perbarui adapter setiap kali activity ini ditampilkan
        adapter.notifyDataSetChanged()
    }
}