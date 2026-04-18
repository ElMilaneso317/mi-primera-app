package com.example.segundapractica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.segundapractica.ui.theme.SegundaPracticaTheme

class MainActivity : ComponentActivity() {
    @Composable
    fun MiAplicacion(){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Curso de Android", style = MaterialTheme.typography.titleLarge)
                Text(text = "ITMA II padrino!", color = Color.Blue)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Esta es una descripción de lo que estamos aprendiendo hoy.")
            Button(
                onClick = {/*Aquí se pone la lógica*/},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Empezar ahora")
            }
        }
    }
    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun VistaPrevia(){
        MiAplicacion()
    }
}