package com.example.absentrack

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AjukanCutiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajukan_cuti)

        val backButton = findViewById<ImageButton>(R.id.back_button_cuti)
        backButton.setOnClickListener {
            finish()
        }

        val spinnerJenisCuti = findViewById<Spinner>(R.id.spinner_jenis_cuti)
        val jenisCutiList = arrayOf("Cuti Tahunan", "Cuti Sakit", "Cuti Melahirkan", "Cuti Alasan Penting")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, jenisCutiList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerJenisCuti.adapter = adapter

        val editTextTanggalMulai = findViewById<EditText>(R.id.edit_text_tanggal_mulai)
        editTextTanggalMulai.setOnClickListener {
            showDatePickerDialog(editTextTanggalMulai)
        }

        val editTextTanggalSelesai = findViewById<EditText>(R.id.edit_text_tanggal_selesai)
        editTextTanggalSelesai.setOnClickListener {
            showDatePickerDialog(editTextTanggalSelesai)
        }

        val buttonKirim = findViewById<Button>(R.id.button_kirim)
        buttonKirim.setOnClickListener {
            val tanggalMulai = editTextTanggalMulai.text.toString()
            val tanggalSelesai = editTextTanggalSelesai.text.toString()
            val jenisCuti = spinnerJenisCuti.selectedItem.toString()

            if (tanggalMulai.isNotEmpty() && tanggalSelesai.isNotEmpty()) {
                val pengajuan = PengajuanCuti(tanggalMulai, tanggalSelesai, jenisCuti)
                CutiRepository.tambahPengajuan(pengajuan)
                Toast.makeText(this, "Pengajuan berhasil dikirim!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Harap isi semua tanggal", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showDatePickerDialog(editText: EditText) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, {
            _, selectedYear, selectedMonth, selectedDay ->
            // Format tanggal yang lebih konsisten (misal: 18 Desember 2025)
            // Namun untuk kesederhanaan saat ini kita gunakan format angka dulu atau format yang diinginkan
            // Sesuai screenshot: "18 Desember 2025"
            // Kita coba pakai format sederhana dulu DD/MM/YYYY agar mudah, 
            // nanti bisa dipercantik pakai SimpleDateFormat
             val selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
            editText.setText(selectedDate)
        }, year, month, day)

        datePickerDialog.show()
    }
}