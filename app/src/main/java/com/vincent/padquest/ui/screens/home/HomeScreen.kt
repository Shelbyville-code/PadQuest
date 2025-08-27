package com.vincent.padquest.ui.screens.home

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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vincent.padquest.R
import com.vincent.padquest.ui.navigation.ROUT_AIRBNB
import com.vincent.padquest.ui.navigation.ROUT_BUY
import com.vincent.padquest.ui.navigation.ROUT_HOME
import com.vincent.padquest.ui.navigation.ROUT_LEASE
import com.vincent.padquest.ui.navigation.ROUT_RENT
import com.vincent.padquest.ui.screens.details.DetailsScreen4
import com.vincent.padquest.ui.screens.details.DetailsScreen5
import com.vincent.padquest.ui.screens.listedhouses.ListedHousesScreen
import com.vincent.padquest.ui.screens.listings.ListingsScreen
import com.vincent.padquest.ui.screens.moving.MovingScreen
import com.vincent.padquest.ui.screens.airbnb.AirbnbScreen as AirbnbScreenListings


// Define the routes as constants for a clean and safe navigation
const val ROUTE_BUY = "buy"
const val ROUTE_RENT = "rent"
const val ROUTE_LEASE = "lease"
const val ROUTE_AIRBNB = "airbnb"
const val ROUTE_LIST_PROPERTY = "list_property"
const val ROUTE_LISTED_HOUSES = "listed_houses"
const val ROUTE_MOVING_SERVICES = "moving_services"
const val ROUTE_BOOKED_SERVICES = "booked_services"

// A data class to represent a single service card
data class Service(
    val id: Int,
    val imageUrl: Int, // Assumed R.drawable.service_image_name
    val title: String,
    val description: String,
    val route: String // Add the route to navigate to
)


// Main Composable for the Home Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    // Mock data for the services, now including a route for each card
    val serviceList = listOf(
        Service(
            1,
            R.drawable.house1,
            "Buy",
            "Explore properties for sale.",
            ROUTE_BUY
        ),
        Service(
            2,
            R.drawable.house2,
            "Rent",
            "Find a place to rent for your next home.",
            ROUTE_RENT
        ),
        Service(
            3,
            R.drawable.house3,
            "Lease",
            "Long-term rentals for business and personal use.",
            ROUTE_LEASE
        ),
        Service(
            4,
            R.drawable.house4,
            "Airbnb",
            "Discover short-term and vacation rentals.",
            ROUTE_AIRBNB
        ),
        Service(
            5,
            R.drawable.house5,
            "List a Property",
            "Advertise your property for sale or rent.",
            "listings_screen"
        ),
        Service(
            6,
            R.drawable.house6,
            "Moving Services",
            "Get help with your next move.",
            "moving_screen"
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
                                fontSize = 15.sp,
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

            items(serviceList) { service ->
                ServiceCard(
                    service = service,
                    onCardClick = { navController.navigate(service.route) }
                )
            }
        }
    }
}

// Reusable Composable for a single service card
@Composable
fun ServiceCard(service: Service, onCardClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable(onClick = onCardClick), // Make the card clickable
        elevation = CardDefaults.elevatedCardElevation(5.dp)
    ) {
        Column {
            // Service Image
            Image(
                painter = painterResource(id = service.imageUrl),
                contentDescription = "Image for ${service.title}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentScale = ContentScale.Crop
            )

            // Service Details
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = service.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = service.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuyScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Buy Properties") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black, titleContentColor = Color.White)) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("This is the Buy Screen", style = MaterialTheme.typography.headlineMedium)
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Rent Properties") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black, titleContentColor = Color.White)) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("This is the Rent Screen", style = MaterialTheme.typography.headlineMedium)
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaseScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Lease Properties") }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black, titleContentColor = Color.White)) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("This is the Lease Screen", style = MaterialTheme.typography.headlineMedium)
        }
    }
}


// The main composable that sets up the navigation graph
@Composable
fun HomeScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUT_HOME
    ) {
        composable(ROUT_HOME) {
            HomeScreen(navController = navController)
        }
        composable(ROUTE_BUY) {
            BuyScreen(navController = navController)
        }
        composable(ROUTE_RENT) {
            RentScreen(navController = navController)
        }
        composable(ROUTE_LEASE) {
            LeaseScreen(navController = navController)
        }
        // Link the Airbnb card to the functional Airbnb screen
        composable(ROUTE_AIRBNB) {
            AirbnbScreenListings(navController = navController)
        }
        // Add the Airbnb property details screen with a navigation argument
        composable(
            route = "airbnb_details/{airbnbPropertyId}",
            arguments = listOf(navArgument("airbnbPropertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val airbnbPropertyId = backStackEntry.arguments?.getInt("airbnbPropertyId") ?: 0
            DetailsScreen4(airbnbPropertyId = airbnbPropertyId, navController = navController)
        }
        // Link the "List a Property" card to the ListingsScreen
        composable("listings_screen") {
            ListingsScreen(navController = navController)
        }
        // Add the route for the screen that shows the listed houses
        composable("listed_houses_screen") {
            ListedHousesScreen(navController = navController)
        }
        // Add the route for the details screen for user-listed houses
        composable(
            route = "listing_details/{listingId}",
            arguments = listOf(navArgument("listingId") { type = NavType.StringType })
        ) { backStackEntry ->
            val listingId = backStackEntry.arguments?.getString("listingId") ?: ""
            DetailsScreen5(listingId = listingId, navController = navController)
        }
        // Link the "Moving Services" card to the functional Moving screen
        composable("moving_screen") {
            MovingScreen(navController = navController)
        }

    }
}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(navController = rememberNavController())
}
