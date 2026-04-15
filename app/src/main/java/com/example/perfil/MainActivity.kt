package com.example.perfil


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.perfil.ui.theme.TuPerfilAppTheme
import com.example.perfil.viewmodel.PerfilViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TuPerfilAppTheme {
                PantallaPerfil()
            }
        }
    }
}

@Composable
fun PantallaPerfil() {
    val viewModel: PerfilViewModel = viewModel()
    val perfil = viewModel.perfil
    val mostrarExtra by viewModel.mostrarExtra.observeAsState(false)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally  // ← Centra la foto
                ) {
                    // ✅ FOTO DE PERFIL
                    Image(
                        painter = painterResource(id = perfil.fotoResId),
                        contentDescription = "Foto de perfil",
                        modifier = Modifier
                            .size(120.dp)
                            .clip(RoundedCornerShape(60.dp)),  // ← Circular
                        contentScale = ContentScale.Crop
                    )

                    Text(perfil.nombre, style = MaterialTheme.typography.headlineSmall)
                    Text("${perfil.programa} - Semestre ${perfil.semestre}")
                    Text(perfil.descripcion)
                    Text("${perfil.edad} anos - ${perfil.ciudad}")
                    Text(perfil.correo)
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Hobbies", style = MaterialTheme.typography.titleLarge)
                    perfil.hobbies.forEach { hobby ->
                        Text("- $hobby")
                    }
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Pasatiempos", style = MaterialTheme.typography.titleLarge)
                    perfil.pasatiempos.forEach { pasatiempo ->
                        Text("- $pasatiempo")
                    }
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Deportes", style = MaterialTheme.typography.titleLarge)
                    perfil.deportes.forEach { deporte ->
                        Text("- $deporte")
                    }
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Intereses", style = MaterialTheme.typography.titleLarge)
                    perfil.intereses.forEach { interes ->
                        Text("- $interes")
                    }
                }
            }
        }

        item {
            Button(
                onClick = { viewModel.toggleMostrarExtra() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (mostrarExtra) "Ocultar info extra" else "Mostrar info extra")
            }
        }

        if (mostrarExtra) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Text(
                        text = "Informacion adicional:\n- Cumpleanos: 15 de mayo\n- GitHub: @juanperez\n- Idiomas: Espanol, Ingles",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}