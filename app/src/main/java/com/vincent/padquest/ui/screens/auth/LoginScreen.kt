package com.vincent.padquest.ui.screens.auth

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.vincent.padquest.ui.model.User
import com.vincent.padquest.ui.navigation.ROUT_ABOUT
import com.vincent.padquest.ui.navigation.ROUT_HOME
import com.vincent.padquest.ui.navigation.ROUT_LANDING
import com.vincent.padquest.ui.navigation.ROUT_REGISTER
import com.vincent.padquest.ui.viewmodel.AuthViewModel

// A custom black and white ColorScheme to match the minimalist style.
private val MonochromeColorScheme = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    secondary = Color.Black,
    onSecondary = Color.White,
    surface = Color.White,
    onSurface = Color.Black,
    background = Color.White,
    onBackground = Color.Black,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    navController: NavController,
    onLoginSuccess: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    // Observe login logic
    LaunchedEffect(authViewModel) {
        authViewModel.loggedInUser = { user: User?->
            if (user == null) {
                Toast.makeText(context, "Invalid Credentials", Toast.LENGTH_SHORT).show()
            } else {
                if (user.role == "Buyer") {
                    navController.navigate(ROUT_HOME)
                } else {
                    navController.navigate(ROUT_HOME)
                }
            }
        }
    }

    // Apply the custom monochrome theme
    MaterialTheme(
        colorScheme = MonochromeColorScheme
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // --- ADDED: Background shapes ---
            // A large, semi-transparent black circle in the top-left
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.TopStart)
                    .offset(x = (-80).dp, y = (-80).dp)
                    .background(Color.Black.copy(alpha = 0.05f), shape = RoundedCornerShape(100.dp))
            )

            // A medium, semi-transparent black rectangle in the bottom-right
            Box(
                modifier = Modifier
                    .size(150.dp, 100.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = 60.dp, y = 60.dp)
                    .background(Color.Black.copy(alpha = 0.05f))
            )

            // A small, rotated black square in the middle-left
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .align(Alignment.CenterStart)
                    .offset(x = (-30).dp)
                    .background(Color.Black.copy(alpha = 0.05f))
                    .clip(RoundedCornerShape(8.dp))
            )
            // --- END ADDED BACKGROUND SHAPES ---

            // The main content area is wrapped in a Box with a white background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 48.dp)
                    .align(Alignment.Center)
                    .background(MaterialTheme.colorScheme.surface) // Keeps the content background white
                    .padding(top = 80.dp, bottom = 80.dp) // Added padding to create a visual "card"
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Animated Welcome Text with a more elegant, handwritten font style
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn(animationSpec = tween(1000)),
                        exit = fadeOut(animationSpec = tween(1000))
                    ) {
                        Text(
                            text = "WELCOME",
                            fontSize = 40.sp,
                            fontFamily = FontFamily.Default, // Using Cursive to mimic a handwritten font
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    // A simple line separator for a minimalist touch
                    HorizontalDivider(
                        modifier = Modifier.width(100.dp),
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(48.dp)) // Increased spacing

                    // Email Input with a cleaner, borderless style
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("EMAIL", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)) },
                        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = "Email Icon", tint = MaterialTheme.colorScheme.onBackground) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onBackground,
                            focusedLabelColor = MaterialTheme.colorScheme.onBackground,
                            cursorColor = MaterialTheme.colorScheme.onBackground,
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Password Input - trailing icon has been removed
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("PASSWORD", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)) },
                        leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = "Password Icon", tint = MaterialTheme.colorScheme.onBackground) },
                        visualTransformation = PasswordVisualTransformation(), // Password is now always hidden
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = MaterialTheme.colorScheme.onBackground,
                            focusedLabelColor = MaterialTheme.colorScheme.onBackground,
                            cursorColor = MaterialTheme.colorScheme.onBackground,
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                        )
                    )

                    Spacer(modifier = Modifier.height(48.dp))

                    // Login Button with a simple black fill
                    Button(
                        onClick = {
                            if (email.isBlank() || password.isBlank()) {
                                Toast.makeText(context, "Please enter email and password", Toast.LENGTH_SHORT).show()
                            } else {
                                authViewModel.loginUser(email, password)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(0.dp) // Using a sharp, square shape
                    ) {
                        Text("LOG IN", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(36.dp))

                    // Register Navigation Text
                    TextButton(onClick = { navController.navigate(ROUT_REGISTER) }) {
                        Text(
                            "Don't have an account? REGISTER",
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                            fontWeight = FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}
