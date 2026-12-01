package com.vp.ucpark.data.repository

import com.vp.ucpark.data.remote.ParkingAPI
import com.vp.ucpark.model.ParkingLayout
import com.vp.ucpark.model.ParkingSlot
import com.vp.ucpark.util.ApiResult
import com.vp.ucpark.util.safeCall
import kotlinx.coroutines.delay

class ParkingRepository(
    private val api: ParkingAPI,
    private val useDummyData: Boolean
) {
    suspend fun getSlots(): ApiResult<List<ParkingSlot>> {
        if (useDummyData) {
            delay(500) // loading
            return ApiResult.Success(createDummySlots())
        }
        return safeCall { api.getSlots().map { it.toModel() } }
    }
    private fun createDummySlots(): List<ParkingSlot> {
        val emptyCodes = setOf(
            "A03", "A10", "A17", "A24", "B06", "B13", "B20",
            "C02", "C09", "C16", "C23", "D05", "D12", "D19",
            "E01", "E08", "E15", "E22", "F04", "F11", "F18", "F25",
            "G07", "G14", "G21", "H03", "H10", "H17", "H24",
            "I06", "I13", "J03", "J10", "J17", "K07", "K14",
            "L04", "L11", "N06", "O06"
        )
        val result = mutableListOf<ParkingSlot>()
        for (group in ParkingLayout.groups) {
            for (number in 1..group.total) {
                val code = ParkingLayout.codeOf(group.letter, number)
                result.add(ParkingSlot(code, isOccupied = code !in emptyCodes))
            }
        }
        return result
    }
}
