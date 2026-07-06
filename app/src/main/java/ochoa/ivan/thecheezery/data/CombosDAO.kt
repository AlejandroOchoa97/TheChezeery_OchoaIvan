package ochoa.ivan.thecheezery.data

import android.content.ContentValues
import ochoa.ivan.thecheezery.data.CheezeryContract.CombosEntry
import ochoa.ivan.thecheezery.data.CheezeryContract.ProductsComboEntry
import ochoa.ivan.thecheezery.domain.Combo
import ochoa.ivan.thecheezery.domain.ComboWithProducts

class CombosDAO(private val dbHelper: DatabaseHelper, private val productsDAO: ProductsDAO) {
    fun insertCombo(combo: Combo, productIds: List<Int>): Long {
        val db = dbHelper.writableDatabase
        db.beginTransaction()
        return try {
            val comboId = db.insertOrThrow(CombosEntry.TABLE_NAME, null, ContentValues().apply {
                put(CombosEntry.COLUMN_NAME, combo.name)
                put(CombosEntry.COLUMN_PRICE, combo.price)
            })
            productIds.distinct().forEach { productId ->
                db.insertOrThrow(ProductsComboEntry.TABLE_NAME, null, ContentValues().apply {
                    put(ProductsComboEntry.COLUMN_PRODUCT_ID, productId)
                    put(ProductsComboEntry.COLUMN_COMBO_ID, comboId)
                })
            }
            db.setTransactionSuccessful()
            comboId
        } finally { db.endTransaction() }
    }

    fun getAllCombosWithProducts(): List<ComboWithProducts> {
        val db = dbHelper.readableDatabase
        val combos = mutableListOf<ComboWithProducts>()
        db.query(CombosEntry.TABLE_NAME, null, null, null, null, null, CombosEntry.COLUMN_NAME).use { cursor ->
            while (cursor.moveToNext()) {
                val combo = Combo(
                    cursor.getInt(cursor.getColumnIndexOrThrow(CombosEntry.COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(CombosEntry.COLUMN_NAME)),
                    cursor.getFloat(cursor.getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE))
                )
                val products = mutableListOf<ochoa.ivan.thecheezery.domain.Product>()
                db.query(
                    ProductsComboEntry.TABLE_NAME,
                    arrayOf(ProductsComboEntry.COLUMN_PRODUCT_ID),
                    "${ProductsComboEntry.COLUMN_COMBO_ID} = ?", arrayOf(combo.id.toString()), null, null, null
                ).use { relation ->
                    while (relation.moveToNext()) {
                        productsDAO.getProductById(relation.getInt(0))?.let(products::add)
                    }
                }
                combos += ComboWithProducts(combo, products)
            }
        }
        return combos
    }
}
