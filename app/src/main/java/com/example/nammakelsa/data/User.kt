package com.example.nammakelsa.data

import java.io.Serializable

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val mobile: String = "",
    val location: String = "",
    val userType: String = "" // "WORKER" or "CUSTOMER"
) : Serializable
