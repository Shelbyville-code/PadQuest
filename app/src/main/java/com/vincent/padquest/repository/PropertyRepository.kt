package com.vincent.padquest.repository

import com.vincent.padquest.R
import com.vincent.padquest.model.Property

object PropertyRepository {

    private val propertyList = listOf(
        Property(
            id = 1,
            imageUrls = listOf(R.drawable.house_bedroom1, R.drawable.house_bedroom2, R.drawable.house_bedroom3, R.drawable.house_bedroom4), // Multiple images for house 1
            price = "Ksh 15,000,000",
            title = "Modern Family Home",
            location = "Westlands, Nairobi",
            description = "A beautiful and spacious home perfect for a family. Features 4 bedrooms, 3 baths, and a large backyard."
        ),
        Property(
            id = 2,
            imageUrls = listOf(R.drawable.house_bedroom5, R.drawable.house_bedroom6, R.drawable.house6), // Multiple images for house 2
            price = "Ksh 8,500,000",
            title = "City Apartment",
            location = "Kilimani, Nairobi",
            description = "A cozy 2-bedroom apartment with great city views. Close to all major amenities and public transport."
        ),
        Property(
            id = 3,
            imageUrls = listOf(R.drawable.house_bedroom7, R.drawable.house_bedroom8, R.drawable.house_bedroom9, R.drawable.house_bedroom10,R.drawable.house_bedroom11), // Multiple images for house 3
            price = "Ksh 25,000,000",
            title = "Luxury Villa",
            location = "Karen, Nairobi",
            description = "An exclusive 5-bedroom villa with a private pool and manicured gardens. The epitome of luxury living."
        )
    )

    fun getPropertyById(propertyId: Int): Property? {
        return propertyList.find { it.id == propertyId }
    }
}