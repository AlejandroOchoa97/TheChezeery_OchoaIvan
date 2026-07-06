package ochoa.ivan.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import ochoa.ivan.thecheezery.data.database.entity.ProductComboEntity

@Dao
interface ProductComboDao {
    @Insert suspend fun insert(relation: ProductComboEntity): Long
}
