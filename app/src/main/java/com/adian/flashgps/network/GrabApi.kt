package com.adian.flashgps.network

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface GrabApi {
    @GET("api/passenger/v3/grabfood/content/restaurants")
    fun getRestaurants(
        @Query("latlng") latlng: String,
        @Header("x-location") xLocation: String,
        @Header("x-mts-ssid") xMtsSsid: String,
        @Header("user-agent") userAgent: String
    ): Call<GrabResponse>
}