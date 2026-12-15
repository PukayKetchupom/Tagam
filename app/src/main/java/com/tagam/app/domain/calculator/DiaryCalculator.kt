package com.tagam.app.domain.calculator

import com.tagam.app.domain.model.DaySummary
import com.tagam.app.domain.model.FoodEntry
import com.tagam.app.domain.model.MealSection
import com.tagam.app.domain.model.MealType

object DiaryCalculator {

    /** Группирует записи дня по приёмам пищи и считает суммы. */
    fun summarize(entries: List<FoodEntry>): DaySummary {
        val meals = MealType.entries.mapNotNull { type ->
            val items = entries.filter { it.mealType == type }
            if (items.isEmpty()) {
                null
            } else {
                MealSection(
                    mealType = type,
                    entries = items,
                    total = NutritionCalculator.total(items.map { it.nutrition })
                )
            }
        }
        return DaySummary(
            total = NutritionCalculator.total(entries.map { it.nutrition }),
            meals = meals
        )
    }
}