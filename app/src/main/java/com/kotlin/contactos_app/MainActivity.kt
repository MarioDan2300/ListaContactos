package com.kotlin.contactos_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.kotlin.contactos_app.data.database.ContactoDatabase
import com.kotlin.contactos_app.data.repository.ContactoRepository
import com.kotlin.contactos_app.AppNavigation
import com.kotlin.contactos_app.viewmodel.ContactoViewModel
import com.kotlin.contactos_app.viewmodel.ContactoViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicializar Base de Datos y Repositorio
        val database = ContactoDatabase.getDatabase(this)
        val repository = ContactoRepository(database.contactoDao())

        // 2. Inicializar ViewModel
        val viewModelFactory = ContactoViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[ContactoViewModel::class.java]

        setContent {
            // 3. Navegación
            AppNavigation(viewModel = viewModel)
        }
    }
}