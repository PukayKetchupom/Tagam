package com.tagam.app.ui.screens.catalog

import com.tagam.app.domain.calculator.NutritionCalculator
import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.MealType
import com.tagam.app.domain.model.Nutrition
import com.tagam.app.domain.model.defaultMealType
import com.tagam.app.domain.validation.GramsInput
import com.tagam.app.domain.validation.parseGrams
import java.time.LocalDate
import java.time.LocalTime

/** Состояние окна «Добавить в дневник». */
data class AddEntryState(
    val food: Food,
    val gramsText: String = "",
    val mealType: MealType = defaultMealType(LocalTime.now()),
    val date: LocalDate = LocalDate.now(),
    val showError: Boolean = false
) {
    /** Результат разбора введённой массы. */
    val input: GramsInput
        get() = parseGrams(gramsText)

    /** Пищевая ценность порции, если масса введена верно, иначе null. */
    val nutrition: Nutrition?
        get() = (input as? GramsInput.Valid)?.let { NutritionCalculator.forPortion(food, it.grams) }
}