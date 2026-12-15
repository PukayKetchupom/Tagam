package com.tagam.app.domain.model

/** Один приём пищи за день: его записи и суммарная пищевая ценность. */
data class MealSection(
    val mealType: MealType,
    val entries: List<FoodEntry>,
    val total: Nutrition
)

/** Итоги дня: общая пищевая ценность и разбивка по приёмам пищи. */
data class DaySummary(
    val total: Nutrition,
    val meals: List<MealSection>
) {
    val isEmpty: Boolean
        get() = meals.isEmpty()
}