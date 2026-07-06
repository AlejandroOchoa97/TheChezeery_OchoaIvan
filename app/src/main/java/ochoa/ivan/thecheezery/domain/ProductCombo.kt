package ochoa.ivan.thecheezery.domain

data class ProductCombo (
    val id: Int=0,
    //Solo guarda FK
    val productId: Int,
    val comboId: Int
)