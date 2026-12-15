package com.tagam.app.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class FoodEntryWithFood(
    @Embedded val entry: FoodEntryEntity,
    @Relation(
        parentColumn = "foodId",
        entityColumn = "id"
    )
    val food: FoodEntity
)