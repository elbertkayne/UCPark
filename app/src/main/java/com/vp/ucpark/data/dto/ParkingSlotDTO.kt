package com.vp.ucpark.data.dto

import com.google.gson.annotations.SerializedName

data class ParkingSlotDTO(
    @SerializedName("code") val code: String?,
    @SerializedName("is_occupied") val isOccupied: Boolean?
)