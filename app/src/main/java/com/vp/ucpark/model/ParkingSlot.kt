package com.vp.ucpark.model

data class ParkingSlot(
    val code: String,
    val isOccupied: Boolean
)
data class SlotGroup(
    val letter: String,
    val total: Int,
    val label: String = "$letter / $total"
)

object ParkingLayout {
    val groups = listOf(
        SlotGroup("A", 25),
        SlotGroup("B", 25),
        SlotGroup("C", 25),
        SlotGroup("D", 25),
        SlotGroup("E", 25),
        SlotGroup("F", 25),
        SlotGroup("G", 25),
        SlotGroup("H", 25),
        SlotGroup("I", 17),
        SlotGroup("J", 17),
        SlotGroup("K", 17),
        SlotGroup("L", 11),
        SlotGroup("M", 6, "M / 6"),
        SlotGroup("N", 8, "N / 08"),
        SlotGroup("O", 8, "O / 08")
    )

    val totalSlots: Int = groups.sumOf { it.total }

    fun group(letter: String): SlotGroup = groups.first { it.letter == letter }
    fun codeOf(letter: String, number: Int): String =
        letter + number.toString().padStart(2, '0')
}
