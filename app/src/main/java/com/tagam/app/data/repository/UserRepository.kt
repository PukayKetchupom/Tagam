package com.tagam.app.data.repository

import com.tagam.app.data.local.dao.UserDao
import com.tagam.app.data.mapper.toDomain
import com.tagam.app.data.mapper.toEntity
import com.tagam.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepository(private val userDao: UserDao) {

    /** Профиль пользователя или null, если он ещё не создан. */
    val profile: Flow<UserProfile?> = userDao.observe()
        .map { it?.toDomain() }

    suspend fun saveProfile(profile: UserProfile) = userDao.save(profile.toEntity())
}