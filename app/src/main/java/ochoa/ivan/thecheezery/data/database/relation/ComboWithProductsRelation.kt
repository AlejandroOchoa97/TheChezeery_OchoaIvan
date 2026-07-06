package ochoa.ivan.thecheezery.data.database.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import ochoa.ivan.thecheezery.data.database.entity.ComboEntity
import ochoa.ivan.thecheezery.data.database.entity.ProductComboEntity
import ochoa.ivan.thecheezery.data.database.entity.ProductEntity

data class ComboWithProductsRelation(
    @Embedded val combo: ComboEntity,
    @Relation(
        parentColumn = "idCombo",
        entityColumn = "idProducts",
        associateBy = Junction(
            value = ProductComboEntity::class,
            parentColumn = "idCombo",
            entityColumn = "idProduct"
        )
    )
    val products: List<ProductEntity>
)
