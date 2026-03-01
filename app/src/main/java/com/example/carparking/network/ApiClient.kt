package com.example.carparking.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory

object ApiClient {
    private val retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.201.88:8080") // Android emulator localhost
        .addConverterFactory(ScalarsConverterFactory.create())
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val parkingApi: ParkingApi = retrofit.create(ParkingApi::class.java)
}