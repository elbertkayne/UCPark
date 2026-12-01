package com.vp.ucpark.data.repository
import com.vp.ucpark.data.dto.ParkingSlotDTO
import com.vp.ucpark.model.ParkingSlot

fun ParkingSlotDTO.toModel(): ParkingSlot {
    return ParkingSlot(
        code = code ?: "",
        isOccupied = isOccupied ?: false
    )
}