package com.example.mycontacts.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mycontacts.ui.theme.screens.AddContactScreen
import com.example.mycontacts.ui.theme.screens.ContactsListScreen
import com.example.mycontacts.ui.theme.screens.DetailsContactScreen
import com.example.mycontacts.viewmodel.ContactsViewModel

@Composable
fun NavGraph(
    viewModel: ContactsViewModel = viewModel()
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "contacts"
    ) {

        composable("contacts") {

            ContactsListScreen(

                contacts = viewModel.contacts,

                onAddClick = {
                    navController.navigate("add")
                },

                onContactClick = { id ->
                    navController.navigate("details/$id")
                }
            )
        }

        composable("add") {

            AddContactScreen(

                onSave = { name, phone, email ->

                    viewModel.addContact(
                        name,
                        phone,
                        email
                    )

                    navController.popBackStack()
                },

                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "edit/{contactId}",

            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.IntType
                }
            )
        ) {

            val contactId =
                it.arguments?.getInt("contactId") ?: 0

            val contact =
                viewModel.getContactById(contactId)

            contact?.let { currentContact ->

                AddContactScreen(

                    existingContact = currentContact,

                    onSave = { name, phone, email ->

                        viewModel.updateContact(
                            id = contactId,
                            name = name,
                            phone = phone,
                            email = email
                        )

                        navController.popBackStack()
                    },

                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }
        }

        composable(
            route = "details/{contactId}",

            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.IntType
                }
            )
        ) {

            val contactId =
                it.arguments?.getInt("contactId") ?: 0

            DetailsContactScreen(

                contact = viewModel.getContactById(contactId),

                onBack = {
                    navController.popBackStack()
                },

                onDelete = {

                    viewModel.deleteContact(contactId)

                    navController.popBackStack()
                },

                onEdit = {
                    navController.navigate("edit/$contactId")
                }
            )
        }
    }
}