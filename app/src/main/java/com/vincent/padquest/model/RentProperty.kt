package com.vincent.padquest.model

data class RentProperty(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val location: String,
    val imageUrls: List<Int>
)