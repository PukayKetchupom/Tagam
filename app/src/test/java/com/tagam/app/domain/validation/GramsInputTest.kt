package com.tagam.app.domain.validation

import org.junit.Assert.assertEquals
import org.junit.Test

class GramsInputTest {

    @Test
    fun whole_number_is_valid() {
        assertEquals(GramsInput.Valid(150.0), parseGrams("150"))
    }

    @Test
    fun comma_and_dot_are_both_accepted() {
        assertEquals(GramsInput.Valid(150.5), parseGrams("150,5"))
        assertEquals(GramsInput.Valid(150.5), parseGrams("150.5"))
    }

    @Test
    fun surrounding_spaces_are_ignored() {
        assertEquals(GramsInput.Valid(200.0), parseGrams("  200  "))
    }

    @Test
    fun blank_text_is_empty() {
        assertEquals(GramsInput.Empty, parseGrams(""))
        assertEquals(GramsInput.Empty, parseGrams("   "))
    }

    @Test
    fun not_a_number_is_detected() {
        listOf("abc", "12abc", "-5", "1e3", "NaN", "Infinity", "1,2,3").forEach { text ->
            assertEquals("Для \"$text\"", GramsInput.NotANumber, parseGrams(text))
        }
    }

    @Test
    fun zero_is_out_of_range() {
        assertEquals(GramsInput.OutOfRange, parseGrams("0"))
        assertEquals(GramsInput.OutOfRange, parseGrams("0,0"))
    }

    @Test
    fun upper_bound_is_inclusive() {
        assertEquals(GramsInput.Valid(5000.0), parseGrams("5000"))
        assertEquals(GramsInput.OutOfRange, parseGrams("5000,1"))
        assertEquals(GramsInput.OutOfRange, parseGrams("100000"))
    }
}