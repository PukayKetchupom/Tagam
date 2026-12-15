package com.tagam.app.domain.model

import com.tagam.app.domain.calculator.NutritionCalculator
import java.time.LocalDate

/** Запись дневника: какой продукт, в каком количестве, когда и в какой приём пищи. */
data class FoodEntry(
    val id: Long = 0,
    val food: Food,
    val date: LocalDate,
    val grams: Double,
    val mealType: MealType
) {
    /** Пищевая ценность этой порции. */
    val nutrition: Nutrition
        get() = NutritionCalculator.forPortion(food, grams)
}