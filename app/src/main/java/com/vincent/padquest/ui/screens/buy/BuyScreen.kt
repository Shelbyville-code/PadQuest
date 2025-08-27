package com.vincent.padquest.ui.screens.buy

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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

// A data class to represent a single property
data class Property(
    val id: Int,
    val imageUrl: Int, // R.drawable.image_name
    val price: String,
    val title: String,
    val location: String,
    val description: String
)

// Main Composable for the Buy Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuyScreen(navController: NavController) {

    // Mock data for the properties
    val propertyList = listOf(
        Property(
            id = 1,
            imageUrl = R.drawable.house1,
            price = "Ksh 15,000,000",
            title = "Modern Family Home",
            location = "Westlands, Nairobi",
            description = "A beautiful and spacious home perfect for a family. Features 4 bedrooms, 3 baths, and a large backyard."
        ),
        Property(
            id = 2,
            imageUrl = R.drawable.house2,
            price = "Ksh 8,500,000",
            title = "City Apartment",
            location = "Kilimani, Nairobi",
            "A cozy 2-bedroom apartment with great city views. Close to all major amenities and public transport."
        ),
        Property(
            id = 3,
            imageUrl = R.drawable.house3,
            price = "Ksh 25,000,000",
            title = "Luxury Villa",
            location = "Karen, Nairobi",
            description = "An exclusive 5-bedroom villa with a private pool and manicured gardens. The epitome of luxury living."
        )
    )

    Scaffold(
        topBar = {
            // Reusing the TopAppBar from the HomeScreen for consistency
            TopAppBar(
                title = {
                    Text(
                        text = "Properties for Sale",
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
            items(propertyList) { property ->
                PropertyCard(property = property, navController = navController)
            }
        }
    }
}

@Composable
fun PropertyCard(property: Property, navController: NavController) {
    Card(
        onClick = {
            navController.navigate("detailsScreen/${property.id}")
        },
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        elevation = CardDefaults.elevatedCardElevation(5.dp)
    ) {
        Column {
            // Property Image
            Image(
                painter = painterResource(property.imageUrl),
                contentDescription = "Image of ${property.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )


            // Property Details
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = property.price,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = property.title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Text(
                        text = property.location,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                Text(
                    text = property.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BuyScreenPreview() {
    BuyScreen(navController = rememberNavController())
}
