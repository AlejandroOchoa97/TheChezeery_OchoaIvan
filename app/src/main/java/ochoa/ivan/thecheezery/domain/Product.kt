package ochoa.ivan.thecheezery.domain

data class Product (
    val id: Int = 0,
    val name: String,
    val price: Float,
    val image: String? = null, //Podria ser una URI o el nombre del recurso.
    val description: String? = null,
    val type: String
 )

