package com.tagam.app.domain.search

import com.tagam.app.domain.model.Food

/** Оставляет продукты, в названии которых есть запрос (без учёта регистра). */
fun List<Food>.filterByName(query: String): List<Food> {
    val text = query.trim()
    if (text.isEmpty()) return this
    return filter { it.name.contains(text, ignoreCase = true) }
}