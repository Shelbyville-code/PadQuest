package com.vincent.padquest.ui.screens.listings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.vincent.padquest.ui.navigation.ROUT_AIRBNB
import com.vincent.padquest.ui.navigation.ROUT_BUY
import com.vincent.padquest.ui.navigation.ROUT_HOME
import com.vincent.padquest.ui.navigation.ROUT_LEASE
import com.vincent.padquest.ui.navigation.ROUT_RENT

// NOTE: I've updated the `Listing` data class to handle a list of image URIs.
// This is necessary to support multiple images picked from the user's device.
data class Listing(
    val imageUrls: List<Uri>,
    val title: String,
    val price: String,
    val location: String,
    val description: String
)

// A simple, in-memory repository to hold our listings.
object ListingRepository {
    private val listings = mutableStateListOf<Listing>()
    fun getListings() = listings
    fun addListing(listing: Listing) {
        listings.add(listing)
    }
}

/**
 * A composable screen to allow users to add new house listings.
 * This screen acts as the "uploader" for the ListedHousesScreen.
 *
 * @param navController The navigation controller to handle screen transitions.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingsScreen(navController: NavController) {
    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    // State to hold the selected image URIs
    val selectedImageUris = remember { mutableStateListOf<Uri>() }

    // Use rememberLauncherForActivityResult to launch the image picker
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents(),
        onResult = { uris: List<Uri> ->
            // The result is a list of Uris. Add them to our state.
            selectedImageUris.addAll(uris)
        }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "PadQuest",
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color.White,
                            modifier = Modifier.clickable {
                                navController.navigate(ROUT_HOME) {
                                    popUpTo(ROUT_HOME) { inclusive = true }
                                }
                            }
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Home",
                                fontSize = 15.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.clickable { navController.navigate(ROUT_HOME) }
                            )
                            Text(
                                text = "Buy",
                                fontSize = 15.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.clickable { navController.navigate(ROUT_BUY) }
                            )
                            Text(
                                text = "Rent",
                                fontSize = 15.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.clickable { navController.navigate(ROUT_RENT) }
                            )
                            Text(
                                text = "Lease",
                                fontSize = 15.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.clickable { navController.navigate(ROUT_LEASE) }
                            )
                            Text(
                                text = "Airbnb",
                                fontSize = 15.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.clickable { navController.navigate(ROUT_AIRBNB) }
                            )
                            Text(
                                text = "List a Property",
                                fontSize = 15.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.clickable { navController.navigate("listings_screen") }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Add new house details:", style = MaterialTheme.typography.headlineMedium)

            // Input fields for listing details
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Location") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Section for adding and displaying multiple images
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = {
                        // Launch the image picker when the button is clicked.
                        // The "image/*" MIME type specifies that we want to select an image.
                        imagePickerLauncher.launch("image/*")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Photos")
                }
                Spacer(modifier = Modifier.height(8.dp))
                // Display selected images in a horizontal row
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(selectedImageUris) { uri ->
                        Card(
                            shape = RoundedCornerShape(8.dp),
                            elevation = CardDefaults.elevatedCardElevation(2.dp)
                        ) {
                            // Coil is a recommended library for loading images from URIs.
                            // You would need to add this dependency to your build.gradle file.
                            androidx.compose.foundation.Image(
                                painter = rememberAsyncImagePainter(model = uri),
                                contentDescription = null,
                                modifier = Modifier.size(100.dp),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    // Create a new Listing object with the selected images
                    val newListing = Listing(
                        imageUrls = selectedImageUris, // Use the list of selected images
                        title = title,
                        price = price,
                        location = location,
                        description = description
                    )
                    // Add the new listing to the repository
                    ListingRepository.addListing(newListing)
                    // Clear the fields and selected images for the next entry
                    title = ""
                    price = ""
                    location = ""
                    description = ""
                    selectedImageUris.clear()

                    // Navigate to the listed houses screen
                    navController.navigate("listed_houses_screen")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Listing")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListingsScreenPreview() {
    ListingsScreen(navController = rememberNavController())
}
