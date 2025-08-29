package com.vincent.padquest.ui.screens.lease

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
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

// -------------------- Data --------------------
data class Property(
    val id: Int,
    val imageUrl: Int,
    val title: String,
    val price: String,
    val location: String,
    val description: String
)

// -------------------- Lease Screen --------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaseScreen(navController: NavController) {

    val leaseProperties = listOf(
        Property(
            1,
            R.drawable.house7,
            "Modern Downtown Office Space",
            "Ksh.29,489.05/month",
            "Westlands, Nairobi",
            "A spacious and modern office in the heart of the business district."
        ),
        Property(
            2,
            R.drawable.house8,
            "Charming Retail Storefront",
            "Ksh.15,165.80/month",
            "Upper Hill, Nairobi",
            "Perfectly situated for a new business, with high foot traffic."
        ),
        Property(
            3,
            R.drawable.house9,
            "Industrial Warehouse",
            "Ksh.42,127.21/month",
            "Nyali, Mombasa",
            "Large warehouse with loading bays and ample parking space."
        ),
        Property(
            4,
            R.drawable.house10,
            "Co-working Space",
            "Ksh.4,212.72/desk/month",
            "Milimani, Nakuru",
            "Flexible workspace with all amenities included."
        ),
        Property(
            5,
            R.drawable.house11,
            "Executive Suites",
            "Ksh.37,914.49/month",
            "Elgon View, Eldoret",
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
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color.White,
                            modifier = Modifier.clickable {
                                navController.navigate("home") {
                                    popUpTo("home") { inclusive = true }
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
                                modifier = Modifier.clickable { navController.navigate("home") }
                            )
                            Text(
                                text = "Buy",
                                fontSize = 15.sp,
                                color = Color.White,
                                modifier = Modifier.clickable { navController.navigate("buy") }
                            )
                            Text(
                                text = "Rent",
                                fontSize = 15.sp,
                                color = Color.White,
                                modifier = Modifier.clickable { navController.navigate("rent") }
                            )
                            Text(
                                text = "Lease",
                                fontSize = 15.sp,
                                color = Color.White,
                                modifier = Modifier.clickable { navController.navigate("lease") }
                            )
                            Text(
                                text = "Airbnb",
                                fontSize = 15.sp,
                                color = Color.White,
                                modifier = Modifier.clickable { navController.navigate("airbnb") }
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
            // Intro text
            item {
                Text(
                    text = "Welcome to PadQuest, your ultimate destination for all your real estate needs. Explore our lease properties below.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(vertical = 16.dp)
                        .fillMaxWidth()
                )
            }

            // Lease property cards
            items(leaseProperties) { property ->
                PropertyCard(property = property, navController = navController)
            }
        }
    }
}

// -------------------- Property Card --------------------
@Composable
fun PropertyCard(property: Property, navController: NavController) {
    Card(
        onClick = {
            navController.navigate("leaseDetails/${property.id}")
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

            Column(modifier = Modifier.padding(16.dp)) {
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
                Text(
                    text = property.price,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LeaseScreenPreview() {
    LeaseScreen(navController = rememberNavController())
}
