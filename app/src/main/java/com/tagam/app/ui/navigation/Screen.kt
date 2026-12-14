package com.tagam.app.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector
import com.tagam.app.R

enum class Screen(
    val route: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {
    Home("home", R.string.nav_home, Icons.Filled.Home),
    Diary("diary", R.string.nav_diary, Icons.Filled.DateRange),
    Catalog("catalog", R.string.nav_catalog, Icons.Filled.Search),
    // Временная иконка.
    Stats("stats", R.string.nav_stats, Icons.Filled.Info),
    Profile("profile", R.string.nav_profile, Icons.Filled.Person)
}