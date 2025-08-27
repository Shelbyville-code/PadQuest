package com.vincent.padquest.data

import androidx.databinding.adapters.Converters
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.vincent.padquest.ui.screens.listings.Listing

/**
 * The main database class for the application.
 * It provides access to the DAO and defines the database configuration.
 *
 * @param entities A list of all data entities (tables) in the database. In our case, just Listing.kt.
 * @param version The database version. This must be incremented whenever you change the schema.
 * @param exportSchema Setting this to false prevents Room from exporting the schema to a file.
 */
@Database(
    entities = [Listing::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ListingDatabase : RoomDatabase() {
    /**
     * Provides access to the Data Access Object (DAO) for the listings table.
     * Room will automatically generate the implementation for this abstract function.
     */
    abstract fun listingDao(): ListingDao
}
