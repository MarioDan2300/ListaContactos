package com.kotlin.contactos_app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kotlin.contactos_app.ui.screens.ContactDetailScreen
import com.kotlin.contactos_app.ui.screens.ContactFormScreen
import com.kotlin.contactos_app.ui.screens.ContactListScreen
import com.kotlin.contactos_app.viewmodel.ContactoViewModel

@Composable
fun AppNavigation(viewModel: ContactoViewModel) {
    val navController = rememberNavController()
    val listaContactos by viewModel.contactos.collectAsState()

    NavHost(navController = navController, startDestination = "lista") {

        composable("lista") {
            ContactListScreen(
                contactos = listaContactos,
                onContactClick = { id ->
                    navController.navigate("detalle/$id")
                },
                onAddClick = {
                    navController.navigate("formulario")
                }
            )
        }

        composable(
            route = "formulario?id={id}",
            arguments = listOf(navArgument("id") {
                type = NavType.IntType
                defaultValue = -1
            })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            val contactoAEditar = listaContactos.find { it.id == id }

            ContactFormScreen(
                contacto = contactoAEditar,
                onSave = { contacto ->
                    if (id == -1) {
                        viewModel.insertar(contacto)
                    } else {
                        viewModel.actualizar(contacto)
                    }
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val contacto = listaContactos.find { it.id == id }

            contacto?.let {
                ContactDetailScreen(
                    contacto = it,
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}