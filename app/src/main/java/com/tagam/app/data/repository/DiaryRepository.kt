package com.tagam.app.data.repository

import com.tagam.app.data.local.dao.FoodEntryDao
import com.tagam.app.data.local.entity.FoodEntryEntity
import com.tagam.app.data.mapper.toDomain
import com.tagam.app.domain.model.FoodEntry
import com.tagam.app.domain.model.MealType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class DiaryRepository(private val foodEntryDao: FoodEntryDao) {

    /** Записи дневника за выбранный день. */
    fun entriesFor(date: LocalDate): Flow<List<FoodEntry>> =
        foodEntryDao.observeByDate(date)
            .map { list -> list.map { it.toDomain() } }

    suspend fun addEntry(
        foodId: Long,
        date: LocalDate,
        grams: Double,
        mealType: MealType
    ) {
        require(grams > 0) { "Масса должна быть больше нуля" }
        foodEntryDao.insert(
            FoodEntryEntity(
                foodId = foodId,
                date = date,
                amount = grams,
                mealType = mealType
            )
        )
    }

    suspend fun deleteEntry(id: Long) = foodEntryDao.deleteById(id)
}