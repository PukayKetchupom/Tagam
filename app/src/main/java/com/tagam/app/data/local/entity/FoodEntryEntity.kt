package com.tagam.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.tagam.app.domain.model.MealType
import java.time.LocalDate

@Entity(
    tableName = "food_entries",
    foreignKeys = [
        ForeignKey(
            entity = FoodEntity::class,
            parentColumns = ["id"],
            childColumns = ["foodId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("foodId"), Index("date")]
)
data class FoodEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val foodId: Long,
    val date: LocalDate,
    val amount: Double,        // масса порции в граммах
    val mealType: MealType
)