package com.tagam.app.domain.model

/** Профиль пользователя. */
data class UserProfile(
    val name: String,
    val age: Int,
    val gender: Gender,
    val heightCm: Double,
    val weightKg: Double,
    val activityLevel: ActivityLevel,
    val goal: Goal
)