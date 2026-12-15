package com.tagam.app.domain.search

import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.Nutrition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FoodSearchTest {

    private val foods = listOf(
        Food(id = 1, name = "Куриная грудка (варёная)", per100g = Nutrition.ZERO),
        Food(id = 2, name = "Яблоко", per100g = Nutrition.ZERO),
        Food(id = 3, name = "Яйцо куриное", per100g = Nutrition.ZERO)
    )

    @Test
    fun blank_query_returns_all() {
        assertEquals(3, foods.filterByName("").size)
        assertEquals(3, foods.filterByName("   ").size)
    }

    @Test
    fun search_ignores_case() {
        assertEquals(2, foods.filterByName("кури").size)
        assertEquals(2, foods.filterByName("КУРИ").size)
    }

    @Test
    fun search_trims_spaces() {
        val result = foods.filterByName("  ябло  ")
        assertEquals(1, result.size)
        assertEquals("Яблоко", result[0].name)
    }

    @Test
    fun no_match_returns_empty() {
        assertTrue(foods.filterByName("xyz").isEmpty())
    }
}