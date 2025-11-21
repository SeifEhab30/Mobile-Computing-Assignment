import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Fcard::class], version = 1)
abstract class FcardDatabase : RoomDatabase() {

    abstract fun fcardDao(): FcardDao

    companion object {
        @Volatile
        private var INSTANCE: FcardDatabase? = null

        fun getInstance(context: Context): FcardDatabase {
            if (INSTANCE == null) {
                synchronized(lock = FcardDatabase::class) {

                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            FcardDatabase::class.java,
                            "Fcarddatabase"
                        ).build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}