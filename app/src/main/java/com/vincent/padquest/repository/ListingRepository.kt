package com.vincent.padquest.repository

import com.vincent.padquest.db.ListingDao
import com.vincent.padquest.model.Listing
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Repository class that abstracts the data layer from the rest of the application.
 *
 * This class provides a clean API for the ViewModel or UI to interact with
 * the local database without knowing the low-level details of Room.
 *
 * @param listingDao The Data Access Object for the Listing entity, injected by Hilt.
 */
class ListingsRepository @Inject constructor(private val listingDao: ListingDao) {

    /**
     * Adds a new listing to the local Room database.
     * This is a suspend function because Room database operations are asynchronous.
     *
     * @param listing The new Listing object to be added.
     */
    suspend fun addListing(listing: Listing) {
        listingDao.addListing(listing)
    }

    /**
     * Gets a real-time stream of all listings from the database.
     * The returned Flow will automatically emit a new list whenever the data changes.
     *
     * @return A Flow that emits a list of all Listing objects.
     */
    fun getLiveListings(): Flow<List<Listing>> {
        return listingDao.getLiveListings()
    }

    /**
     * Deletes a specific listing from the local database.
     *
     * @param listing The Listing object to be deleted.
     */
    suspend fun deleteListing(listing: Listing) {
        listingDao.deleteListing(listing)
    }
}
