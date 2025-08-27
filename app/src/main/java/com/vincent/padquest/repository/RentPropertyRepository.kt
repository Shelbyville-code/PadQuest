package com.vincent.padquest.repository

import com.vincent.padquest.R
import com.vincent.padquest.model.RentProperty

object RentPropertyRepository {
    private val rentProperties = listOf(
        RentProperty(
            id = 1,
            title = "Modern Studio Apartment",
            description = "A spacious, modern studio apartment perfect for a single professional or a student. Features include a full kitchen, in-unit laundry, and access to a gym and rooftop deck.",
            price = "Ksh 50,000 / month",
            location = "Westlands, Nairobi",
            imageUrls = listOf(
                R.drawable.pad2,
                R.drawable.pad3,
                R.drawable.pad4
            )
        ),
        RentProperty(
            id = 2,
            title = "Family Home with a Garden",
            description = "This charming three-bedroom family home comes with a large private garden, perfect for kids and pets. Located in a quiet, serene neighborhood.",
            price = "Ksh 120,000 / month",
            location = "Lavington, Nairobi",
            imageUrls = listOf(
                R.drawable.pad5,
                R.drawable.pad6,
                R.drawable.pad7
            )
        ),
        RentProperty(
            id = 3,
            title = "Luxe Penthouse with City Views",
            description = "Experience luxury living in this stunning penthouse with panoramic city views. The unit features floor-to-ceiling windows, two balconies, and smart home technology.",
            price = "Ksh 350,000 / month",
            location = "Kilimani, Nairobi",
            imageUrls = listOf(
                R.drawable.pad8,
                R.drawable.pad9,
                R.drawable.pad1
            )
        )
    )

    /**
     * Finds a rental property by its ID.
     * @param id The ID of the property to find.
     * @return The [RentProperty] if found, otherwise null.
     */
    fun getRentPropertyById(id: Int): RentProperty? {
        return rentProperties.find { it.id == id }
    }
}
