package com.vincent.padquest.ui.screens.bookings2

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.room.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// --------------------- ROOM DATABASE ---------------------

@Entity(tableName = "booked_airbnb")
data class BookedAirbnb(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val propertyId: Int,
    val title: String,
    val location: String,
    val price: String,
    val bookingDate: String
)

@Dao
interface AirbnbDao {
    @Insert
    suspend fun insertBooking(booking: BookedAirbnb)

    @Query("SELECT * FROM booked_airbnb ORDER BY id DESC")
    suspend fun getAllBookings(): List<BookedAirbnb>
}

@Database(entities = [BookedAirbnb::class], version = 1)
abstract class AirbnbDatabase : RoomDatabase() {
    abstract fun airbnbDao(): AirbnbDao

    companion object {
        @Volatile
        private var INSTANCE: AirbnbDatabase? = null

        fun getDatabase(context: Context): AirbnbDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AirbnbDatabase::class.java,
                    "airbnb_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

// --------------------- BOOKED SERVICES SCREEN ---------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookedServicesScreen(navController: NavController) {
    val context = LocalContext.current
    val dao = AirbnbDatabase.getDatabase(context).airbnbDao()
    var bookings by remember { mutableStateOf(listOf<BookedAirbnb>()) }
    val scope = rememberCoroutineScope()

    // Load bookings from Room
    LaunchedEffect(Unit) {
        scope.launch(Dispatchers.IO) {
            bookings = dao.getAllBookings()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Booked Airbnb",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        }
    ) { innerPadding ->
        if (bookings.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("No booked services yet.", fontSize = 16.sp, color = Color.Gray)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(bookings) { booking ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.elevatedCardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(booking.title, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(booking.location, color = Color.Gray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Price: ${booking.price}", fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Booked on: ${booking.bookingDate}", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookedServicesScreenPreview() {
    // Preview with dummy NavController
    BookedServicesScreen(navController = androidx.navigation.compose.rememberNavController())
}
