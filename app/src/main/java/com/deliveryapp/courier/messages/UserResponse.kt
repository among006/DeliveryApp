package com.deliveryapp.courier.messages

data class UserResponse(
    val id: Int?,
    val name: String?,
    val phoneNumber: String?,
    val transportType: String?,
    val transportNumber: String?,
    val courierLatitude: Double?,
    val courierLongitude: Double?,
    val courierStatus: String?,
    val courierBalance: Double?,
    val password: String?, // сервер может вернуть хеш
    val orders: List<Any>?)
