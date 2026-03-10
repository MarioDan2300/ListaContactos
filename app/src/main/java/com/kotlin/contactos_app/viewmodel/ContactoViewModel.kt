package com.kotlin.contactos_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotlin.contactos_app.model.Contacto
import com.kotlin.contactos_app.data.repository.ContactoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ContactoViewModel(private val repository: ContactoRepository) : ViewModel() {

    val contactos = repository.contactos.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun insertar(contacto: Contacto) {
        viewModelScope.launch {
            repository.insertar(contacto)
        }
    }

    fun actualizar(contacto: Contacto) {
        viewModelScope.launch {
            repository.actualizar(contacto)
        }
    }

    fun eliminar(contacto: Contacto) {
        viewModelScope.launch {
            repository.eliminar(contacto)
        }
    }
}