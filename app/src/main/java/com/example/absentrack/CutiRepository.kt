package com.example.absentrack

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object CutiRepository {
    private val daftarPengajuan = mutableListOf<PengajuanCuti>()
    private val daftarDisetujui = mutableListOf<PengajuanCuti>()
    private val daftarFavorite = mutableSetOf<String>()
    private lateinit var sharedPreferences: SharedPreferences
    private val gson = Gson()

    fun init(context: Context) {
        sharedPreferences = context.getSharedPreferences("cuti_prefs", Context.MODE_PRIVATE)
        
        // 1. Muat Status Favorite
        val savedFavorites = sharedPreferences.getStringSet("favorites", emptySet())
        daftarFavorite.clear()
        if (savedFavorites != null) {
            daftarFavorite.addAll(savedFavorites)
        }

        // 2. Muat Daftar Pengajuan (JSON ke List)
        val jsonPengajuan = sharedPreferences.getString("json_pengajuan", null)
        if (jsonPengajuan != null) {
            val type = object : TypeToken<MutableList<PengajuanCuti>>() {}.type
            val list: MutableList<PengajuanCuti> = gson.fromJson(jsonPengajuan, type)
            daftarPengajuan.clear()
            daftarPengajuan.addAll(list)
        }

        // 3. Muat Daftar Disetujui (JSON ke List)
        val jsonDisetujui = sharedPreferences.getString("json_disetujui", null)
        if (jsonDisetujui != null) {
            val type = object : TypeToken<MutableList<PengajuanCuti>>() {}.type
            val list: MutableList<PengajuanCuti> = gson.fromJson(jsonDisetujui, type)
            daftarDisetujui.clear()
            daftarDisetujui.addAll(list)
        }
    }

    private fun saveData() {
        if (!::sharedPreferences.isInitialized) return
        val editor = sharedPreferences.edit()
        
        // Simpan semua data ke SharedPreferences
        editor.putStringSet("favorites", daftarFavorite.toSet())
        editor.putString("json_pengajuan", gson.toJson(daftarPengajuan))
        editor.putString("json_disetujui", gson.toJson(daftarDisetujui))
        editor.apply()
    }

    fun tambahPengajuan(pengajuan: PengajuanCuti) {
        daftarPengajuan.add(pengajuan)
        saveData()
    }

    fun getDaftarPengajuan(): List<PengajuanCuti> {
        return daftarPengajuan.toList()
    }
    
    fun setujuiPengajuan(pengajuan: PengajuanCuti) {
        if (daftarPengajuan.contains(pengajuan)) {
            daftarPengajuan.remove(pengajuan)
            daftarDisetujui.add(pengajuan)
            saveData()
        }
    }
    
    fun tolakPengajuan(pengajuan: PengajuanCuti) {
         if (daftarPengajuan.remove(pengajuan)) {
             saveData()
         }
    }

    fun getDaftarDisetujui(): List<PengajuanCuti> {
        return daftarDisetujui.toList()
    }

    fun toggleFavorite(pengajuan: PengajuanCuti) {
        val id = pengajuan.tanggalMulai + pengajuan.tanggalSelesai
        if (daftarFavorite.contains(id)) {
            daftarFavorite.remove(id)
        } else {
            daftarFavorite.add(id)
        }
        saveData()
    }

    fun isFavorite(pengajuan: PengajuanCuti): Boolean {
        return daftarFavorite.contains(pengajuan.tanggalMulai + pengajuan.tanggalSelesai)
    }
}

data class PengajuanCuti(
    val tanggalMulai: String,
    val tanggalSelesai: String,
    val jenisCuti: String
)