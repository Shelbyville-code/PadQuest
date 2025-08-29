package com.vincent.padquest.ui.screens.payment

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.vincent.padquest.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(navController: NavController, propertyId: Int) {
    val paymentMethods = listOf(
        PaymentMethod("M-Pesa", R.drawable.mpesa_icon),
        PaymentMethod("Airtel Money", R.drawable.airtel_icon),
        PaymentMethod("Bank Transfer", R.drawable.bank_icon),
        PaymentMethod("Credit/Debit Card", R.drawable.card_icon)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payment", fontSize = 20.sp, color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Select a Payment Method : $propertyId",
                fontSize = 18.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Payment Options
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                paymentMethods.forEach { method ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clickable {
                                // Handle payment method click here
                                // For example, navigate to payment confirmation screen
                            },
                        colors = CardDefaults.cardColors(containerColor = Color.LightGray.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        ) {
                            Image(
                                painter = painterResource(id = method.iconRes),
                                contentDescription = method.name,
                                modifier = Modifier.size(32.dp),
                                contentScale = ContentScale.Fit
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(method.name, fontSize = 16.sp, color = Color.Black)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { /* Handle generic payment */ },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),

            ) {
                Text("Proceed to Pay", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}

data class PaymentMethod(
    val name: String,
    val iconRes: Int
)
