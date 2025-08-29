
package com.vincent.padquest.ui.screens.moving

import android.app.Application
import android.content.Context
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.*
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import androidx.navigation.NavController

// -------------------- Room: Entity / DAO / Database --------------------

@Entity(tableName = "moving_services")
data class MovingServiceEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val serviceName: String,
    val price: String,
    val location: String,
    val description: String
)

@Dao
interface MovingServiceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(service: MovingServiceEntity)

    @Query("SELECT * FROM moving_services ORDER BY id DESC")
    fun getAll(): Flow<List<MovingServiceEntity>>
}

@Database(entities = [MovingServiceEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun movingServiceDao(): MovingServiceDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val inst = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "moving_services_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = inst
                inst
            }
        }
    }
}

// -------------------- ViewModel --------------------

class MovingServicesViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).movingServiceDao()
    val services: LiveData<List<MovingServiceEntity>> = dao.getAll().asLiveData()

    fun addService(serviceName: String, price: String, location: String, description: String) {
        viewModelScope.launch {
            val service = MovingServiceEntity(
                serviceName = serviceName,
                price = price,
                location = location,
                description = description
            )
            dao.insert(service)
        }
    }
}

// -------------------- UI: Moving Services screens via AnimatedContent --------------------

@Composable
fun MovingScreen(navController: NavController) {
    val application = LocalContext.current.applicationContext as Application

    val viewModel: MovingServicesViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(application)
    )

    var page by remember { mutableStateOf(0) }
    val scope = rememberCoroutineScope()

    Surface(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = page,
            transitionSpec = {
                val direction = if (targetState > initialState) 1 else -1
                (slideInHorizontally(
                    initialOffsetX = { fullWidth -> direction * fullWidth },
                    animationSpec = tween(durationMillis = 300)
                ) + fadeIn(animationSpec = tween(300)))
                    .togetherWith(
                        slideOutHorizontally(
                            targetOffsetX = { fullWidth -> -direction * fullWidth },
                            animationSpec = tween(durationMillis = 300)
                        ) + fadeOut(animationSpec = tween(300))
                    )
            }
        ) { current ->
            when (current) {
                0 -> FormPage(
                    onNext = { page = 1 },
                    onSaveAndShow = {
                        viewModel.addService(
                            it.title,
                            it.price,
                            it.location,
                            it.description
                        )
                        page = 1
                    }
                )
                1 -> ListPage(
                    viewModel = viewModel,
                    onBack = { page = 0 },
                    onNext = { page = 2 }
                )
                2 -> SuccessPage(onBackToForm = { page = 0 })
            }
        }
    }
}

// -------------------- Helper Data --------------------
data class FormData(val title: String, val price: String, val location: String, val description: String)

// -------------------- Form Page --------------------
@Composable
fun FormPage(onNext: () -> Unit, onSaveAndShow: (FormData) -> Unit) {
    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Add Moving Service", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Service Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price (Ksh)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Location") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    if (title.isNotBlank() && price.isNotBlank() && location.isNotBlank() && description.isNotBlank()) {
                        onSaveAndShow(FormData(title.trim(), price.trim(), location.trim(), description.trim()))
                        title = ""
                        price = ""
                        location = ""
                        description = ""
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
            ) {
                Text("Save & View")
            }

            Button(
                onClick = { onNext() },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
            ) {
                Text("View Saved")
            }
        }
    }
}

// -------------------- List Page --------------------
@Composable
fun ListPage(viewModel: MovingServicesViewModel, onBack: () -> Unit, onNext: () -> Unit) {
    val services by viewModel.services.observeAsState(emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
            ) { Text("Back") }
            Text("Saved Moving Services", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onNext,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
            ) { Text("Next") }
        }

        Spacer(Modifier.height(12.dp))

        if (services.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No saved services yet.")
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxSize()) {
                items(services) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(item.serviceName, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text("Price: ${item.price}", style = MaterialTheme.typography.bodyMedium)
                            Text("Location: ${item.location}", style = MaterialTheme.typography.bodyMedium)
                            Spacer(Modifier.height(6.dp))
                            Text(item.description, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}

// -------------------- Success Page --------------------
@Composable
fun SuccessPage(onBackToForm: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("✅ Saved successfully!", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onBackToForm,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
        ) {
            Text("Add another service")
        }
    }
}