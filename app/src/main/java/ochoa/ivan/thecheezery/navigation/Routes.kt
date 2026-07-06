package ochoa.ivan.thecheezery.navigation

object Routes {
    const val WELCOME = "welcome"
    const val MENU = "menu"
    const val PRODUCTS = "products/{type}"
    const val ADD_PRODUCT = "add_product"
    const val COMBOS = "combos"

    fun products(type: String) = "products/$type"
}
