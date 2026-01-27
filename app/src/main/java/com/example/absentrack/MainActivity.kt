package com.example.absentrack

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inisialisasi Repository agar data Favorite dimuat dari penyimpanan
        CutiRepository.init(this)
        
        setContentView(R.layout.activity_main)

        val usernameInput = findViewById<EditText>(R.id.username_input)
        val passwordInput = findViewById<EditText>(R.id.password_input)
        val loginButton = findViewById<Button>(R.id.login_button)

        loginButton.setOnClickListener {
            val username = usernameInput.text.toString()
            val password = passwordInput.text.toString()

            val request = LoginRequest(username, password)
            ApiClient.instance.login(request).enqueue(object : Callback<LoginResponse> {
                override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                    if (response.isSuccessful) {
                        // Server returned 2xx code
                        val loginResponse = response.body()
                        if (loginResponse != null && loginResponse.status == "success") {
                            val intent = Intent(this@MainActivity, DashboardActivity::class.java)
                            startActivity(intent)
                        } else {
                            // Server returned 2xx but logical error (e.g. wrong password)
                            val serverMessage = loginResponse?.message ?: "Respons tidak valid"
                            Toast.makeText(this@MainActivity, "Login Gagal: $serverMessage", Toast.LENGTH_LONG).show()
                            Log.d("MainActivity", "Login logic failed: $serverMessage")
                        }
                    } else {
                        // Server returned an error code (4xx or 5xx)
                        val errorBody = response.errorBody()?.string()
                        Log.e("MainActivity", "Login request failed with code ${response.code()}: $errorBody")
                        Toast.makeText(this@MainActivity, "Login Gagal: Terjadi error pada server (Kode: ${response.code()})", Toast.LENGTH_LONG).show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    // Network-level failure (e.g. no internet, DNS error)
                    Log.e("MainActivity", "Login network failure", t)
                    Toast.makeText(this@MainActivity, "Login Gagal: Tidak dapat terhubung ke server. Periksa koneksi internet Anda.", Toast.LENGTH_LONG).show()
                }
            })
        }
    }
}
