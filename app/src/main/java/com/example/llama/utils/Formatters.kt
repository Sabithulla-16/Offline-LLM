package com.example.llama.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.toSizeLabel(): String {
    if (this <= 0L) return "0 B"
    val units = listOf("B", "KB", "MB", "GB", "TB")
    var value = this.toDouble()
    var unitIndex = 0
    while (value >= 1024.0 && unitIndex < units.lastIndex) {
        value /= 1024.0
        unitIndex++
    }
    return String.format(Locale.getDefault(), if (unitIndex == 0) "%.0f %s" else "%.1f %s", value, units[unitIndex])
}

fun Long.toTimeLabel(): String {
    val format = SimpleDateFormat("h:mm a", Locale.getDefault())
    return format.format(Date(this))
}
