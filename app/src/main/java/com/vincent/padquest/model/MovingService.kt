package com.vincent.padquest.model


import java.util.UUID

data class MovingService(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val price: String,
    val imageUrl: Int, // R.drawable.image_name
    val rating: Double
)