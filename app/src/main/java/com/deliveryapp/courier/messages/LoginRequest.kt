package com.deliveryapp.courier.messages

data class LoginRequest(
    val phoneNumber: String,
    val userType: String,
    val password: String,
    val transportType: String? = null
)
