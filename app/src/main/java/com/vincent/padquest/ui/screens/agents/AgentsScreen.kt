package com.vincent.padquest.ui.screens.agents

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// Data class to represent an Agent
data class Agent(
    val id: Int,
    val name: String,
    val specialty: String,
    val phone: String,
    val email: String,
)

// Dummy data for the list of agents
val agents = listOf(
    Agent(
        id = 1,
        name = "Alex Johnson",
        specialty = "Residential",
        phone = "(555) 123-4567",
        email = "alex.j@example.com",
    ),
    Agent(
        id = 2,
        name = "Sarah Chen",
        specialty = "Commercial",
        phone = "(555) 987-6543",
        email = "sarah.c@example.com",
    ),
    Agent(
        id = 3,
        name = "Michael Lee",
        specialty = "Property Management",
        phone = "(555) 555-1234",
        email = "michael.l@example.com",
    ),
    Agent(
        id = 4,
        name = "Jessica Davis",
        specialty = "Rentals",
        phone = "(555) 222-3333",
        email = "jessica.d@example.com",
    ),
)

/**
 * A Composable function that represents the screen for viewing a list of agents.
 * It uses a Top App Bar and a scrollable list of Agent cards.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgentsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Our Agents") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Display each agent using the AgentCard composable
            items(agents) { agent ->
                AgentCard(agent = agent)
            }
        }
    }
}

/**
 * A Composable function that displays a single agent's details in a card format.
 *
 * @param agent The Agent data object to display.
 */
@Composable
fun AgentCard(agent: Agent) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color.Black, RoundedCornerShape(12.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Call the custom avatar composable
            AgentAvatar(agent.name, agent.id)

            Spacer(modifier = Modifier.width(16.dp))

            // Agent's name and specialty
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = agent.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = agent.specialty,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
            }

            // Contact icons for phone and email
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Call icon
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Call ${agent.name}",
                    modifier = Modifier
                        .size(40.dp)
                        .clickable {
                            Log.d("AgentsScreen", "Calling ${agent.name} at ${agent.phone}")
                        }
                        .padding(8.dp),
                    tint = Color.Black
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Email icon
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email ${agent.name}",
                    modifier = Modifier
                        .size(40.dp)
                        .clickable {
                            Log.d("AgentsScreen", "Emailing ${agent.name} at ${agent.email}")
                        }
                        .padding(8.dp),
                    tint = Color.Black
                )
            }
        }
    }
}

/**
 * A Composable function that generates a unique, pattern-based avatar for an agent.
 *
 * @param fullName The full name of the agent to get initials from.
 * @param agentId A unique ID to determine the background pattern.
 */
@Composable
fun AgentAvatar(fullName: String, agentId: Int) {
    // Determine the background pattern based on the agent's ID
    val backgroundBrush = when (agentId % 3) { // Use modulo to cycle through patterns
        0 -> Brush.horizontalGradient(listOf(Color.Black, Color.DarkGray))
        1 -> Brush.verticalGradient(listOf(Color.DarkGray, Color.Black))
        else -> Brush.sweepGradient(listOf(Color.Black, Color.DarkGray))
    }

    Box(
        modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(brush = backgroundBrush)
            .border(2.dp, Color.Black, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = getInitials(fullName),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * A helper function to generate initials from a full name.
 * For example, "Alex Johnson" will return "AJ".
 */
fun getInitials(fullName: String): String {
    val names = fullName.split(" ")
    return if (names.size >= 2) {
        "${names.first().first()}${names.last().first()}".uppercase()
    } else if (names.isNotEmpty()) {
        names.first().first().toString().uppercase()
    } else {
        ""
    }
}

/**
 * Preview function to see how the screen looks in the IDE.
 */
@Preview(showBackground = true)
@Composable
fun PreviewAgentsScreen() {
    Surface(color = Color.White) {
        AgentsScreen(navController = rememberNavController())
    }
}
