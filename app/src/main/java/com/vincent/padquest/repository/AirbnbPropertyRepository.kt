package com.vincent.padquest.repository

import com.vincent.padquest.R
import com.vincent.padquest.model.AirbnbProperty

object AirbnbPropertyRepository {
    private val airbnbProperties = listOf(
        AirbnbProperty(
            id = 1,
            title = "Cozy Loft with a View",
            description = "A charming loft with a panoramic view of the city. Perfect for a weekend getaway. Includes a small kitchen and a comfortable bed.",
            pricePerNight = "Ksh 8,500",
            location = "Kilimani, Nairobi",
            hostName = "John Doe",
            rating = 4.8,
            imageUrls = listOf(
                R.drawable.pad2,
                R.drawable.pad3,
                R.drawable.pad4
            )
        ),
        AirbnbProperty(
            id = 2,
            title = "Beachfront Villa with Pool",
            description = "Relax in style at this stunning beachfront villa. Features a private pool, direct beach access, and a dedicated chef available upon request.",
            pricePerNight = "Ksh 25,000",
            location = "Diani, Mombasa",
            hostName = "Jane Smith",
            rating = 5.0,
            imageUrls = listOf(
                R.drawable.pad5,
                R.drawable.pad6,
                R.drawable.pad7
            )
        ),
        AirbnbProperty(
            id = 3,
            title = "Rustic Cabin in the Forest",
            description = "Escape the city and reconnect with nature in this rustic cabin. The cabin is fully off-grid, offering a peaceful and unique experience.",
            pricePerNight = "Ksh 4,000",
            location = "Karura Forest, Nairobi",
            hostName = "Peter Jones",
            rating = 4.5,
            imageUrls = listOf(
                R.drawable.pad8,
                R.drawable.pad9,
                R.drawable.pad1
            )
        )
    )

    /**
     * Finds an Airbnb property by its ID.
     * @param id The ID of the property to find.
     * @return The [AirbnbProperty] if found, otherwise null.
     */
    fun getAirbnbPropertyById(id: Int): AirbnbProperty? {
        return airbnbProperties.find { it.id == id }
    }
}
