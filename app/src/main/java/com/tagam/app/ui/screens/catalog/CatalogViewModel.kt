package com.tagam.app.ui.screens.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tagam.app.data.repository.DiaryRepository
import com.tagam.app.data.repository.FoodRepository
import com.tagam.app.domain.model.Food
import com.tagam.app.domain.model.MealType
import com.tagam.app.domain.search.filterByName
import com.tagam.app.domain.validation.GramsInput
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

class CatalogViewModel(
    foodRepository: FoodRepository,
    private val diaryRepository: DiaryRepository
) : ViewModel() {

    // ---------- Поиск ----------

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    /** Найденные продукты. null, пока данные ещё загружаются. */
    val foods: StateFlow<List<Food>?> = combine(foodRepository.foods, _query) { foods, query ->
        foods.filterByName(query)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
    }

    // ---------- Окно «Добавить в дневник» ----------

    private val _addEntry = MutableStateFlow<AddEntryState?>(null)

    /** Состояние окна. null, если окно закрыто. */
    val addEntry: StateFlow<AddEntryState?> = _addEntry.asStateFlow()

    fun onFoodClick(food: Food) {
        _addEntry.value = AddEntryState(food = food)
    }

    fun onGramsChange(text: String) {
        _addEntry.update { it?.copy(gramsText = text, showError = false) }
    }

    fun onMealTypeChange(mealType: MealType) {
        _addEntry.update { it?.copy(mealType = mealType) }
    }

    fun onDateChange(date: LocalDate) {
        if (date.isAfter(LocalDate.now())) return
        _addEntry.update { it?.copy(date = date) }
    }

    fun onDismissDialog() {
        _addEntry.value = null
    }

    /**
     * Нажата кнопка «Добавить».
     * Возвращает true, если масса введена верно и запись сохраняется,
     * и false, если ввод неверный (тогда в окне покажется ошибка).
     */
    fun onConfirm(): Boolean {
        val state = _addEntry.value ?: return false
        val input = state.input
        if (input !is GramsInput.Valid) {
            _addEntry.value = state.copy(showError = true)
            return false
        }
        _addEntry.value = null
        viewModelScope.launch {
            diaryRepository.addEntry(
                foodId = state.food.id,
                date = state.date,
                grams = input.grams,
                mealType = state.mealType
            )
        }
        return true
    }
}