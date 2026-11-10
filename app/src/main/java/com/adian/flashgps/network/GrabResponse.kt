package com.adian.flashgps.network

import com.google.gson.annotations.SerializedName

data class GrabResponse(
    @SerializedName("restaurants")
    val restaurants: List<Restaurant>?
) {
    data class Restaurant(
        @SerializedName("id")
        val id: String?,
        @SerializedName("address")
        val address: Address?,
        @SerializedName("latlng")
        val latlng: LatLng?,
        @SerializedName("restaurantData")
        val restaurantData: RestaurantData?,
        @SerializedName("distanceInKm")
        val distanceInKm: Double?
    )

    data class Address(
        @SerializedName("name")
        val name: String?,
        @SerializedName("combined_address")
        val combinedAddress: String?
    )

    data class LatLng(
        @SerializedName("latitude")
        val latitude: Double,
        @SerializedName("longitude")
        val longitude: Double
    )

    data class RestaurantData(
        @SerializedName("phone_number")
        val phoneNumber: String?,
        @SerializedName("service_hours")
        val serviceHours: ServiceHours?
    )

    data class ServiceHours(
        @SerializedName("displayedHours")
        val displayedHours: String?
    )
}
