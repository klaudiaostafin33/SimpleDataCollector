package com.example.simpledatacollector.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "history")

class DataStoreManager(private val context: Context) {

    private val HISTORY_KEY = stringPreferencesKey("history")

    val historyFlow: Flow<String> = context.dataStore.data
        .map { preferences: Preferences ->
            preferences[HISTORY_KEY] ?: ""
        }

    suspend fun save(text: String) {
        context.dataStore.edit { preferences ->
            preferences[HISTORY_KEY] = text
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
