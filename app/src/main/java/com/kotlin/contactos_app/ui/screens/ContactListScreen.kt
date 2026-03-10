package com.kotlin.contactos_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kotlin.contactos_app.model.Contacto
import com.kotlin.contactos_app.ui.components.ContactItem

fun busquedaAproximada(query: String, target: String): Boolean {
    val q = query.lowercase().trim()
    val t = target.lowercase()

    if (q.isEmpty()) return true
    if (t.contains(q)) return true


    if (q.length >= 3) {
        val prefijo = t.take(q.length)
        val erroresTipograficos = q.zip(prefijo).count { it.first != it.second } + Math.abs(q.length - prefijo.length)
        return erroresTipograficos <= 1
    }

    return false
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(
    contactos: List<Contacto>,
    onContactClick: (Int) -> Unit,
    onAddClick: () -> Unit
) {
    val bluePrimary = Color(0xFF5C6BC0)
    val lightBackground = Color(0xFFFFFBFF)

    var searchQuery by remember { mutableStateOf("") }


    val contactosFiltrados = contactos.filter {
        busquedaAproximada(searchQuery, it.nombre) || it.telefono.contains(searchQuery)
    }


    val contactosAgrupados = contactosFiltrados
        .sortedBy { it.nombre.lowercase() }
        .groupBy { it.nombre.firstOrNull()?.uppercaseChar() ?: '#' }

    Scaffold(
        containerColor = lightBackground,
        topBar = {
            Column(
                modifier = Modifier
                    .background(lightBackground)
                    .fillMaxWidth()
            ) {
                CenterAlignedTopAppBar(
                    title = { Text("Contactos", fontWeight = FontWeight.Bold) },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = lightBackground
                    )
                )

                // Barra de Busqueda
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    placeholder = { Text("Buscar...") }, // Leyenda simplificada
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = bluePrimary) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Filled.Clear, contentDescription = null, tint = Color.Gray)
                            }
                        }
                    },
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = bluePrimary,
                        unfocusedBorderColor = Color.LightGray,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onAddClick() },
                containerColor = bluePrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { padding ->
        if (contactosFiltrados.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No se encontraron resultados", color = Color.Gray)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                contactosAgrupados.forEach { (letra, listaPorLetra) ->
                    item {
                        LetterHeader(letra = letra.toString())
                    }

                    items(listaPorLetra) { contacto ->
                        ContactItem(contacto = contacto) {
                            onContactClick(contacto.id)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun LetterHeader(letra: String) {
    val lightBlue = Color(0xFFE8EAF6)
    val darkBlue = Color(0xFF5C6BC0)

    Box(
        modifier = Modifier
            .padding(vertical = 12.dp)
            .size(36.dp)
            .background(lightBlue, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = letra,
            color = darkBlue,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}