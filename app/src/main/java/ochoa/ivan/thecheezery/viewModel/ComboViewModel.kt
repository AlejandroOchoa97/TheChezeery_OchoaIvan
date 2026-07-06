package ochoa.ivan.thecheezery.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ochoa.ivan.thecheezery.data.repository.CheezeryRepository
import ochoa.ivan.thecheezery.domain.Combo
import ochoa.ivan.thecheezery.domain.ComboWithProducts

class ComboViewModel(private val repository: CheezeryRepository) : ViewModel() {
    private val _combos = MutableStateFlow<List<ComboWithProducts>>(emptyList())
    val combos: StateFlow<List<ComboWithProducts>> = _combos

    init { refresh() }

    fun addCombo(name: String, price: Float, productIds: List<Int>): Boolean {
        if (name.isBlank() || price <= 0 || productIds.isEmpty()) return false
        viewModelScope.launch {
            repository.insertCombo(Combo(name = name.trim(), price = price), productIds)
            refresh()
        }
        return true
    }

    fun refresh() {
        viewModelScope.launch { _combos.value = repository.getAllCombosWithProducts() }
    }
}
