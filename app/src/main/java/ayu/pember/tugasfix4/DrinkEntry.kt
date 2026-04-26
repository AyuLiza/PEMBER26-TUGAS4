package ayu.pember.tugasfix4.model

data class DrinkEntry(
    val id: Int = 0,
    val label: String,
    val jenis: String,
    val jumlahMl: Int,
    val waktu: String,
    val catatan: String
)