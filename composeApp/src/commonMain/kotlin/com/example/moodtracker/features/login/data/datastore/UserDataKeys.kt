package com.example.moodtracker.features.login.data.datastore

import androidx.datastore.preferences.core.stringPreferencesKey
object UserDataKeys {
    val ID = stringPreferencesKey("id")
    val NAME = stringPreferencesKey("name")
    val CITY = stringPreferencesKey("city")
    val BIRTH_DATE = stringPreferencesKey("birth_date")

}
