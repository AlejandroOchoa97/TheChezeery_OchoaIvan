package ochoa.ivan.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import ochoa.ivan.thecheezery.data.database.entity.ComboEntity
import ochoa.ivan.thecheezery.data.database.relation.ComboWithProductsRelation

@Dao
interface ComboDao {
    @Insert suspend fun insert(combo: ComboEntity): Long
    @Transaction @Query("SELECT * FROM Combos ORDER BY nameCombo")
    suspend fun getAllWithProducts(): List<ComboWithProductsRelation>
}
