package com.example.kt03_2241

data class TheLuot(
    val maThe_2241: String,
    val hoTen_2241: String,
    val soLuot_2241: Int,
    val tenVietTat_2241: String,
    val nhomPhanLoai_2241: String
)
fun String.chuanHoaTen_2241(): String = trim()

fun String.vietTatTen_2241(): String =
    trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        .map { it.first().uppercaseChar() }.joinToString("")

object QuyTacThe_2241 {
    fun taoMaThe_2241(soThuTu: Int): String = "T$soThuTu"
    fun phanLoai_2241(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Ít lượt"
        in 4..6 -> "Vừa lượt"
        in 7..9 -> "Nhiều lượt"
        else -> "Không hợp lệ"
    }
}