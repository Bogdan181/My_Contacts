package com.example.mycontacts.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycontacts.data.Contact

@Composable
fun ContactsListScreen(
    contacts: List<Contact>,
    onAddClick: () -> Unit,
    onContactClick: (Int) -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
    ) {

        Column {

            TopBar(title = "Мої контакти")

            LazyColumn(
                modifier = Modifier.padding(12.dp)
            ) {

                items(contacts) { contact ->

                    ContactItem(

                        contact = contact,

                        onClick = {
                            onContactClick(contact.id)
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }

        FloatingActionButton(

            onClick = onAddClick,

            containerColor = Color(0xFFFF9800),

            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)

        ) {

            Text(
                text = "+",
                fontSize = 28.sp
            )
        }
    }
}

@Composable
fun ContactItem(
    contact: Contact,
    onClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(Color(0xFFFF9800))
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {

                Text(
                    text = contact.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

                Text(
                    text = contact.phone,
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun TopBar(title: String) {

    Box(

        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFF9800))
            .padding(18.dp),

        contentAlignment = Alignment.Center
    ) {

        Text(
            text = title,
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}