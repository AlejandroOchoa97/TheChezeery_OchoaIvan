package ochoa.ivan.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import ochoa.ivan.thecheezery.data.database.entity.ProductEntity

@Dao
interface ProductDao {
    @Insert suspend fun insert(product: ProductEntity): Long
    @Update suspend fun update(product: ProductEntity)
    @Delete suspend fun delete(product: ProductEntity)
    @Query("SELECT * FROM Products ORDER BY nameProducts") suspend fun getAll(): List<ProductEntity>
    @Query("SELECT * FROM Products WHERE idProducts = :id LIMIT 1") suspend fun getById(id: Int): ProductEntity?
    @Query("SELECT * FROM Products WHERE typeProducts = :type ORDER BY nameProducts") suspend fun getByType(type: String): List<ProductEntity>
    @Query("SELECT COUNT(*) FROM Products") suspend fun count(): Int
}
