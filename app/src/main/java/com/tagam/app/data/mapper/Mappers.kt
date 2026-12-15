package com.tagam.app.data.mapper

import com.tagam.app.data.local.entity.FoodEntity
import com.tagam.app.data.local.entity.FoodEntryWithFood
import com.tagam.app.data.local.entity.UserEntity
import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.FoodEntry
import com.tagam.app.domain.model.Nutrition
import com.tagam.app.domain.model.UserProfile

// ---------- Продукты ----------

fun FoodEntity.toDomain(): Food = Food(
    id = id,
    name = name,
    per100g = Nutrition(
        calories = calories,
        protein = protein,
        fat = fat,
        carbohydrates = carbohydrates
    )
)

fun Food.toEntity(): FoodEntity = FoodEntity(
    id = id,
    name = name,
    calories = per100g.calories,
    protein = per100g.protein,
    fat = per100g.fat,
    carbohydrates = per100g.carbohydrates
)

// ---------- Дневник ----------

fun FoodEntryWithFood.toDomain(): FoodEntry = FoodEntry(
    id = entry.id,
    food = food.toDomain(),
    date = entry.date,
    grams = entry.amount,
    mealType = entry.mealType
)

// ---------- Профиль ----------

fun UserEntity.toDomain(): UserProfile = UserProfile(
    name = name,
    age = age,
    gender = gender,
    heightCm = heightCm,
    weightKg = weightKg,
    activityLevel = activityLevel,
    goal = goal
)

fun UserProfile.toEntity(): UserEntity = UserEntity(
    name = name,
    age = age,
    gender = gender,
    heightCm = heightCm,
    weightKg = weightKg,
    activityLevel = activityLevel,
    goal = goal
)