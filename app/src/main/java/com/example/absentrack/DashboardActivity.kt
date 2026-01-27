package com.example.absentrack

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.card.MaterialCardView
import com.google.android.material.materialswitch.MaterialSwitch

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Load Dark Mode Preferences
        val sharedPref = getSharedPreferences("settings", Context.MODE_PRIVATE)
        val isDarkMode = sharedPref.getBoolean("dark_mode", false)
        
        // Setup Dark Mode Switch
        val switchDarkMode = findViewById<MaterialSwitch>(R.id.switch_dark_mode)
        switchDarkMode.isChecked = isDarkMode

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            sharedPref.edit().putBoolean("dark_mode", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_presensi -> {
                    val intent = Intent(this, PresensiActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }

        val cardAjukanCuti = findViewById<MaterialCardView>(R.id.card_ajukan_cuti)
        cardAjukanCuti.setOnClickListener {
            val intent = Intent(this, AjukanCutiActivity::class.java)
            startActivity(intent)
        }

        val cardRekapKehadiran = findViewById<MaterialCardView>(R.id.card_rekap_kehadiran)
        cardRekapKehadiran.setOnClickListener {
            val intent = Intent(this, RekapKehadiranActivity::class.java)
            startActivity(intent)
        }

        val cardPersetujuanCuti = findViewById<MaterialCardView>(R.id.card_persetujuan_cuti)
        cardPersetujuanCuti.setOnClickListener {
            val intent = Intent(this, PersetujuanCutiActivity::class.java)
            startActivity(intent)
        }

        val cardPenyetujuanCutiAdmin = findViewById<MaterialCardView>(R.id.card_penyetujuan_cuti_admin)
        cardPenyetujuanCutiAdmin.setOnClickListener {
            showAdminLoginBottomSheet()
        }
    }

    private fun showAdminLoginBottomSheet() {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_admin_login, null)
        bottomSheetDialog.setContentView(view)

        val etUsername = view.findViewById<EditText>(R.id.et_admin_username)
        val etPassword = view.findViewById<EditText>(R.id.et_admin_password)
        val btnLogin = view.findViewById<Button>(R.id.btn_admin_login)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username == "admin" && password == "123") {
                bottomSheetDialog.dismiss()
                val intent = Intent(this, PenyetujuanCutiAdminActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Username atau Password salah", Toast.LENGTH_SHORT).show()
            }
        }

        bottomSheetDialog.show()
    }
}