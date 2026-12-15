package com.tagam.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.tagam.app.data.local.entity.FoodEntryEntity
import com.tagam.app.data.local.entity.FoodEntryWithFood
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface FoodEntryDao {

    /** Записи дневника за выбранный день вместе с продуктами. */
    @Transaction
    @Query("SELECT * FROM food_entries WHERE date = :date ORDER BY id")
    fun observeByDate(date: LocalDate): Flow<List<FoodEntryWithFood>>

    @Insert
    suspend fun insert(entry: FoodEntryEntity): Long

    @Query("DELETE FROM food_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}