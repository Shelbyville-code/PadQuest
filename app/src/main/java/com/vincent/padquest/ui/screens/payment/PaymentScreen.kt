package com.vincent.padquest.ui.screens.payment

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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vincent.padquest.R

// Define the routes as constants for a clean and safe navigation
const val ROUTE_RENT = "rent"
const val ROUTE_PROPERTY_DETAIL = "property_detail"
const val ROUTE_PAYMENT = "payment"

// Reusing the same Property data class
data class Property(
    val id: Int,
    val imageUrl: Int, // R.drawable.image_name
    val price: String,
    val title: String,
    val location: String,
    val description: String
)

// Main Composable for the Rent Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentScreen(navController: NavController) {

    // Mock data for the rental properties
    val rentalPropertyList = listOf(
        Property(
            1,
            R.drawable.house3,
            "Ksh 50,000/month",
            "Modern Apartment with Balcony",
            "Westlands, Nairobi",
            "A beautifully designed 2-bedroom apartment with a spacious balcony and modern amenities."
        ),
        Property(
            2,
            R.drawable.house4,
            "Ksh 120,000/month",
            "Spacious Family Townhouse",
            "Kilimani, Nairobi",
            "A large 4-bedroom townhouse with a private garden, perfect for a growing family."
        ),
        Property(
            3,
            R.drawable.house1,
            "Ksh 35,000/month",
            "Cozy Studio Flat",
            "South C, Nairobi",
            "An affordable and cozy studio flat, ideal for students or young professionals."
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Properties for Rent",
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
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(rentalPropertyList) { property ->
                    PropertyCard(
                        property = property,
                        onCardClick = {
                            navController.navigate("$ROUTE_PROPERTY_DETAIL/${property.id}")
                        }
                    )
                }
            }
            // Button to navigate to the payment screen
            Button(
                onClick = { navController.navigate(ROUTE_PAYMENT) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text(text = "Book Your Property Now", color = Color.White)
            }
        }
    }
}

// Reusable Composable for a single property card
@Composable
fun PropertyCard(property: Property, onCardClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable(onClick = onCardClick),
        elevation = CardDefaults.elevatedCardElevation(5.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = property.imageUrl),
                contentDescription = "Image of ${property.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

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

// ==============================================================================
// Updated Composable for the Payment Screen with Kenyan methods
// ==============================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Payment Method",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Choose your payment method",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // M-Pesa Payment Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                elevation = CardDefaults.elevatedCardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.payment), // Assumes mpesa_logo.png is available
                            contentDescription = "M-Pesa Logo",
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.size(16.dp))
                        Text(
                            text = "M-Pesa",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Follow these steps to pay via M-Pesa:\n" +
                                "1. Go to your M-Pesa menu.\n" +
                                "2. Select 'Lipa na M-Pesa'.\n" +
                                "3. Choose 'Pay Bill' or 'Buy Goods and Services'.\n" +
                                "4. Enter Business Number: 123456\n" +
                                "5. Enter Account Number: YourPhone\n" +
                                "6. Enter the amount: Ksh 50,000\n" +
                                "7. Enter your PIN to complete the transaction.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Card Payment Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                elevation = CardDefaults.elevatedCardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Placeholder for a card icon
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack, // Replace with a more suitable icon later
                            contentDescription = "Card Icon",
                            modifier = Modifier.size(40.dp),
                            tint = Color.Black
                        )
                        Spacer(modifier = Modifier.size(16.dp))
                        Text(
                            text = "Card Payment",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Pay securely with your Visa or Mastercard.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { /* TODO: Implement card payment logic */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "Pay with Card", color = Color.White)
                    }
                }
            }
        }
    }
}

// Composable for the Property Detail Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyDetailScreen(navController: NavController, propertyId: Int) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Property Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("This is the detail screen for Property ID: $propertyId", style = MaterialTheme.typography.headlineMedium)
        }
    }
}

// The main composable that sets up the navigation graph
@Composable
fun MainApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_RENT
    ) {
        composable(ROUTE_RENT) {
            RentScreen(navController = navController)
        }
        composable(
            route = "$ROUTE_PROPERTY_DETAIL/{propertyId}",
            arguments = listOf(navArgument("propertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getInt("propertyId") ?: 0
            PropertyDetailScreen(navController = navController, propertyId = propertyId)
        }
        composable(ROUTE_PAYMENT) {
            PaymentScreen(navController = navController)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AppPreview() {
    MainApp()
}
