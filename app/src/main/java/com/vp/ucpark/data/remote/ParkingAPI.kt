package com.vp.ucpark.data.remote

import com.vp.ucpark.data.dto.ParkingSlotDTO
import retrofit2.http.GET

interface ParkingAPI {
    @GET("api/slots")
    suspend fun getSlots(): List<ParkingSlotDTO>
}