package com.vincent.padquest.repository

import com.vincent.padquest.R
import com.vincent.padquest.model.LeaseProperty

object LeasePropertyRepository {
    private val leaseProperties = listOf(
        LeaseProperty(
            id = 1,
            title = "Office Space in CBD",
            description = "A spacious, modern office space with flexible floor plans, high-speed internet, and shared meeting rooms. Ideal for startups and small businesses.",
            monthlyPayment = "Ksh 150,000",
            location = "CBD, Nairobi",
            availableFrom = "September 1, 2024",
            leaseTerm = "36 months",
            imageUrls = listOf(
                R.drawable.pad2,
                R.drawable.pad3,
                R.drawable.pad4
            )
        ),
        LeaseProperty(
            id = 2,
            title = "Warehouse for Lease",
            description = "A large, secure warehouse with easy access to major highways. Features include high ceilings, multiple loading docks, and ample parking space.",
            monthlyPayment = "Ksh 400,000",
            location = "Industrial Area, Nairobi",
            availableFrom = "October 15, 2024",
            leaseTerm = "60 months",
            imageUrls = listOf(
                R.drawable.pad5,
                R.drawable.pad6,
                R.drawable.pad7
            )
        ),
        LeaseProperty(
            id = 3,
            title = "Retail Space in a Mall",
            description = "A prime retail location in a high-traffic shopping mall. Perfect for a boutique or a new storefront. Includes a storefront and a back storage area.",
            monthlyPayment = "Ksh 250,000",
            location = "Yaya Centre, Nairobi",
            availableFrom = "December 1, 2024",
            leaseTerm = "24 months",
            imageUrls = listOf(
                R.drawable.pad8,
                R.drawable.pad9,
                R.drawable.pad1
            )
        )
    )

    /**
     * Finds a leased property by its ID.
     * @param id The ID of the property to find.
     * @return The [LeaseProperty] if found, otherwise null.
     */
    fun getLeasePropertyById(id: Int): LeaseProperty? {
        return leaseProperties.find { it.id == id }
    }
}
