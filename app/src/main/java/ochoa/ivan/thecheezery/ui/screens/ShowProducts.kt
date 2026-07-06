package ochoa.ivan.thecheezery.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ochoa.ivan.thecheezery.domain.Product
import ochoa.ivan.thecheezery.ui.theme.Pinky
import ochoa.ivan.thecheezery.viewModel.ProductViewModel

@Composable
fun ShowProducts(type: String, viewModel: ProductViewModel, onBack: () -> Unit) {
    LaunchedEffect(type) { viewModel.refresh(type) }
    val products by viewModel.products.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("← Menú") }
            Text(type, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Pinky)
        }
        if (products.isEmpty()) Text("No hay productos en esta categoría.", modifier = Modifier.padding(24.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(products, key = { it.id }) { ProductItem(it) }
        }
    }
}

@Composable
private fun ProductItem(product: Product) {
    val context = LocalContext.current
    val imageId = context.resources.getIdentifier(product.image, "drawable", context.packageName)
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(3.dp)) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            if (imageId != 0) Image(painterResource(imageId), product.name, Modifier.size(86.dp), contentScale = ContentScale.Crop)
            Column(Modifier.padding(start = 14.dp).weight(1f)) {
                Text(product.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("$${"%.2f".format(product.price)}", color = Pinky, fontWeight = FontWeight.Bold)
                Text(product.description.orEmpty(), fontSize = 13.sp, maxLines = 2)
            }
        }
    }
}
