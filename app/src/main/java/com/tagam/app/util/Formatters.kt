package com.tagam.app.util

import java.util.Locale

private val russian: Locale = Locale.forLanguageTag("ru")

/** 29.8 -> "29,8" */
fun Double.formatOneDecimal(): String = String.format(russian, "%.1f", this)

/** 137.0 -> "137" */
fun Double.formatWhole(): String = String.format(russian, "%.0f", this)