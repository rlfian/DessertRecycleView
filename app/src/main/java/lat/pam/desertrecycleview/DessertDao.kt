package lat.pam.desertrecycleview

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface DessertDao {
    @Query("SELECT * FROM desserts ORDER BY id ASC")
    fun getAllDesserts(): LiveData<List<Dessert>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(dessert: Dessert)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(desserts: List<Dessert>)

    @Update
    suspend fun update(dessert: Dessert)

    @Delete
    suspend fun delete(dessert: Dessert)
}
