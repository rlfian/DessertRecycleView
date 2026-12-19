package lat.pam.desertrecycleview

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "desserts")
data class Dessert(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val description: String,
    val imageRes: Int,
    val colorHex: String
)
