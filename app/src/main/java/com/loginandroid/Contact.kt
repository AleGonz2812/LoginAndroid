package com.loginandroid

data class Contact(
    val id: Int,
    val name: String,
    val lastName: String,
    val phone: String,
    val address: String
) {
    fun fullName(): String = "$name $lastName"
}

