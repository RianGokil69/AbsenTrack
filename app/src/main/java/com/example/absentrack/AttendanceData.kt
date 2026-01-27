package com.example.absentrack

// Objek singleton untuk menyimpan data kehadiran di memori selama sesi aplikasi berjalan
object AttendanceData {
    // Menggunakan linked list untuk efisiensi penambahan data
    val logs = mutableListOf<Kehadiran>()
}