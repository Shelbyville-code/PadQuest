package com.vincent.padquest.ui.screens.lease

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.vincent.padquest.R
import com.vincent.padquest.ui.navigation.ROUT_AIRBNB
import com.vincent.padquest.ui.navigation.ROUT_BUY
import com.vincent.padquest.ui.navigation.ROUT_HOME
import com.vincent.padquest.ui.navigation.ROUT_LEASE
import com.vincent.padquest.ui.navigation.ROUT_RENT


// Reusing the Property data class
data class Property(
    val id: Int,
    val imageUrl: Int, // Assumed R.drawable.property_image_name
    val title: String,
    val price: String,
    val location: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaseScreen(navController: NavController) {

    // Mock data for properties available for lease
    val leaseProperties = listOf(
        Property(
            1,
            R.drawable.house7, // Placeholder image
            "Modern Downtown Office Space",
            "Ksh.29489.05/month",
            "Westlands,Nairobi",
            "A spacious and modern office in the heart of the business district."
        ),
        Property(
            2,
            R.drawable.house8, // Placeholder image
            "Charming Retail Storefront",
            "Ksh.15165.80/month",
            "Upper Hill, Nairobi",
            "Perfectly situated for a new business, with high foot traffic."
        ),
        Property(
            3,
            R.drawable.house9, // Placeholder image
            "Industrial Warehouse",
            "Ksh.42127.21/month",
            "Nyali,Mombasa",
            "Large warehouse with loading bays and ample parking space."
        ),
        Property(
            4,
            R.drawable.house10, // Placeholder image
            "Co-working Space",
            "Ksh.4212.72/desk/month",
            "Milimani,Nakuru",
            "Flexible workspace with all amenities included."
        ),
        Property(
            5,
            R.drawable.house11, // Placeholder image
            "Executive Suites",
            "Ksh.37914.49/month",
            "Elgon View,Eldoret",
            "High-end suites ideal for corporate headquarters."
        )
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Enticing text before the cards
            item {
                Text(
                    text = "Welcome to PadQuest, your ultimate destination for all your real estate needs. Explore our services below to find your perfect home.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 8.dp)
                        .fillMaxWidth()
                )
            }


        }
    }
}

// Updated PropertyCard Composable to accept a NavController
@Composable
fun PropertyCard(property: Property, navController: NavController) {
    Card(
        onClick = {
            // The onClick now navigates to the DetailsScreen3
            navController.navigate("lease_details/${property.id}")
        },
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(5.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = property.imageUrl),
                contentDescription = "Image for ${property.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = property.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = property.location,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = property.price,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = { /* Handle favorite click */ }) {
                        Icon(
                            imageVector = Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = Color.Black
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LeaseScreenPreview() {
    LeaseScreen(navController = rememberNavController())
}