package com.example.perfil.viewmodel


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.perfil.model.Perfil
import com.example.perfil.R  // ← Agrega esta importación

class PerfilViewModel : ViewModel() {
    private val _mostrarExtra = MutableLiveData(false)
    val mostrarExtra: LiveData<Boolean> = _mostrarExtra

    val perfil = Perfil(
        nombre = "Juan Perez",
        edad = 21,
        ciudad = "Bogota",
        correo = "juan@email.com",
        programa = "Ingenieria de Software",
        semestre = 6,
        descripcion = "Apasionado por la tecnologia y el desarrollo movil",
        hobbies = listOf("Leer", "Videojuegos", "Musica"),
        pasatiempos = listOf("Ver series", "Cocinar", "Fotografia"),
        deportes = listOf("Futbol", "Natacion"),
        intereses = listOf("IA", "Android", "Arquitectura"),
        fotoResId = R.drawable.imagen  // ← Agrega esta línea (nombre de tu imagen)
    )

    fun toggleMostrarExtra() {
        _mostrarExtra.value = _mostrarExtra.value != true
    }
}