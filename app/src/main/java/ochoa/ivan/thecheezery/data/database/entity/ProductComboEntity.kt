package ochoa.ivan.thecheezery.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ProductsCombo",
    foreignKeys = [
        ForeignKey(ProductEntity::class, ["idProducts"], ["idProduct"], onDelete = ForeignKey.CASCADE),
        ForeignKey(ComboEntity::class, ["idCombo"], ["idCombo"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("idProduct"), Index("idCombo"), Index(value = ["idProduct", "idCombo"], unique = true)]
)
data class ProductComboEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "idProductsCombo") val id: Int = 0,
    @ColumnInfo(name = "idProduct") val productId: Int,
    @ColumnInfo(name = "idCombo") val comboId: Int
)
