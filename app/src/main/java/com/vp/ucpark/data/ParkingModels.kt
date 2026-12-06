package com.vp.ucpark.data

data class ParkingSlot(
    val id: Int,
    val sectorId: String,
    val code: String,        // contoh: "A-01"
    val occupied: Boolean    // false = hijau (kosong), true = merah (ada mobil)
)

data class Sector(
    val id: String,
    val name: String,        // "Utara"
    val range: String,       // "A-H"
    val slots: List<ParkingSlot>
) {
    val total get() = slots.size
    val occupied get() = slots.count { it.occupied }
    val available get() = total - occupied
}

data class ParkingArea(
    val id: String,
    val name: String,        // "UC Parkiran Lapangan Basket"
    val shortName: String,   // "Lapangan Basket"
    val badge: String,       // "LB"
    val sectors: List<Sector>,
    val lastUpdated: Long
) {
    val total get() = sectors.sumOf { it.total }
    val occupied get() = sectors.sumOf { it.occupied }
    val available get() = total - occupied
}