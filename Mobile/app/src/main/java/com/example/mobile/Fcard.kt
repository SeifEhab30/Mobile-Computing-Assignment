import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fcard")
data class Fcard(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val question: String,
    val answer: String,
    val category: String
)
