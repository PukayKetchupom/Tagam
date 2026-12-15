package com.tagam.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.tagam.app.domain.model.ActivityLevel
import com.tagam.app.domain.model.Gender
import com.tagam.app.domain.model.Goal

/** Профиль пользователя. В таблице всегда одна строка с id = 1. */
@Entity(tableName = "user_profile")
data class UserEntity(
    @PrimaryKey val id: Long = 1,
    val name: String,
    val age: Int,
    val gender: Gender,
    val heightCm: Double,
    val weightKg: Double,
    val activityLevel: ActivityLevel,
    val goal: Goal
)