package com.kotlin.contactos_app.ui.screens

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kotlin.contactos_app.model.Contacto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactFormScreen(
    contacto: Contacto? = null,
    onSave: (Contacto) -> Unit,
    onCancel: () -> Unit
) {
    val blueHeader = Color(0xFF5C6BC0)
    val lightBackground = Color(0xFFFFFBFF)

    var nombre by remember { mutableStateOf(contacto?.nombre ?: "") }
    var telefono by remember { mutableStateOf(contacto?.telefono ?: "") }
    var correo by remember { mutableStateOf(contacto?.correo ?: "") }

    var nombreError by remember { mutableStateOf(false) }
    var telefonoError by remember { mutableStateOf(false) }
    var correoError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightBackground)
    ) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = if (contacto == null) "Nuevo Contacto" else "Editar Contacto",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            navigationIcon = {
                IconButton(onClick = onCancel) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Regresar", tint = Color.White)
                }
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = blueHeader
            )
        )

        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = nombre,
                onValueChange = {
                    if (it.length <= 15) {
                        nombre = it
                        nombreError = false
                    }
                },
                label = { Text("Nombre") },
                leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                isError = nombreError,
                supportingText = {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        if (nombreError) {
                            Text("El nombre no puede estar vacío")
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                        Text("${nombre.length}/15", textAlign = TextAlign.End)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = telefono,
                onValueChange = {
                    if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                        telefono = it
                        telefonoError = false
                    }
                },
                label = { Text("Teléfono") },
                leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                isError = telefonoError,
                supportingText = {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        if (telefonoError) {
                            Text("Debe contener exactamente 10 dígitos")
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                        Text("${telefono.length}/10", textAlign = TextAlign.End)
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = correo,
                onValueChange = {
                    correo = it
                    correoError = false
                },
                label = { Text("Correo Electrónico") },
                leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                isError = correoError,
                supportingText = {
                    if (correoError) {
                        Text("Ingresa un correo válido (ej: correo@mail.com)")
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    val esNombreValido = nombre.isNotBlank()
                    val esTelefonoValido = telefono.length == 10
                    val esCorreoValido = correo.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(correo).matches()

                    nombreError = !esNombreValido
                    telefonoError = !esTelefonoValido
                    correoError = !esCorreoValido

                    if (esNombreValido && esTelefonoValido && esCorreoValido) {
                        onSave(
                            Contacto(
                                id = contacto?.id ?: 0,
                                nombre = nombre,
                                telefono = telefono,
                                correo = correo,
                                foto = contacto?.foto ?: ""
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = blueHeader),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Guardar",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}