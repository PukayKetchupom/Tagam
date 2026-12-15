package com.tagam.app.ui.screens.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tagam.app.data.repository.FoodRepository
import com.tagam.app.domain.model.Food
import com.tagam.app.domain.search.filterByName
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class CatalogViewModel(foodRepository: FoodRepository) : ViewModel() {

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
}