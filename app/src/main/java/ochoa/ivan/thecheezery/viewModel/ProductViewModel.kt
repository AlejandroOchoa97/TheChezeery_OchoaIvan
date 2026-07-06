package ochoa.ivan.thecheezery.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ochoa.ivan.thecheezery.data.repository.CheezeryRepository
import ochoa.ivan.thecheezery.domain.Product

class ProductViewModel(private val repository: CheezeryRepository) : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    init { refresh() }

    fun refresh(type: String? = null) {
        viewModelScope.launch {
            _products.value = if (type.isNullOrBlank()) repository.getAllProducts()
            else repository.getProductsByType(type)
        }
    }

    fun addProduct(product: Product): Boolean {
        if (product.name.isBlank() || product.price <= 0 || product.type.isBlank()) return false
        viewModelScope.launch {
            repository.insertProduct(product)
            refresh()
        }
        return true
    }
}
