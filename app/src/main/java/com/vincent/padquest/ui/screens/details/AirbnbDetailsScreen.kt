package com.vincent.padquest.ui.screens.details

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.vincent.padquest.R
import kotlinx.coroutines.delay

// AirbnbProperty data class
data class AirbnbProperty(
    val id: Int,
    val imageUrl: Int,
    val price: String,
    val title: String,
    val location: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun AirbnbDetailsScreen(navController: NavController, propertyId: Int) {

    // Mock property data
    val property = when (propertyId) {
        1 -> AirbnbProperty(
            1,
            R.drawable.house1,
            "Ksh 15,000 / night",
            "Cozy Studio Apartment",
            "Westlands, Nairobi",
            "A fully furnished studio apartment ideal for short stays. Includes Wi-Fi and kitchen."
        )
        2 -> AirbnbProperty(
            2,
            R.drawable.house2,
            "Ksh 25,000 / night",
            "Luxury Condo",
            "Kilimani, Nairobi",
            "Spacious condo with modern amenities, pool access, and city views."
        )
        else -> AirbnbProperty(
            3,
            R.drawable.house3,
            "Ksh 10,000 / night",
            "Comfortable Guesthouse",
            "South C, Nairobi",
            "A comfortable guesthouse for travelers, perfect for families or solo travelers."
        )
    }

    val houseParts = listOf(
        R.drawable.house_living_room2 to "Living Room",
        R.drawable.house_kitchen2 to "Kitchen",
        R.drawable.house_bedroom5 to "Master Bedroom",
        R.drawable.house_bedroom6 to " Bedroom 2",
        R.drawable.house_bedroom7 to " Bedroom 3",
        R.drawable.house_bedroom8 to " Bedroom 4",
    )

    var currentPage by remember { mutableStateOf(0) }
    val pageCount = houseParts.size

    LaunchedEffect(key1 = pageCount) {
        if (pageCount <= 1) return@LaunchedEffect
        while (true) {
            delay(3000L)
            currentPage = (currentPage + 1) % pageCount
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(property.title, fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box(modifier = Modifier.fillMaxWidth().height(250.dp)) {
                AnimatedContent(
                    targetState = currentPage,
                    transitionSpec = {
                        val direction = if (targetState > initialState) 1 else -1
                        (slideInHorizontally(
                            initialOffsetX = { fullWidth -> direction * fullWidth },
                            animationSpec = tween(300)
                        ) + fadeIn(animationSpec = tween(300)))
                            .togetherWith(
                                slideOutHorizontally(
                                    targetOffsetX = { fullWidth -> -direction * fullWidth },
                                    animationSpec = tween(300)
                                ) + fadeOut(animationSpec = tween(300))
                            )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(houseParts[page].first),
                            contentDescription = houseParts[page].second,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .background(Color.Black.copy(alpha = 0.6f))
                                .padding(8.dp)
                        ) {
                            Text(houseParts[page].second, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                for (i in 0 until pageCount) {
                    val isActive = i == currentPage
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 10.dp else 8.dp)
                            .clip(CircleShape)
                            .background(if (isActive) Color.Black else Color.LightGray)
                    )
                    if (i < pageCount - 1) Spacer(modifier = Modifier.width(6.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(property.price, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(property.title, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text("Location: ${property.location}", fontSize = 16.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                Text(property.description, fontSize = 16.sp, color = Color.DarkGray)

                Spacer(modifier = Modifier.height(24.dp))

                Text("Host Details", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.agent),
                        contentDescription = "Host Photo",
                        modifier = Modifier.size(60.dp).clip(CircleShape).background(Color.LightGray),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(start = 12.dp)) {
                        Text("Alice Wanjiku", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("Host", color = Color.Gray)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Button(
                        onClick = { navController.navigate("agentScreen/${property.id}") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = "Host", tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Contact Agent", color = Color.White)
                    }

                    Button(
                        onClick = { navController.navigate("booked_services_screen") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Icon(painter = painterResource(R.drawable.payment), contentDescription = "Payment", tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Book Now", color = Color.White)
                    }
                }
            }
        }
    }
}
