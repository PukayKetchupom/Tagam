package com.tagam.app.domain.model

enum class Gender {
    MALE,
    FEMALE
}

enum class ActivityLevel {
    SEDENTARY,   // сидячий образ жизни
    LIGHT,       // лёгкая активность
    MODERATE,    // умеренная активность
    HIGH,        // высокая активность
    VERY_HIGH    // очень высокая активность
}

enum class Goal {
    LOSE_WEIGHT, // снижение массы тела
    MAINTAIN,    // поддержание массы тела
    GAIN_WEIGHT  // набор массы тела
}