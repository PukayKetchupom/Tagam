package com.tagam.app.domain.model

import java.time.LocalTime

/** Какой приём пищи предложить по умолчанию в это время суток. */
fun defaultMealType(time: LocalTime): MealType = when (time.hour) {
    in 5..10 -> MealType.BREAKFAST
    in 11..15 -> MealType.LUNCH
    in 16..20 -> MealType.DINNER
    else -> MealType.SNACK
}