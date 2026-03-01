package com.example.carparking.model

data class ParkingRecord(
    val id: Int,
    val carNumber: String,
    val driverName: String,
    val entryTime: String,
    val exitTime: String?,
    val slot: ParkingSlot
)