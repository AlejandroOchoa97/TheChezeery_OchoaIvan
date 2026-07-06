package ochoa.ivan.thecheezery.data.repository

import androidx.room.withTransaction
import ochoa.ivan.thecheezery.data.database.AppDatabase
import ochoa.ivan.thecheezery.data.database.entity.ComboEntity
import ochoa.ivan.thecheezery.data.database.entity.ProductComboEntity
import ochoa.ivan.thecheezery.data.database.entity.ProductEntity
import ochoa.ivan.thecheezery.domain.Combo
import ochoa.ivan.thecheezery.domain.ComboWithProducts
import ochoa.ivan.thecheezery.domain.Product

class CheezeryRepository(private val database: AppDatabase) {
    private val products = database.productDao()
    private val combos = database.comboDao()
    private val relations = database.productComboDao()

    suspend fun insertProduct(product: Product): Long = products.insert(product.toEntity())
    suspend fun getAllProducts(): List<Product> = products.getAll().map { it.toDomain() }
    suspend fun getProductsByType(type: String): List<Product> = products.getByType(type).map { it.toDomain() }
    suspend fun getProductById(id: Int): Product? = products.getById(id)?.toDomain()
    suspend fun productCount(): Int = products.count()

    suspend fun insertCombo(combo: Combo, productIds: List<Int>): Long = database.withTransaction {
        val comboId = combos.insert(ComboEntity(combo.id, combo.name, combo.price))
        productIds.distinct().forEach { productId ->
            relations.insert(ProductComboEntity(productId = productId, comboId = comboId.toInt()))
        }
        comboId
    }

    suspend fun getAllCombosWithProducts(): List<ComboWithProducts> =
        combos.getAllWithProducts().map { relation ->
            ComboWithProducts(
                Combo(relation.combo.id, relation.combo.name, relation.combo.price),
                relation.products.map { it.toDomain() }
            )
        }

    private fun Product.toEntity() = ProductEntity(id, name, price, image, description, type)
    private fun ProductEntity.toDomain() = Product(id, name, price, image, description, type)
}
