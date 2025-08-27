package com.vincent.padquest.ui.screens.airbnb

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.vincent.padquest.R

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
fun AirbnbScreen(navController: NavController){
    // Mock data for Airbnb properties
    val airbnbProperties = listOf(
        Property(
            1,
            R.drawable.house12, // Placeholder image
            "Chic Apartment with City Views",
            "₦25,000/night",
            "Ikoyi, Nigeria",
            "A stylish, modern apartment with a stunning view of the Lagos skyline."
        ),
        Property(
            2,
            R.drawable.house13, // Placeholder image
            "Cozy Retreat in Nature",
            "₦15,000/night",
            "Obudu Cattle Ranch, Nigeria",
            "Escape the city in this serene and cozy cabin surrounded by lush greenery."
        ),
        Property(
            3,
            R.drawable.house14, // Placeholder image
            "Spacious Family Villa",
            "₦45,000/night",
            "Victoria Island, Nigeria",
            "A perfect villa for a family getaway, with a private pool and garden."
        ),
        Property(
            4,
            R.drawable.house15, // Placeholder image
            "Beachfront Bungalow",
            "₦30,000/night",
            "Lekki, Nigeria",
            "Wake up to the sound of waves in this beautiful beachfront property."
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Airbnb Listings",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(airbnbProperties) { property ->
                // Pass the navController to the PropertyCard
                PropertyCard(property = property, navController = navController)
            }
        }
    }
}

// Updated PropertyCard Composable to accept a NavController
@Composable
fun PropertyCard(property: Property, navController: NavController) {
    Card(
        onClick = {
            // The onClick now navigates to the DetailsScreen4
            navController.navigate("airbnb_details/${property.id}")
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
fun AirbnbScreenPreview(){
    AirbnbScreen(navController = rememberNavController())
}