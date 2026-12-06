package com.vp.ucpark.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Sumber data parkir. Sekarang masih DUMMY (in-memory).
 * Nanti cukup ganti isi class ini dengan Firebase / Retrofit,
 * layar tidak perlu diubah.
 */
object ParkingRepository {

    private val _area = MutableStateFlow(buildDummyArea())
    val area: StateFlow<ParkingArea> = _area.asStateFlow()

    /** Dipakai satpam / denah (punya Sean): ubah hijau <-> merah */
    fun toggleSlot(slotId: Int) {
        val current = _area.value
        _area.value = current.copy(
            sectors = current.sectors.map { sector ->
                sector.copy(slots = sector.slots.map {
                    if (it.id == slotId) it.copy(occupied = !it.occupied) else it
                })
            },
            lastUpdated = System.currentTimeMillis()
        )
    }

    // ---------- data dummy sesuai Figma ----------
    private fun buildDummyArea(): ParkingArea {
        // id, nama, huruf, total slot, jumlah terisi
        val defs = listOf(
            listOf("utara", "Utara", "ABCDEFGH", 200, 171),
            listOf("samping", "Samping lapangan", "IJKLM", 68, 44),
            listOf("depan", "Depan Lapangan", "NO", 16, 14)
        )
        var nextId = 1
        val sectors = defs.map { d ->
            val id = d[0] as String
            val letters = d[2] as String
            val total = d[3] as Int
            val occupied = d[4] as Int
            val slots = (0 until total).map { i ->
                val letter = letters[i % letters.length]
                val number = i / letters.length + 1
                ParkingSlot(
                    id = nextId++,
                    sectorId = id,
                    code = "$letter-${number.toString().padStart(2, '0')}",
                    occupied = i < occupied
                )
            }
            Sector(id, d[1] as String, "${letters.first()}-${letters.last()}", slots)
        }
        return ParkingArea(
            id = "lapangan_basket",
            name = "UC Parkiran Lapangan Basket",
            shortName = "Lapangan Basket",
            badge = "LB",
            sectors = sectors,
            lastUpdated = System.currentTimeMillis()
        )
    }
}