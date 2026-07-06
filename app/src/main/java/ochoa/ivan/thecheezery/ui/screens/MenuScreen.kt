package ochoa.ivan.thecheezery.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ochoa.ivan.thecheezery.R
import ochoa.ivan.thecheezery.ui.theme.Brighter_Pink
import ochoa.ivan.thecheezery.ui.theme.Less_Purple
import ochoa.ivan.thecheezery.ui.theme.Pinky
import ochoa.ivan.thecheezery.ui.theme.Very_purple

@Composable
fun MenuScreen(onType: (String) -> Unit, onAddProduct: () -> Unit, onCombos: () -> Unit) {
    val first = Brush.verticalGradient(listOf(Brighter_Pink, Pinky))
    val second = Brush.verticalGradient(listOf(Pinky, Less_Purple))
    val third = Brush.verticalGradient(listOf(Less_Purple, Very_purple))
    Column(
        Modifier.fillMaxSize().padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(painterResource(R.drawable.the_cheezery), "The Cheezery", Modifier.fillMaxWidth(.72f).padding(bottom = 24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MenuTile("Hot drinks", first, Modifier.weight(1f)) { onType("Hot drinks") }
            MenuTile("Cold drinks", first, Modifier.weight(1f)) { onType("Cold drinks") }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MenuTile("Salties", second, Modifier.weight(1f)) { onType("Salties") }
            MenuTile("Sweets", second, Modifier.weight(1f)) { onType("Sweets") }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MenuTile("Combos", third, Modifier.weight(1f), onCombos)
            MenuTile("Add new product", third, Modifier.weight(1f), onAddProduct)
        }
    }
}

@Composable
private fun MenuTile(text: String, brush: Brush, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier.aspectRatio(1.45f).padding(vertical = 5.dp).background(brush, RoundedCornerShape(10.dp)).clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) { Text(text, color = Color.White, fontWeight = FontWeight.Bold) }
}
