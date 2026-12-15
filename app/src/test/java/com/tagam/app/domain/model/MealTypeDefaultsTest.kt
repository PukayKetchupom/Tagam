package com.tagam.app.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalTime

class MealTypeDefaultsTest {

    @Test
    fun morning_is_breakfast() {
        assertEquals(MealType.BREAKFAST, defaultMealType(LocalTime.of(5, 0)))
        assertEquals(MealType.BREAKFAST, defaultMealType(LocalTime.of(10, 59)))
    }

    @Test
    fun midday_is_lunch() {
        assertEquals(MealType.LUNCH, defaultMealType(LocalTime.of(11, 0)))
        assertEquals(MealType.LUNCH, defaultMealType(LocalTime.of(15, 59)))
    }

    @Test
    fun evening_is_dinner() {
        assertEquals(MealType.DINNER, defaultMealType(LocalTime.of(16, 0)))
        assertEquals(MealType.DINNER, defaultMealType(LocalTime.of(20, 59)))
    }

    @Test
    fun night_is_snack() {
        assertEquals(MealType.SNACK, defaultMealType(LocalTime.of(21, 0)))
        assertEquals(MealType.SNACK, defaultMealType(LocalTime.of(0, 0)))
        assertEquals(MealType.SNACK, defaultMealType(LocalTime.of(4, 59)))
    }
}