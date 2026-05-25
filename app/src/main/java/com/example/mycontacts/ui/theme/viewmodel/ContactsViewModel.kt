package com.example.mycontacts.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mycontacts.data.Contact

class ContactsViewModel : ViewModel() {

    private val _contacts = mutableStateListOf(

        Contact(
            1,
            "Анна Коваль",
            "+380991112233",
            "anna@gmail.com"
        ),

        Contact(
            2,
            "Максим Іванов",
            "+380671234567",
            "max@gmail.com"
        ),

        Contact(
            3,
            "Олена Петренко",
            "+380501112244",
            "olena@gmail.com"
        ),

        Contact(
            4,
            "Ігор Бондар",
            "+380931234567",
            "igor@gmail.com"
        ),

        Contact(
            5,
            "Марія Шевченко",
            "+380661112233",
            "maria@gmail.com"
        )
    )

    val contacts: List<Contact> = _contacts

    fun addContact(
        name: String,
        phone: String,
        email: String
    ) {

        val newId = (_contacts.maxOfOrNull { it.id } ?: 0) + 1

        _contacts.add(
            Contact(
                id = newId,
                name = name,
                phone = phone,
                email = email
            )
        )
    }

    fun deleteContact(id: Int) {
        _contacts.removeIf { it.id == id }
    }

    fun getContactById(id: Int): Contact? {
        return _contacts.find { it.id == id }
    }

    fun updateContact(
        id: Int,
        name: String,
        phone: String,
        email: String
    ) {

        val contact = getContactById(id)

        contact?.let {
            it.name = name
            it.phone = phone
            it.email = email
        }
    }
}