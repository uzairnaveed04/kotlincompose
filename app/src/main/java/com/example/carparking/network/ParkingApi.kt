package com.example.carparking.network

import com.example.carparking.model.EntryRequest
import com.example.carparking.model.ExitRequest
import com.example.carparking.model.ParkingRecord
import com.example.carparking.model.ParkingSlot
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ParkingApi {
    @GET("/parking/slots")
    suspend fun getSlots(): List<ParkingSlot>

    @POST("/parking/entry")
    suspend fun vehicleEntry(@Body request: EntryRequest): String

    @POST("/parking/exit")
    suspend fun vehicleExit(@Body request: ExitRequest): String

    @GET("/parking/history")
    suspend fun getParkingHistory(): List<ParkingRecord>
}