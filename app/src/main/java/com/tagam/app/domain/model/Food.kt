package com.tagam.app.domain.model

/** Продукт. Все значения указаны на 100 граммов. */
data class Food(
    val id: Long = 0,
    val name: String,
    val per100g: Nutrition
)