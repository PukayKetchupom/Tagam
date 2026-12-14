package com.tagam.app.domain.model

/** Пищевая ценность: калории (ккал), белки, жиры, углеводы (граммы). */
data class Nutrition(
    val calories: Double,
    val protein: Double,
    val fat: Double,
    val carbohydrates: Double
) {
    operator fun plus(other: Nutrition) = Nutrition(
        calories = calories + other.calories,
        protein = protein + other.protein,
        fat = fat + other.fat,
        carbohydrates = carbohydrates + other.carbohydrates
    )

    companion object {
        val ZERO = Nutrition(0.0, 0.0, 0.0, 0.0)
    }
}