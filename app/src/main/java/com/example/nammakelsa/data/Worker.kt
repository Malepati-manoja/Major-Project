package com.example.nammakelsa.data

import java.io.Serializable

data class Worker(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val whatsapp: String = "",
    val city: String = "",
    val area: String = "",
    val role: String = "",
    val salary: Int = 0,
    val experience: String = "",
    val description: String = "",
    val profileImageUrl: String = "",
    val available: Boolean = true,
    val rating: Double = 4.5,
    val reviewCount: Int = 0,
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val galleryUrls: List<String> = emptyList()
) : Serializable {
    // Compatibility properties for older UI code
    val workerId: String get() = id
    val phoneNumber: String get() = phone
    val category: String get() = role
    val skill: String get() = role
    val bio: String get() = description
    val location: String get() = if (area.isNotEmpty()) "$area, $city" else city
    val availability: Boolean get() = available
    val hourlyRate: String get() = "₹$salary/day"
    val dailyRate: Int get() = salary
}
