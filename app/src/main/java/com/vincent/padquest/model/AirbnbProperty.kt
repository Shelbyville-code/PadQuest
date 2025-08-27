package com.vincent.padquest.model

data class AirbnbProperty(
    val id: Int,
    val title: String,
    val description: String,
    val pricePerNight: String,
    val location: String,
    val hostName: String,
    val rating: Double,
    val imageUrls: List<Int>
)