package ochoa.ivan.thecheezery.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ochoa.ivan.thecheezery.domain.Product
import ochoa.ivan.thecheezery.ui.theme.Pinky
import ochoa.ivan.thecheezery.viewModel.ProductViewModel

val PRODUCT_TYPES = listOf("Hot drinks", "Cold drinks", "Salties", "Sweets")

@Composable
fun AddProduct(viewModel: ProductViewModel, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var image by remember { mutableStateOf("americano") }
    var description by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(PRODUCT_TYPES.first()) }
    var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        TextButton(onClick = onBack) { Text("← Menú") }
        Text("Add new product")
        OutlinedTextField(name, { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(price, { price = it }, label = { Text("Price") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(image, { image = it }, label = { Text("Drawable name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(description, { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
        Text("Product type")
        PRODUCT_TYPES.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { option -> FilterChip(type == option, { type = option }, { Text(option) }, modifier = Modifier.weight(1f)) }
            }
        }
        Button(
            onClick = {
                val amount = price.toFloatOrNull()
                message = if (name.isBlank() || amount == null || amount <= 0) "Complete name and valid price"
                else if (viewModel.addProduct(Product(name = name.trim(), price = amount, image = image.trim(), description = description.trim(), type = type))) {
                    name = ""; price = ""; description = ""; "Product saved"
                } else "Could not save product"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Pinky), modifier = Modifier.fillMaxWidth()
        ) { Text("Save product") }
        Text(message)
    }
}
