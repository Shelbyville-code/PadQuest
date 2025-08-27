package com.vincent.padquest.ui.screens.details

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.clip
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
import com.vincent.padquest.repository.PropertyRepository
import com.vincent.padquest.ui.navigation.ROUT_AIRBNB
import com.vincent.padquest.ui.navigation.ROUT_BUY
import com.vincent.padquest.ui.navigation.ROUT_HOME
import com.vincent.padquest.ui.navigation.ROUT_LEASE
import com.vincent.padquest.ui.navigation.ROUT_RENT


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(propertyId: Int, navController: NavController) {

    val property = PropertyRepository.getPropertyById(propertyId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Property Details",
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
        if (property != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding) // Use the innerPadding to avoid content being hidden by the top bar
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // LazyRow to display images side-by-side
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(property.imageUrls) { imageUrlId ->
                        Card(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(16.dp)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                        ) {
                            Image(
                                painter = painterResource(imageUrlId),
                                contentDescription = "Image of the house",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = property.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = property.description,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        navController.popBackStack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Go Back")
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Property not found!")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview() {
    DetailsScreen(propertyId = 1, navController = rememberNavController())
}