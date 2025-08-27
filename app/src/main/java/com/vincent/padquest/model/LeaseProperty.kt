package com.vincent.padquest.model

data class LeaseProperty(
    val id: Int,
    val title: String,
    val description: String,
    val monthlyPayment: String,
    val location: String,
    val availableFrom: String,
    val leaseTerm: String,
    val imageUrls: List<Int>
)