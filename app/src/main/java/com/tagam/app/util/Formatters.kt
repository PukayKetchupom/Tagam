package com.tagam.app.util

import java.util.Locale

private val russian: Locale = Locale.forLanguageTag("ru")

/** 29.8 -> "29,8" */
fun Double.formatOneDecimal(): String = String.format(russian, "%.1f", this)

/** 137.0 -> "137" */
fun Double.formatWhole(): String = String.format(russian, "%.0f", this)

/** Масса порции: 150.0 -> "150", 150.5 -> "150,5" */
fun Double.formatAmount(): String =
    if (this % 1.0 == 0.0) formatWhole() else formatOneDecimal()