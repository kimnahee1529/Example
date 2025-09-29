package com.todaylab.example.local.datastore

import androidx.datastore.preferences.core.stringPreferencesKey

internal object BirthDateKeys {
    val YEAR = stringPreferencesKey("birth_year")
    val MONTH = stringPreferencesKey("birth_month")
    val DAY = stringPreferencesKey("birth_day")
}
