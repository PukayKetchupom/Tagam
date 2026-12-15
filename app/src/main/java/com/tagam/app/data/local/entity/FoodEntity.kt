package com.tagam.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "foods")
data class FoodEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val calories: Double,       // ккал на 100 г
    val protein: Double,        // белки на 100 г
    val fat: Double,            // жиры на 100 г
    val carbohydrates: Double   // углеводы на 100 г
)