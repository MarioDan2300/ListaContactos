package com.kotlin.contactos_app.data.repository

import com.kotlin.contactos_app.model.Contacto
import com.kotlin.contactos_app.data.dao.ContactoDao
import kotlinx.coroutines.flow.Flow

class ContactoRepository(private val dao: ContactoDao) {
    val contactos: Flow<List<Contacto>> = dao.obtenerContactos()

    suspend fun insertar(contacto: Contacto) {
        dao.insertar(contacto)
    }

    suspend fun actualizar(contacto: Contacto) {
        dao.actualizar(contacto)
    }

    suspend fun eliminar(contacto: Contacto) {
        dao.eliminar(contacto)
    }
}