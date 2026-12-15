package com.tagam.app.ui

import com.tagam.app.ui.screens.diary.DiaryViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.tagam.app.TagamApplication
import com.tagam.app.ui.screens.catalog.CatalogViewModel

object AppViewModelProvider {

    val Factory = viewModelFactory {
        initializer {
            CatalogViewModel(
                foodRepository = tagamApplication().container.foodRepository,
                diaryRepository = tagamApplication().container.diaryRepository
            )
        }
        initializer {
            DiaryViewModel(tagamApplication().container.diaryRepository)
        }
    }
}

private fun CreationExtras.tagamApplication(): TagamApplication =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TagamApplication