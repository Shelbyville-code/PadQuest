package com.vincent.padquest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vincent.padquest.ui.data.UserDatabase
import com.vincent.padquest.ui.repository.UserRepository
import com.vincent.padquest.ui.screens.about.AboutScreen
import com.vincent.padquest.ui.screens.agents.AgentsScreen
import com.vincent.padquest.ui.screens.airbnb.AirbnbScreen
import com.vincent.padquest.ui.screens.auth.LoginScreen
import com.vincent.padquest.ui.screens.auth.RegisterScreen
import com.vincent.padquest.ui.screens.bookings2.BookedServicesScreen
import com.vincent.padquest.ui.screens.buy.BuyScreen
import com.vincent.padquest.ui.screens.details.DetailsScreen
import com.vincent.padquest.ui.screens.details.DetailsScreen2
import com.vincent.padquest.ui.screens.details.DetailsScreen3
import com.vincent.padquest.ui.screens.details.DetailsScreen4
import com.vincent.padquest.ui.screens.details.DetailsScreen5
import com.vincent.padquest.ui.screens.home.HomeScreen
import com.vincent.padquest.ui.screens.landing.LandingScreen
import com.vincent.padquest.ui.screens.lease.LeaseScreen
import com.vincent.padquest.ui.screens.listedhouses.ListedHousesScreen
import com.vincent.padquest.ui.screens.listings.ListingsScreen
import com.vincent.padquest.ui.screens.moving.MovingScreen
import com.vincent.padquest.ui.screens.payment.PaymentScreen
import com.vincent.padquest.ui.screens.rent.RentScreen
import com.vincent.padquest.ui.screens.splash.SplashScreen
import com.vincent.padquest.ui.viewmodel.AuthViewModel


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH,
) {
    val context = LocalContext.current



    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_HOME) {
            HomeScreen(navController)
        }
        composable(ROUT_ABOUT) {
            AboutScreen(navController)
        }
        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUT_BUY) {
            BuyScreen(navController)
        }
        composable(ROUT_RENT) {
            RentScreen(navController)
        }
        composable(ROUT_LEASE) {
            LeaseScreen(navController)
        }
        composable(ROUT_AIRBNB) {
            AirbnbScreen(navController)
        }
        composable(ROUT_AGENTS) {
            AgentsScreen(navController)
        }
        composable(ROUT_PAYMENT) {
            PaymentScreen(navController)
        }
        composable(ROUT_LANDING) {
            LandingScreen(navController)
        }
        composable(
            route = "detailsScreen/{propertyId}",
            arguments = listOf(navArgument("propertyId") { type = androidx.navigation.NavType.IntType })
        ) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getInt("propertyId") ?: -1
            DetailsScreen(propertyId = propertyId, navController = navController)
        }
        composable(
            route = "rent_details/{rentPropertyId}",
            arguments = listOf(navArgument("rentPropertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val rentPropertyId = backStackEntry.arguments?.getInt("rentPropertyId") ?: 0
            DetailsScreen2(rentPropertyId = rentPropertyId, navController = navController)
        }
        composable(
            route = "lease_details/{leasePropertyId}",
            arguments = listOf(navArgument("leasePropertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val leasePropertyId = backStackEntry.arguments?.getInt("leasePropertyId") ?: 0
            DetailsScreen3(leasePropertyId = leasePropertyId, navController = navController)
        }
        composable(
            route = "airbnb_details/{airbnbPropertyId}",
            arguments = listOf(navArgument("airbnbPropertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val airbnbPropertyId = backStackEntry.arguments?.getInt("airbnbPropertyId") ?: 0
            DetailsScreen4(airbnbPropertyId = airbnbPropertyId, navController = navController)
        }
        composable("listed_houses_screen") {
            ListedHousesScreen(navController = navController)
        }
        composable("listings_screen") {
            ListingsScreen(navController = navController)
        }
        composable(
            route = "listing_details/{listingId}",
            arguments = listOf(navArgument("listingId") { type = NavType.StringType })
        ) { backStackEntry ->
            val listingId = backStackEntry.arguments?.getString("listingId") ?: ""
            DetailsScreen5(listingId = listingId, navController = navController)
        }
        composable("moving_screen") {
            MovingScreen(navController = navController)
        }
        composable("booked_services_screen") {
            BookedServicesScreen(navController = navController)
        }















        //AUTHENTICATION

        // Initialize Room Database and Repository for Authentication
        val appDatabase = UserDatabase.getDatabase(context)
        val authRepository = UserRepository(appDatabase.userDao())
        val authViewModel: AuthViewModel = AuthViewModel(authRepository)
        composable(ROUT_REGISTER) {
            RegisterScreen(authViewModel, navController) {
                navController.navigate(ROUT_LOGIN) {
                    popUpTo(ROUT_REGISTER) { inclusive = true }
                }
            }
        }



        composable(ROUT_LOGIN) {
            LoginScreen(authViewModel, navController) {
                navController.navigate(ROUT_HOME) {
                    popUpTo(ROUT_LOGIN) { inclusive = true }
                }
            }
        }

        //END OF AUTHENTICATION

    }




}