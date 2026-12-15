package com.tagam.app.domain.validation

/** Максимальная масса одной порции в граммах. */
const val MAX_GRAMS = 5000.0

private val numberPattern = Regex("""\d+([.]\d*)?|[.]\d+""")

/** Результат разбора текста из поля «масса». */
sealed interface GramsInput {
    data class Valid(val grams: Double) : GramsInput
    data object Empty : GramsInput
    data object NotANumber : GramsInput
    data object OutOfRange : GramsInput
}

fun parseGrams(text: String): GramsInput {
    val normalized = text.trim().replace(',', '.')
    if (normalized.isEmpty()) return GramsInput.Empty
    if (!numberPattern.matches(normalized)) return GramsInput.NotANumber

    val value = normalized.toDouble()
    return if (value > 0.0 && value <= MAX_GRAMS) {
        GramsInput.Valid(value)
    } else {
        GramsInput.OutOfRange
    }
}