package com.example.mapa_y_compose

import android.os.Bundle
import android.widget.CalendarView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.mapa_y_compose.ui.theme.Mapa_y_ComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Mapa_y_ComposeTheme {
                PantallaCalendario()
            }
        }
    }
}

@Composable
fun PantallaCalendario() {

    var fechaSeleccionada by remember {
        mutableStateOf("No se ha seleccionado ninguna fecha")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Selecciona una fecha",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        AndroidView(
            factory = { context ->
                CalendarView(context).apply {

                    setOnDateChangeListener { _, year, month, dayOfMonth ->
                        fechaSeleccionada =
                            "$dayOfMonth/${month + 1}/$year"
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Fecha seleccionada: $fechaSeleccionada",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}