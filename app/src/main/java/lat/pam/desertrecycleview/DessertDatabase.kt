package lat.pam.desertrecycleview

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Dessert::class], version = 1, exportSchema = false)
abstract class DessertDatabase : RoomDatabase() {

    abstract fun dessertDao(): DessertDao

    companion object {
        @Volatile
        private var INSTANCE: DessertDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): DessertDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DessertDatabase::class.java,
                    "dessert_database"
                )
                    .addCallback(DessertDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DessertDatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateInitialData(database.dessertDao())
                    }
                }
            }

            private suspend fun populateInitialData(dao: DessertDao) {
                val initialDesserts = listOf(
                    Dessert(
                        description = "Donuts are glazed and sprinkled with candy.",
                        imageRes = R.drawable.donut_circle,
                        colorHex = "#C1E8C5"
                    ),
                    Dessert(
                        description = "Ice cream sandwiches have chocolate wafers and vanilla filling.",
                        imageRes = R.drawable.icecream_circle,
                        colorHex = "#BBE0F8"
                    ),
                    Dessert(
                        description = "Froyo is premium self-serve frozen yogurt.",
                        imageRes = R.drawable.froyo_circle,
                        colorHex = "#E4BCDF"
                    )
                )
                dao.insertAll(initialDesserts)
            }
        }
    }
}
