package com.vincent.padquest.data


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vincent.padquest.ui.screens.listings.Listing
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for the Listing entity.
 * It provides methods to insert, delete, and query listings from the database.
 * This single DAO handles all data operations for the ListingsScreen, ListedHousesScreen,
 * and all other listing-related views (Buy, Rent, Lease, Airbnb).
 */
@Dao
interface ListingDao {

    /**
     * Inserts a new listing into the database.
     * If the listing already exists, it will be replaced.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addListing(listing: Listing)

    /**
     * Gets a real-time stream of all listings from the database.
     * The listings are ordered by their primary key in descending order,
     * so the newest listings appear first.
     * @return A Flow of a list of Listing objects.
     */
    @Query("SELECT * FROM listings_table ORDER BY id DESC")
    fun getLiveListings(): Flow<List<Listing>>

    /**
     * Deletes a specific listing from the database.
     */
    @Delete
    suspend fun deleteListing(listing: Listing)
}
