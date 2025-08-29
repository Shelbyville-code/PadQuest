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
import com.vincent.padquest.ui.screens.agents.AgentScreen
import com.vincent.padquest.ui.screens.airbnb.AirbnbScreen
import com.vincent.padquest.ui.screens.auth.LoginScreen
import com.vincent.padquest.ui.screens.auth.RegisterScreen
import com.vincent.padquest.ui.screens.bookings2.BookedServicesScreen
import com.vincent.padquest.ui.screens.buy.BuyScreen
import com.vincent.padquest.ui.screens.details.AirbnbDetailsScreen
import com.vincent.padquest.ui.screens.details.DetailsScreen
import com.vincent.padquest.ui.screens.details.LeaseDetailsScreen
import com.vincent.padquest.ui.screens.details.RentDetailsScreen
import com.vincent.padquest.ui.screens.home.HomeScreen
import com.vincent.padquest.ui.screens.landing.LandingScreen
import com.vincent.padquest.ui.screens.lease.LeaseScreen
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

        composable(ROUT_LANDING) {
            LandingScreen(navController)
        }
        composable("listings_screen") {
            ListingsScreen(navController = navController)
        }
        composable("moving_screen") {
            MovingScreen(navController = navController)
        }
        composable("booked_services_screen") {
            BookedServicesScreen(navController = navController)
        }
        composable("detailsScreen/{propertyId}") { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId")?.toInt() ?: 0
            DetailsScreen(navController, propertyId)
        }
        composable("agentScreen/{propertyId}") { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId")?.toInt() ?: 0
            AgentScreen(navController, propertyId)
        }
        composable("paymentScreen/{propertyId}") { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId")?.toInt() ?: 0
            PaymentScreen(navController, propertyId)
        }
        composable("rentDetails/{propertyId}") { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId")?.toInt() ?: 0
            RentDetailsScreen(navController, propertyId)
        }
        composable(
            route = "leaseDetails/{propertyId}",
            arguments = listOf(navArgument("propertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getInt("propertyId") ?: 0
            LeaseDetailsScreen(navController = navController, propertyId = propertyId)
        }
        composable(
            route = "airbnbDetails/{propertyId}",
            arguments = listOf(navArgument("propertyId") { type = NavType.IntType })
        ) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getInt("propertyId") ?: 0
            AirbnbDetailsScreen(navController, propertyId)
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