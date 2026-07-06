package ochoa.ivan.thecheezery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import ochoa.ivan.thecheezery.data.database.AppDatabase
import ochoa.ivan.thecheezery.data.repository.CheezeryRepository
import ochoa.ivan.thecheezery.domain.Product
import ochoa.ivan.thecheezery.navigation.CheezeryNavigation
import ochoa.ivan.thecheezery.ui.theme.TheCheezeryTheme
import ochoa.ivan.thecheezery.viewModel.ComboViewModel
import ochoa.ivan.thecheezery.viewModel.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = CheezeryRepository(AppDatabase.getInstance(applicationContext))
        val productViewModel = ProductViewModel(repository)
        val comboViewModel = ComboViewModel(repository)
        lifecycleScope.launch {
            seedProducts(repository)
            productViewModel.refresh()
            comboViewModel.refresh()
        }

        setContent {
            TheCheezeryTheme {
                CheezeryNavigation(productViewModel, comboViewModel)
            }
        }
    }

    private suspend fun seedProducts(repository: CheezeryRepository) {
        if (repository.productCount() > 0) return
        listOf(
            Product(name = "Americano", price = 45f, image = "americano", description = "Café intenso y aromático.", type = "Hot drinks"),
            Product(name = "Capuccino", price = 62f, image = "capuccino", description = "Espresso con leche y espuma.", type = "Hot drinks"),
            Product(name = "Chai latte", price = 68f, image = "chailatte", description = "Té especiado con leche.", type = "Hot drinks"),
            Product(name = "Cold brew", price = 65f, image = "coldbrew", description = "Café extraído en frío.", type = "Cold drinks"),
            Product(name = "Caramel frappe", price = 82f, image = "caramel_frap", description = "Bebida fría de café y caramelo.", type = "Cold drinks"),
            Product(name = "Oreo milkshake", price = 86f, image = "oreomilkshake", description = "Malteada cremosa con galleta.", type = "Cold drinks"),
            Product(name = "Club sandwich", price = 115f, image = "clubsandwich", description = "Sándwich completo de pollo y vegetales.", type = "Salties"),
            Product(name = "Nachos", price = 92f, image = "nachos", description = "Crujientes nachos con queso.", type = "Salties"),
            Product(name = "Chicken crepes", price = 108f, image = "chickencrepes", description = "Crepas saladas rellenas de pollo.", type = "Salties"),
            Product(name = "Red velvet cake", price = 78f, image = "redvelvetcake", description = "Pastel suave con betún de queso.", type = "Sweets"),
            Product(name = "Blueberry cake", price = 76f, image = "blueberrycake", description = "Pastel artesanal de moras.", type = "Sweets"),
            Product(name = "Tiramisú", price = 85f, image = "tiramisu", description = "Postre italiano de café y mascarpone.", type = "Sweets")
        ).forEach { repository.insertProduct(it) }
    }
}
