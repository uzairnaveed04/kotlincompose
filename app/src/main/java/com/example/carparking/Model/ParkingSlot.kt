package com.example.carparking.model

data class ParkingSlot(
    val id: Int,
    val status: String // "AVAILABLE" / "OCCUPIED"
)