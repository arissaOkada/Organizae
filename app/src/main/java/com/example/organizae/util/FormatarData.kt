package com.example.organizae.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

fun formatarData(dataMillis: Long?): String {
    if (dataMillis == null) return "Sem data"

    val formato = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))
    formato.timeZone = TimeZone.getTimeZone("UTC")

    return formato.format(Date(dataMillis))
}
