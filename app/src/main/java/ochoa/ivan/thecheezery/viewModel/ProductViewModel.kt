package ochoa.ivan.thecheezery.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ochoa.ivan.thecheezery.data.ProductsDAO
import ochoa.ivan.thecheezery.domain.Product

class ProductViewModel(private val dao: ProductsDAO) : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    init { refresh() }

    fun refresh(type: String? = null) {
        _products.value = if (type.isNullOrBlank()) dao.getAllProducts() else dao.getProductsByType(type)
    }

    fun addProduct(product: Product): Boolean {
        val inserted = dao.insertProduct(product) != -1L
        refresh()
        return inserted
    }

    fun getById(id: Int): Product? = dao.getProductById(id)
}
