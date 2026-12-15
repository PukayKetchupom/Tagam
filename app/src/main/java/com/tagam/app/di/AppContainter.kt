package com.tagam.app.di

import android.content.Context
import com.tagam.app.data.local.TagamDatabase
import com.tagam.app.data.repository.DiaryRepository
import com.tagam.app.data.repository.FoodRepository
import com.tagam.app.data.repository.UserRepository

/** Создаёт базу данных и репозитории. Живёт всё время работы приложения. */
class AppContainer(context: Context) {

    private val database: TagamDatabase = TagamDatabase.create(context)

    val foodRepository = FoodRepository(database.foodDao())
    val diaryRepository = DiaryRepository(database.foodEntryDao())
    val userRepository = UserRepository(database.userDao())
}