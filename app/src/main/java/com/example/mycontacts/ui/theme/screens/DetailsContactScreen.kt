package com.example.mycontacts.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycontacts.data.Contact

@Composable
fun DetailsContactScreen(
    contact: Contact?,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {

    if (contact == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
    ) {

        TopBar(title = "Деталі контакту")

        Column(

            modifier = Modifier
                .padding(18.dp)
                .fillMaxWidth(),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(

                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth(),

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "👤",
                        fontSize = 70.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = contact.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = contact.phone,
                        fontSize = 20.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = contact.email,
                        fontSize = 18.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(

                onClick = onEdit,

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF9800)
                )
            ) {

                Text("Редагувати")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(

                onClick = onDelete,

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {

                Text("Видалити")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("⬅ Назад")
            }
        }
    }
}