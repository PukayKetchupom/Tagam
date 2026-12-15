package com.tagam.app.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.tagam.app.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observe(): Flow<UserEntity?>

    @Upsert
    suspend fun save(user: UserEntity)
}