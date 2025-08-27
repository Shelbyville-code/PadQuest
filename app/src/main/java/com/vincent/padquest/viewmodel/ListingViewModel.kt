package com.vincent.padquest.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.vincent.padquest.model.Listing
import com.vincent.padquest.repository.ListingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the ListingsScreen.
 * It handles the logic for adding a new listing to the database.
 *
 * @param repository The ListingsRepository instance, injected by Hilt.
 */
@HiltViewModel
class ListingViewModel @Inject constructor(
    private val repository: ListingsRepository
) : ViewModel() {

    /**
     * Adds a new listing to the database and then navigates to the
     * ListedHousesScreen.
     *
     * This function uses viewModelScope to launch a coroutine on the main-safe
     * background thread, ensuring that the database operation does not block the UI.
     *
     * @param listing The Listing object to be added to the database.
     * @param navController The NavController to handle navigation after a successful operation.
     */
    fun addListing(listing: Listing, navController: NavController) {
        viewModelScope.launch {
            repository.addListing(listing)
            // After the listing is successfully added, navigate to the listed houses screen.
            navController.navigate("listed_houses_screen")
        }
    }
}
