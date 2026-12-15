package com.tagam.app.data

import android.database.sqlite.SQLiteConstraintException
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.tagam.app.data.local.SeedFoods
import com.tagam.app.data.local.TagamDatabase
import com.tagam.app.data.repository.DiaryRepository
import com.tagam.app.data.repository.FoodRepository
import com.tagam.app.data.repository.UserRepository
import com.tagam.app.domain.model.ActivityLevel
import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.Gender
import com.tagam.app.domain.model.Goal
import com.tagam.app.domain.model.MealType
import com.tagam.app.domain.model.Nutrition
import com.tagam.app.domain.model.UserProfile
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDate

@RunWith(AndroidJUnit4::class)
class TagamDatabaseTest {

    private lateinit var db: TagamDatabase
    private lateinit var foodRepository: FoodRepository
    private lateinit var diaryRepository: DiaryRepository
    private lateinit var userRepository: UserRepository

    private val testFood = Food(
        name = "Тестовый продукт",
        per100g = Nutrition(calories = 150.0, protein = 10.0, fat = 5.0, carbohydrates = 20.0)
    )
    private val day1 = LocalDate.of(2026, 12, 15)
    private val day2 = LocalDate.of(2026, 12, 16)

    @Before
    fun setUp() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        db = Room.inMemoryDatabaseBuilder(context, TagamDatabase::class.java).build()
        foodRepository = FoodRepository(db.foodDao())
        diaryRepository = DiaryRepository(db.foodEntryDao())
        userRepository = UserRepository(db.userDao())
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun seed_fills_empty_database_only_once() {
        runBlocking {
            foodRepository.seedIfEmpty()
            foodRepository.seedIfEmpty()
            val foods = foodRepository.foods.first()
            assertEquals(SeedFoods.items.size, foods.size)
        }
    }

    @Test
    fun added_entry_is_returned_with_food_and_nutrition() {
        runBlocking {
            val foodId = foodRepository.addFood(testFood)
            diaryRepository.addEntry(foodId, day1, 200.0, MealType.LUNCH)

            val entries = diaryRepository.entriesFor(day1).first()
            assertEquals(1, entries.size)
            assertEquals("Тестовый продукт", entries[0].food.name)
            assertEquals(MealType.LUNCH, entries[0].mealType)
            assertEquals(200.0, entries[0].grams, 0.0001)
            assertEquals(300.0, entries[0].nutrition.calories, 0.0001)
        }
    }

    @Test
    fun entries_of_different_days_are_not_mixed() {
        runBlocking {
            val foodId = foodRepository.addFood(testFood)
            diaryRepository.addEntry(foodId, day1, 100.0, MealType.BREAKFAST)
            diaryRepository.addEntry(foodId, day2, 100.0, MealType.DINNER)

            val first = diaryRepository.entriesFor(day1).first()
            val second = diaryRepository.entriesFor(day2).first()
            assertEquals(1, first.size)
            assertEquals(MealType.BREAKFAST, first[0].mealType)
            assertEquals(1, second.size)
            assertEquals(MealType.DINNER, second[0].mealType)
        }
    }

    @Test
    fun deleted_entry_disappears() {
        runBlocking {
            val foodId = foodRepository.addFood(testFood)
            diaryRepository.addEntry(foodId, day1, 100.0, MealType.SNACK)
            val entryId = diaryRepository.entriesFor(day1).first()[0].id

            diaryRepository.deleteEntry(entryId)

            assertTrue(diaryRepository.entriesFor(day1).first().isEmpty())
        }
    }

    @Test
    fun zero_grams_is_rejected() {
        assertThrows(IllegalArgumentException::class.java) {
            runBlocking {
                val foodId = foodRepository.addFood(testFood)
                diaryRepository.addEntry(foodId, day1, 0.0, MealType.LUNCH)
            }
        }
    }

    @Test
    fun entry_with_unknown_food_is_rejected() {
        assertThrows(SQLiteConstraintException::class.java) {
            runBlocking {
                diaryRepository.addEntry(9999L, day1, 100.0, MealType.LUNCH)
            }
        }
    }

    @Test
    fun profile_is_empty_at_start() {
        runBlocking {
            assertNull(userRepository.profile.first())
        }
    }

    @Test
    fun profile_is_saved_and_updated() {
        runBlocking {
            val profile = UserProfile(
                name = "Анна",
                age = 25,
                gender = Gender.FEMALE,
                heightCm = 165.0,
                weightKg = 60.0,
                activityLevel = ActivityLevel.MODERATE,
                goal = Goal.MAINTAIN
            )
            userRepository.saveProfile(profile)
            assertEquals(profile, userRepository.profile.first())

            val updated = profile.copy(weightKg = 58.5)
            userRepository.saveProfile(updated)
            assertEquals(updated, userRepository.profile.first())
        }
    }
}