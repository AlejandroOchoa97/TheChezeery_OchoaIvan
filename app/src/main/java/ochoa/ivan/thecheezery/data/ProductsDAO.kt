package ochoa.ivan.thecheezery.data

import android.content.ContentValues
import android.database.Cursor
import ochoa.ivan.thecheezery.data.CheezeryContract.ProductsEntry
import ochoa.ivan.thecheezery.domain.Product

class ProductsDAO(private val dbHelper: DatabaseHelper) {
    fun insertProduct(product: Product): Long = dbHelper.writableDatabase.insert(
        ProductsEntry.TABLE_NAME, null, ContentValues().apply {
            put(ProductsEntry.COLUMN_NAME, product.name)
            put(ProductsEntry.COLUMN_PRICE, product.price)
            put(ProductsEntry.COLUMN_IMAGE, product.image)
            put(ProductsEntry.COLUMN_DESCRIPTION, product.description)
            put(ProductsEntry.COLUMN_TYPE, product.type)
        }
    )

    fun getAllProducts(): List<Product> = queryProducts()

    fun getProductsByType(type: String): List<Product> = queryProducts(
        "${ProductsEntry.COLUMN_TYPE} = ?", arrayOf(type)
    )

    fun getProductById(productId: Int): Product? = queryProducts(
        "${ProductsEntry.COLUMN_ID} = ?", arrayOf(productId.toString())
    ).firstOrNull()

    private fun queryProducts(selection: String? = null, args: Array<String>? = null): List<Product> {
        val products = mutableListOf<Product>()
        dbHelper.readableDatabase.query(
            ProductsEntry.TABLE_NAME, null, selection, args, null, null, ProductsEntry.COLUMN_NAME
        ).use { cursor -> while (cursor.moveToNext()) products += cursor.toProduct() }
        return products
    }

    private fun Cursor.toProduct() = Product(
        id = getInt(getColumnIndexOrThrow(ProductsEntry.COLUMN_ID)),
        name = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME)),
        price = getFloat(getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE)),
        image = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE)),
        description = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION)),
        type = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE))
    )
}
