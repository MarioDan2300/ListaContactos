package com.kotlin.contactos_app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Voicemail
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kotlin.contactos_app.viewmodel.ContactoViewModel
import com.kotlin.contactos_app.model.Contacto
import com.kotlin.contactos_app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailScreen(
    contacto: Contacto,
    navController: NavController,
    viewModel: ContactoViewModel
) {
    val blueHeader = Color(0xFF5C6BC0)
    val lightBackground = Color(0xFFFFFBFF)
    val textOnBlue = Color.White
    val textOnLight = Color.DarkGray
    val iconOnLight = Color.DarkGray

    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Eliminar contacto") },
            text = { Text("¿Estás seguro de que deseas eliminar a ${contacto.nombre}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.eliminar(contacto)
                        showDialog = false
                        navController.popBackStack()
                    }
                ) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightBackground)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(blueHeader)
                .padding(bottom = 32.dp), // Espacio antes del límite inferior
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = null, tint = textOnBlue)
                }

                Row {
                    // Botón Editar
                    IconButton(
                        onClick = { navController.navigate("formulario?id=${contacto.id}") },
                        modifier = Modifier
                            .background(Color.White, CircleShape)
                            .size(40.dp)
                    ) {
                        Icon(Icons.Filled.Edit, contentDescription = null, tint = blueHeader, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))

                    // Botón Eliminar
                    IconButton(
                        onClick = { showDialog = true },
                        modifier = Modifier
                            .background(Color.White, CircleShape)
                            .size(40.dp)
                    ) {
                        Icon(Icons.Filled.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(20.dp))
                    }
                }
            }

            Image(
                painter = painterResource(id = R.drawable.contact),
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(4.dp, textOnBlue, CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = contacto.nombre,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = textOnBlue,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = (-30).dp) // Esto sube la fila exactamente a la mitad del círculo
                .padding(horizontal = 48.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ActionItem(
                text = "Llamar",
                icon = Icons.Filled.Phone,
                blueColor = blueHeader,
                textColor = textOnLight
            ) { }

            ActionItem(
                text = "Correo",
                icon = Icons.Filled.Email,
                blueColor = blueHeader,
                textColor = textOnLight
            ) { }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                DetailItem(
                    icon = Icons.Filled.Email,
                    label = "Correo Electrónico",
                    value = contacto.correo,
                    iconTint = iconOnLight,
                    textTint = textOnLight
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(16.dp))

                DetailItem(
                    icon = Icons.Filled.Phone,
                    label = "Teléfono",
                    value = contacto.telefono,
                    iconTint = iconOnLight,
                    textTint = textOnLight
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SecondaryActionItem(
                text = "Buzón",
                icon = Icons.Filled.Voicemail,
                tint = iconOnLight
            ) { }

            SecondaryActionItem(
                text = "Bloquear",
                icon = Icons.Filled.Block,
                tint = iconOnLight
            ) { }

            SecondaryActionItem(
                text = "Compartir",
                icon = Icons.Filled.Share,
                tint = iconOnLight
            ) { }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionItem(text: String, icon: ImageVector, blueColor: Color, textColor: Color, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 6.dp, // Sombra para que se note el efecto flotante
            modifier = Modifier.size(60.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = blueColor, modifier = Modifier.size(28.dp))
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium, color = textColor, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun SecondaryActionItem(text: String, icon: ImageVector, tint: Color, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = text, style = MaterialTheme.typography.labelMedium, color = tint)
    }
}

@Composable
fun DetailItem(icon: ImageVector, label: String, value: String, iconTint: Color, textTint: Color) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(
            icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier
                .size(24.dp)
                .padding(top = 4.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.bodyMedium, color = textTint)
            Text(text = value, style = MaterialTheme.typography.bodyLarge, color = textTint)
        }
    }
}