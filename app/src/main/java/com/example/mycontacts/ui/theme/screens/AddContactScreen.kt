package com.example.mycontacts.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycontacts.data.Contact

@Composable
fun AddContactScreen(

    existingContact: Contact? = null,

    onSave: (String, String, String) -> Unit,

    onCancel: () -> Unit
) {

    var name by remember {
        mutableStateOf(existingContact?.name ?: "")
    }

    var phone by remember {
        mutableStateOf(existingContact?.phone ?: "")
    }

    var email by remember {
        mutableStateOf(existingContact?.email ?: "")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
    ) {

        TopBar(

            title = if (existingContact == null)
                "Новий контакт"
            else
                "Редагування"
        )

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Ім'я") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Номер телефону") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(

                onClick = {

                    if (
                        name.isNotBlank() &&
                        phone.isNotBlank()
                    ) {

                        onSave(
                            name,
                            phone,
                            email
                        )
                    }
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF9800)
                )
            ) {

                Text(
                    text = "Зберегти",
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(

                onClick = onCancel,

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Gray
                )
            ) {

                Text(
                    text = "Скасувати",
                    fontSize = 18.sp
                )
            }
        }
    }
}