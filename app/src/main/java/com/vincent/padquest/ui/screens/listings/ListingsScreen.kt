package com.vincent.padquest.ui.screens.listings

import android.app.Application
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.CardDefaults.elevatedCardElevation
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.*
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.room.*
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.vincent.padquest.ui.screens.listings.ListingsViewModel as ListingsViewModel

// --------------------------- ROOM DATABASE SETUP ---------------------------

// 1. Entity
@Entity(tableName = "listings")
data class ListingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val price: String,
    val location: String,
    val description: String,
    val imageUris: String // We'll store as comma-separated URIs
)

// 2. DAO
@Dao
interface ListingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertListing(listing: ListingEntity)

    @Query("SELECT * FROM listings ORDER BY id DESC")
    fun getAllListings(): LiveData<List<ListingEntity>>
}

// 3. Database
@Database(entities = [ListingEntity::class], version = 1)
abstract class ListingDatabase : RoomDatabase() {
    abstract fun listingDao(): ListingDao

    companion object {
        @Volatile
        private var INSTANCE: ListingDatabase? = null

        fun getDatabase(context: Application): ListingDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context,
                    ListingDatabase::class.java,
                    "listing_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

// --------------------------- VIEWMODEL ---------------------------

class ListingsViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = ListingDatabase.getDatabase(application).listingDao()
    val listings: LiveData<List<ListingEntity>> = dao.getAllListings()

    fun addListing(listing: ListingEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertListing(listing)
        }
    }
}

@Composable
fun rememberListingsViewModel(): ListingsViewModel {
    val context = LocalContext.current.applicationContext as Application
    val viewModelStoreOwner = LocalViewModelStoreOwner.current
        ?: throw IllegalStateException("No ViewModelStoreOwner was provided")
    return remember {
        ViewModelProvider(
            viewModelStoreOwner,
            ViewModelProvider.AndroidViewModelFactory.getInstance(context)
        ).get(ListingsViewModel::class.java)
    }
}


// --------------------------- UI ---------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingsScreen(navController: NavController) {
    val viewModel = rememberListingsViewModel()

    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    val selectedImageUris = remember { mutableStateListOf<Uri>() }

    val listings by viewModel.listings.observeAsState(emptyList())

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents(),
        onResult = { uris: List<Uri> -> selectedImageUris.addAll(uris) }
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "PadQuest - List a Property",
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Add new house details:", style = MaterialTheme.typography.headlineMedium)

                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Location") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth(), minLines = 3)

                Button(
                    onClick = { imagePickerLauncher.launch("image/*") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Photos")
                }

                if (selectedImageUris.isNotEmpty()) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(selectedImageUris) { uri ->
                            Card(shape = RoundedCornerShape(8.dp), elevation = elevatedCardElevation(2.dp)) {
                                Image(
                                    painter = rememberAsyncImagePainter(model = uri),
                                    contentDescription = null,
                                    modifier = Modifier.size(100.dp),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }

                Button(
                    onClick = {
                        if (title.isNotBlank() && price.isNotBlank() && location.isNotBlank() && description.isNotBlank()) {
                            val imageUrisString = selectedImageUris.joinToString(",") { it.toString() }
                            val newListing = ListingEntity(
                                title = title,
                                price = price,
                                location = location,
                                description = description,
                                imageUris = imageUrisString
                            )
                            viewModel.addListing(newListing)

                            title = ""
                            price = ""
                            location = ""
                            description = ""
                            selectedImageUris.clear()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                ) {
                    Text("Add Listing")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("Your Listings:", style = MaterialTheme.typography.headlineSmall)
            }

            items(listings) { listing ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    elevation = elevatedCardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(listing.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Price: ${listing.price}")
                        Text("Location: ${listing.location}")
                        Text(listing.description)
                        Spacer(modifier = Modifier.height(8.dp))

                        val imageList = listing.imageUris.split(",").filter { it.isNotBlank() }
                        if (imageList.isNotEmpty()) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(imageList) { uriString ->
                                    val uri = Uri.parse(uriString)
                                    Image(
                                        painter = rememberAsyncImagePainter(uri),
                                        contentDescription = null,
                                        modifier = Modifier.size(80.dp),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
@Preview(showBackground = true)
fun ListingsScreenPreview() {
    ListingsScreen(navController = rememberNavController())
}
