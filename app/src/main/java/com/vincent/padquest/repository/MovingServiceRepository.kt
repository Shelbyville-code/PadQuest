package com.vincent.padquest.repository

import androidx.compose.runtime.mutableStateListOf
import com.vincent.padquest.R
import com.vincent.padquest.model.MovingService

object MovingServiceRepository {
    // A list of available services
    private val availableServices = listOf(
        MovingService(
            name = "Swift Movers",
            description = "Fast, reliable, and professional moving services for homes and offices.",
            price = "Ksh 5,000",
            imageUrl = R.drawable.moving1,
            rating = 4.8
        ),
        MovingService(
            name = "PadQuest Logistics",
            description = "Seamless moving experience. We handle everything from packing to unpacking.",
            price = "Ksh 8,000",
            imageUrl = R.drawable.moving2,
            rating = 5.0
        ),
        MovingService(
            name = "City Transit Movers",
            description = "Affordable and efficient moving within city limits. Perfect for small apartments.",
            price = "Ksh 3,500",
            imageUrl = R.drawable.moving3,
            rating = 4.5
        ),
        MovingService(
            name = "Heavy Duty Transport",
            description = "Specialized in moving heavy and bulky items with care and expertise.",
            price = "Ksh 12,000",
            imageUrl = R.drawable.moving4,
            rating = 4.9
        )
    )

    // A mutable list to hold the services that have been "booked".
    // Using mutableStateListOf ensures UI updates automatically.
    private val _bookedServices = mutableStateListOf<MovingService>()

    /**
     * Retrieves all available services.
     * @return A list of all available [MovingService] objects.
     */
    fun getAvailableServices(): List<MovingService> {
        return availableServices
    }

    /**
     * Retrieves all booked services.
     * @return A list of all booked [MovingService] objects.
     */
    fun getBookedServices(): List<MovingService> {
        return _bookedServices
    }

    /**
     * Finds a moving service by its unique ID.
     * @param id The ID of the service to find.
     * @return The [MovingService] if found, otherwise null.
     */
    fun getServiceById(id: String): MovingService? {
        return availableServices.find { it.id == id }
    }

    /**
     * Adds a service to the list of booked services.
     * @param service The [MovingService] to book.
     */
    fun bookService(service: MovingService) {
        _bookedServices.add(service)
    }
}
