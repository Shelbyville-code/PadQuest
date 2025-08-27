import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "listings_table")
data class Listing(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val imageUrls: List<String>,
    val title: String,
    val price: String,
    val location: String,
    val description: String
)
