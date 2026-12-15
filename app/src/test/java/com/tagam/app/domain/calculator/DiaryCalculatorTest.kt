package com.tagam.app.domain.calculator

import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.FoodEntry
import com.tagam.app.domain.model.MealType
import com.tagam.app.domain.model.Nutrition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class DiaryCalculatorTest {

    private val delta = 0.0001
    private val day = LocalDate.of(2026, 12, 15)
    private val food = Food(
        id = 1,
        name = "Тест",
        per100g = Nutrition(calories = 100.0, protein = 10.0, fat = 5.0, carbohydrates = 20.0)
    )

    private fun entry(id: Long, grams: Double, meal: MealType) =
        FoodEntry(id = id, food = food, date = day, grams = grams, mealType = meal)

    @Test
    fun empty_day_has_no_meals_and_zero_total() {
        val summary = DiaryCalculator.summarize(emptyList())
        assertTrue(summary.isEmpty)
        assertEquals(Nutrition.ZERO, summary.total)
    }

    @Test
    fun meals_follow_fixed_order_and_skip_empty_ones() {
        val summary = DiaryCalculator.summarize(
            listOf(
                entry(1, 100.0, MealType.DINNER),
                entry(2, 100.0, MealType.BREAKFAST)
            )
        )
        assertEquals(
            listOf(MealType.BREAKFAST, MealType.DINNER),
            summary.meals.map { it.mealType }
        )
    }

    @Test
    fun totals_are_calculated_per_meal_and_per_day() {
        val summary = DiaryCalculator.summarize(
            listOf(
                entry(1, 200.0, MealType.BREAKFAST),
                entry(2, 100.0, MealType.LUNCH),
                entry(3, 50.0, MealType.BREAKFAST)
            )
        )
        val breakfast = summary.meals.first { it.mealType == MealType.BREAKFAST }
        assertEquals(2, breakfast.entries.size)
        assertEquals(250.0, breakfast.total.calories, delta)
        assertEquals(25.0, breakfast.total.protein, delta)

        assertEquals(350.0, summary.total.calories, delta)
        assertEquals(35.0, summary.total.protein, delta)
        assertEquals(17.5, summary.total.fat, delta)
        assertEquals(70.0, summary.total.carbohydrates, delta)
    }
}