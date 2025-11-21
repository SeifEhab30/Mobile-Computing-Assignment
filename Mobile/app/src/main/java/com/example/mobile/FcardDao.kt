import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FcardDao {

    @Insert
    suspend fun insertQuiz(fcard: Fcard)

    @Query("SELECT Distinct category FROM fcard")
    suspend fun Loadcateg(): List<String>

    @Query("SELECT * FROM fcard WHERE category = :category ORDER BY RANDOM() LIMIT 1")
    suspend fun randomFcard(category: String): Fcard

    @Query ("SELECT answer FROM fcard WHERE question = :question")
    suspend fun loadanswer(question: String): String
}
