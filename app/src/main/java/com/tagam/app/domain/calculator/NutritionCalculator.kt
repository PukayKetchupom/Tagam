package com.tagam.app.domain.calculator

import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.Nutrition

object NutritionCalculator {

    /**
     * Пищевая ценность порции продукта.
     * Формула: значение на 100 г × масса / 100.
     */
    fun forPortion(food: Food, grams: Double): Nutrition {
        require(grams >= 0) { "Масса не может быть отрицательной" }
        val factor = grams / 100.0
        return Nutrition(
            calories = food.per100g.calories * factor,
            protein = food.per100g.protein * factor,
            fat = food.per100g.fat * factor,
            carbohydrates = food.per100g.carbohydrates * factor
        )
    }

    /** Сумма нескольких порций, например за приём пищи или за день. */
    fun total(portions: List<Nutrition>): Nutrition =
        portions.fold(Nutrition.ZERO) { sum, item -> sum + item }
}