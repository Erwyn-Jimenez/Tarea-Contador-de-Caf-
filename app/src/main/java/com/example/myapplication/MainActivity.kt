package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                ContadorApp()
            }
        }
    }
}

@Composable
fun ContadorApp() {
    var contador by remember { mutableStateOf(0) }

    ContadorPantalla(
        contador = contador,
        onIncrementar = { contador++ },
        onReiniciar = { contador = 0 }
    )
}

@Composable
fun ContadorPantalla(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Tazas: $contador")

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = onIncrementar) {
                Text("Añadir taza ☕")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = onReiniciar) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (contador > 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red
            )
        }
    }
}