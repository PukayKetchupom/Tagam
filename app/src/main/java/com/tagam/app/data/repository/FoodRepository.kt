package com.tagam.app.data.repository

import com.tagam.app.data.local.SeedFoods
import com.tagam.app.data.local.dao.FoodDao
import com.tagam.app.data.mapper.toDomain
import com.tagam.app.data.mapper.toEntity
import com.tagam.app.domain.model.Food
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FoodRepository(private val foodDao: FoodDao) {

    /** Все продукты. Список обновляется сам при изменении базы. */
    val foods: Flow<List<Food>> = foodDao.observeAll()
        .map { list -> list.map { it.toDomain() } }

    suspend fun getFood(id: Long): Food? = foodDao.getById(id)?.toDomain()

    /** Добавляет продукт и возвращает его id. */
    suspend fun addFood(food: Food): Long = foodDao.insert(food.toEntity())

    /** Заполняет базу тестовыми продуктами, если она пуста. */
    suspend fun seedIfEmpty() {
        if (foodDao.count() == 0) {
            foodDao.insertAll(SeedFoods.items)
        }
    }
}