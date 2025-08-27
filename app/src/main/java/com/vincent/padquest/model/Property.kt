package com.vincent.padquest.model

data class Property(
    val id: Int,
    val imageUrls: List<Int>, // Change this to a list of integers
    val price: String,
    val title: String,
    val location: String,
    val description: String
)