package ochoa.ivan.thecheezery.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ochoa.ivan.thecheezery.data.CombosDAO
import ochoa.ivan.thecheezery.domain.Combo
import ochoa.ivan.thecheezery.domain.ComboWithProducts

class ComboViewModel(private val dao: CombosDAO) : ViewModel() {
    private val _combos = MutableStateFlow<List<ComboWithProducts>>(emptyList())
    val combos: StateFlow<List<ComboWithProducts>> = _combos

    init { refresh() }

    fun addCombo(name: String, price: Float, productIds: List<Int>): Boolean {
        if (name.isBlank() || price <= 0 || productIds.isEmpty()) return false
        val inserted = dao.insertCombo(Combo(name = name.trim(), price = price), productIds) != -1L
        refresh()
        return inserted
    }

    fun refresh() { _combos.value = dao.getAllCombosWithProducts() }
}
