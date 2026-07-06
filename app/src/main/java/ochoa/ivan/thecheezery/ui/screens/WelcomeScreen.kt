package ochoa.ivan.thecheezery.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ochoa.ivan.thecheezery.R
import ochoa.ivan.thecheezery.ui.theme.Brighter_Pink
import ochoa.ivan.thecheezery.ui.theme.Purple_grey

@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        Image(painterResource(R.drawable.imagen1), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Purple_grey.copy(.95f)))))
        Column(
            Modifier.fillMaxSize().padding(28.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painterResource(R.drawable.the_cheezery), "The Cheezery", Modifier.fillMaxWidth(.8f))
            Text("Welcome to The Cheezery", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(
                "El sabor de los mejores cafés, postres y antojos en un solo lugar.",
                color = Color.White, textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 16.dp)
            )
            Button(onClick = onStart, colors = ButtonDefaults.buttonColors(containerColor = Brighter_Pink)) {
                Text("Get started")
            }
        }
    }
}
