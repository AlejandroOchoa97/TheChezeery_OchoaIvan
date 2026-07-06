package ochoa.ivan.thecheezery.data

object CheezeryContract {

    object CombosEntry {
        const val TABLE_NAME = "Combos"
        const val COLUMN_ID = "idCombo"
        const val COLUMN_NAME =  "nameCombo"
        const val COLUMN_PRICE = "priceCombo"
    }

    object ProductsEntry{
        const val TABLE_NAME = "Products"
        const val COLUMN_ID = "idProducts"
        const val COLUMN_NAME = "nameProducts"
        const val COLUMN_PRICE = "priceProducts"
        const val COLUMN_IMAGE = "imageProducts"
        const val COLUMN_DESCRIPTION = "descriptionProducts"
        const val COLUMN_TYPE = "typeProducts"
    }

    object ProductsComboEntry {
        const val TABLE_NAME = "ProductsCombo"
        const val COLUMN_ID = "idProductsCombo"
        const val COLUMN_PRODUCT_ID = "idProduct"
        const val COLUMN_COMBO_ID ="idCombo"
    }

}
