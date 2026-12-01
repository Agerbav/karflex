package com.example.karflex.utils

import com.example.karflex.R
import java.text.NumberFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object Utils {

    const val DB_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss"

    fun formatRupiah(price: Int): String {
        val format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
        format.maximumFractionDigits = 0
        return format.format(price)
    }

    fun now(): String {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(DB_DATE_FORMAT, Locale.US))
    }

    fun parseDate(date: String): LocalDateTime {
        return LocalDateTime.parse(date, DateTimeFormatter.ofPattern(DB_DATE_FORMAT, Locale.US))
    }

    fun displayDate(date: String): String {
        return try {
            parseDate(date).format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.US))
        } catch (e: Exception) {
            date
        }
    }

    fun getVehicleImage(modelName: String): Int {
        val name = modelName.lowercase()
        return when {
            name.contains("vario") -> R.drawable.honda
            name.contains("nmax") -> R.drawable.yamaha
            name.contains("avanza") -> R.drawable.avanza
            name.contains("brio") -> R.drawable.brio
            else -> R.drawable.ic_vehicle
        }
    }
}
