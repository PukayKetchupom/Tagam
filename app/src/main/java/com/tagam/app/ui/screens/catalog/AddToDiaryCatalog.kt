package com.tagam.app.ui.screens.catalog

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.tagam.app.R
import com.tagam.app.domain.model.MealType
import com.tagam.app.domain.model.Nutrition
import com.tagam.app.domain.validation.GramsInput
import com.tagam.app.domain.validation.MAX_GRAMS
import com.tagam.app.ui.components.DateSwitcher
import com.tagam.app.ui.labelRes
import com.tagam.app.util.formatOneDecimal
import com.tagam.app.util.formatWhole
import java.time.LocalDate

@Composable
fun AddToDiaryDialog(
    state: AddEntryState,
    onGramsChange: (String) -> Unit,
    onMealTypeChange: (MealType) -> Unit,
    onDateChange: (LocalDate) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    val today = remember { LocalDate.now() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = state.food.name) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                DateSwitcher(
                    date = state.date,
                    today = today,
                    onDateChange = onDateChange
                )
                OutlinedTextField(
                    value = state.gramsText,
                    onValueChange = onGramsChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text(text = stringResource(R.string.add_grams_label)) },
                    isError = state.showError,
                    supportingText = {
                        if (state.showError) {
                            Text(text = errorText(state.input))
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                MealTypeChips(
                    selected = state.mealType,
                    onSelected = onMealTypeChange
                )
                NutritionPreview(nutrition = state.nutrition)
            }
        },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text(text = stringResource(R.string.add_confirm))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.cancel))
            }
        }
    )
}

@Composable
private fun MealTypeChips(
    selected: MealType,
    onSelected: (MealType) -> Unit
) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MealType.entries.forEach { type ->
            FilterChip(
                selected = type == selected,
                onClick = { onSelected(type) },
                label = { Text(text = stringResource(type.labelRes())) }
            )
        }
    }
}

@Composable
private fun NutritionPreview(nutrition: Nutrition?) {
    if (nutrition == null) {
        Text(
            text = stringResource(R.string.add_preview_hint),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    } else {
        Column {
            Text(
                text = stringResource(
                    R.string.add_preview_calories,
                    nutrition.calories.formatWhole()
                ),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(
                    R.string.food_macros,
                    nutrition.protein.formatOneDecimal(),
                    nutrition.fat.formatOneDecimal(),
                    nutrition.carbohydrates.formatOneDecimal()
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun errorText(input: GramsInput): String = when (input) {
    GramsInput.Empty -> stringResource(R.string.error_grams_empty)
    GramsInput.NotANumber -> stringResource(R.string.error_grams_not_number)
    GramsInput.OutOfRange -> stringResource(R.string.error_grams_range, MAX_GRAMS.formatWhole())
    is GramsInput.Valid -> ""
}