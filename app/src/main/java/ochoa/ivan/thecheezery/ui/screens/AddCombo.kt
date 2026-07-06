package ochoa.ivan.thecheezery.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ochoa.ivan.thecheezery.viewModel.ComboViewModel
import ochoa.ivan.thecheezery.viewModel.ProductViewModel

@Composable
fun AddCombo(productViewModel: ProductViewModel, comboViewModel: ComboViewModel, onBack: () -> Unit) {
    LaunchedEffect(Unit) { productViewModel.refresh() }
    val products by productViewModel.products.collectAsState()
    val combos by comboViewModel.combos.collectAsState()
    val selected = remember { mutableStateListOf<Int>() }
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TextButton(onClick = onBack) { Text("← Menú") }
        Text("Create combo")
        OutlinedTextField(name, { name = it }, label = { Text("Combo name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(price, { price = it }, label = { Text("Price") }, modifier = Modifier.fillMaxWidth())
        Text("Select products")
        products.forEach { product ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(product.id in selected, { checked -> if (checked) selected.add(product.id) else selected.remove(product.id) })
                Text(product.name)
            }
        }
        Button(onClick = {
            message = if (comboViewModel.addCombo(name, price.toFloatOrNull() ?: 0f, selected)) {
                name = ""; price = ""; selected.clear(); "Combo saved"
            } else "Enter name, price and at least one product"
        }, modifier = Modifier.fillMaxWidth()) { Text("Save combo") }
        Text(message)
        HorizontalDivider(Modifier.padding(vertical = 8.dp))
        Text("Saved combos")
        combos.forEach { item ->
            Text("${item.combo.name} - $${"%.2f".format(item.combo.price)}")
            Text(item.products.joinToString { it.name }, modifier = Modifier.padding(bottom = 8.dp))
        }
    }
}
