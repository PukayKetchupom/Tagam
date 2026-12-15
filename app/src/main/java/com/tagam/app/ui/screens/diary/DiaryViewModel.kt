package com.tagam.app.ui.screens.diary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tagam.app.data.repository.DiaryRepository
import com.tagam.app.domain.calculator.DiaryCalculator
import com.tagam.app.domain.model.DaySummary
import com.tagam.app.domain.model.FoodEntry
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class DiaryViewModel(
    private val diaryRepository: DiaryRepository
) : ViewModel() {

    private val _date = MutableStateFlow(LocalDate.now())

    /** Выбранный день. */
    val date: StateFlow<LocalDate> = _date.asStateFlow()

    /** Итоги выбранного дня. null, пока данные загружаются. */
    val summary: StateFlow<DaySummary?> = _date
        .flatMapLatest { day -> diaryRepository.entriesFor(day) }
        .map { entries -> DiaryCalculator.summarize(entries) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    fun onDateChange(newDate: LocalDate) {
        if (newDate.isAfter(LocalDate.now())) return
        _date.value = newDate
    }

    // ---------- Удаление записи ----------

    private val _entryToDelete = MutableStateFlow<FoodEntry?>(null)

    /** Запись, ожидающая подтверждения удаления. null, если окна нет. */
    val entryToDelete: StateFlow<FoodEntry?> = _entryToDelete.asStateFlow()

    fun onDeleteClick(entry: FoodEntry) {
        _entryToDelete.value = entry
    }

    fun onDeleteDismiss() {
        _entryToDelete.value = null
    }

    fun onDeleteConfirm() {
        val entry = _entryToDelete.value ?: return
        _entryToDelete.value = null
        viewModelScope.launch {
            diaryRepository.deleteEntry(entry.id)
        }
    }
}