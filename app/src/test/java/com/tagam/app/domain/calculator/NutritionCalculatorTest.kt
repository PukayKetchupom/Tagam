package com.tagam.app.domain.calculator

import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.Nutrition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class NutritionCalculatorTest {

    private val delta = 0.0001

    private val food = Food(
        name = "Тестовый продукт",
        per100g = Nutrition(calories = 150.0, protein = 10.0, fat = 5.0, carbohydrates = 20.0)
    )

    @Test
    fun portion_of_200g_doubles_values() {
        val result = NutritionCalculator.forPortion(food, 200.0)
        assertEquals(300.0, result.calories, delta)
        assertEquals(20.0, result.protein, delta)
        assertEquals(10.0, result.fat, delta)
        assertEquals(40.0, result.carbohydrates, delta)
    }

    @Test
    fun portion_of_50g_halves_values() {
        val result = NutritionCalculator.forPortion(food, 50.0)
        assertEquals(75.0, result.calories, delta)
    }

    @Test
    fun zero_grams_gives_zero() {
        val result = NutritionCalculator.forPortion(food, 0.0)
        assertEquals(Nutrition.ZERO, result)
    }

    @Test
    fun negative_grams_is_rejected() {
        assertThrows(IllegalArgumentException::class.java) {
            NutritionCalculator.forPortion(food, -10.0)
        }
    }

    @Test
    fun total_sums_all_portions() {
        val a = NutritionCalculator.forPortion(food, 100.0)
        val b = NutritionCalculator.forPortion(food, 200.0)
        val result = NutritionCalculator.total(listOf(a, b))
        assertEquals(450.0, result.calories, delta)
        assertEquals(30.0, result.protein, delta)
    }

    @Test
    fun total_of_empty_list_is_zero() {
        assertEquals(Nutrition.ZERO, NutritionCalculator.total(emptyList()))
    }
}