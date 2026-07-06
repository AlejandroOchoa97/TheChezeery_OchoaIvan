package ochoa.ivan.thecheezery.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "idProducts") val id: Int = 0,
    @ColumnInfo(name = "nameProducts") val name: String,
    @ColumnInfo(name = "priceProducts") val price: Float,
    @ColumnInfo(name = "imageProducts") val image: String?,
    @ColumnInfo(name = "descriptionProducts") val description: String?,
    @ColumnInfo(name = "typeProducts") val type: String
)
