package com.tagam.app.ui

import androidx.annotation.StringRes
import com.tagam.app.R
import com.tagam.app.domain.model.MealType

/** Название приёма пищи на русском. */
@StringRes
fun MealType.labelRes(): Int = when (this) {
    MealType.BREAKFAST -> R.string.meal_breakfast
    MealType.LUNCH -> R.string.meal_lunch
    MealType.DINNER -> R.string.meal_dinner
    MealType.SNACK -> R.string.meal_snack
}