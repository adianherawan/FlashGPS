package com.adian.flashgps.ui

import android.os.Bundle
import android.preference.PreferenceManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.adian.flashgps.R
import com.adian.flashgps.network.GrabApi
import com.adian.flashgps.network.GrabResponse
import com.adian.flashgps.network.OutletAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class OutletActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Pastikan Anda sudah punya activity_outlet.xml (dibahas di langkah 3)
        setContentView(R.layout.activity_outlet)

        recyclerView = findViewById(R.id.rvOutlets)
        recyclerView.layoutManager = LinearLayoutManager(this)

        fetchRestaurants()
    }

    private fun fetchRestaurants() {
        // 1. Ambil token dari Settings (SharedPreferences)
        val prefs = getSharedPreferences("grab_prefs", android.content.Context.MODE_PRIVATE)
        val grabToken = prefs.getString("grab_token", "") ?: ""

        if (grabToken.isEmpty()) {
            Toast.makeText(this, "Token Grab belum diisi! Buka Settings dulu.", Toast.LENGTH_LONG).show()
            return
        }

        // Koordinat default (BSD/Tangerang). Anda bisa menggantinya dengan lokasi GPS asli nanti.
        val latlng = "-6.300753,106.641788"

        // 2. Setup Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://p.grabtaxi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(GrabApi::class.java)

        // 3. Tembak API
        val call = api.getRestaurants(
            latlng = latlng,
            xLocation = latlng,
            xMtsSsid = grabToken,
            userAgent = "okhttp/4.4.0"
        )

        call.enqueue(object : Callback<GrabResponse> {
            override fun onResponse(call: Call<GrabResponse>, response: Response<GrabResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val restaurants = response.body()!!.restaurants
                    if (!restaurants.isNullOrEmpty()) {
                        // Masukkan data ke RecyclerView
                        val adapter = OutletAdapter(restaurants)
                        recyclerView.adapter = adapter
                    } else {
                        Toast.makeText(this@OutletActivity, "Data resto kosong / Token Expired", Toast.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(this@OutletActivity, "Gagal mengambil data (Error: ${response.code()})", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<GrabResponse>, t: Throwable) {
                Toast.makeText(this@OutletActivity, "Error Jaringan: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }
}