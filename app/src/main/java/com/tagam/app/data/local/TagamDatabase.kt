package com.tagam.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.tagam.app.data.local.dao.FoodDao
import com.tagam.app.data.local.dao.FoodEntryDao
import com.tagam.app.data.local.dao.UserDao
import com.tagam.app.data.local.entity.FoodEntity
import com.tagam.app.data.local.entity.FoodEntryEntity
import com.tagam.app.data.local.entity.UserEntity

@Database(
    entities = [FoodEntity::class, FoodEntryEntity::class, UserEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TagamDatabase : RoomDatabase() {

    abstract fun foodDao(): FoodDao
    abstract fun foodEntryDao(): FoodEntryDao
    abstract fun userDao(): UserDao

    companion object {
        private const val DATABASE_NAME = "tagam.db"

        fun create(context: Context): TagamDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                TagamDatabase::class.java,
                DATABASE_NAME
            ).build()
    }
}