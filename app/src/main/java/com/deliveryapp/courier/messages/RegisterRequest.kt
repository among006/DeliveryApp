package com.deliveryapp.courier.messages

data class RegisterRequest(
    val name: String,
    val phoneNumber: String,
    val userType: String,
    val password: String,
    val transportNumber: String?,
    val transportType: String?
)
