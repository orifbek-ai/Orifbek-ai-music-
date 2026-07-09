package com.orifbek.aimusicgenerator.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "music_preferences")

class MusicPreferences(private val context: Context) {

    companion object {
        val LAST_PROMPT = stringPreferencesKey("last_prompt")
        val LAST_MUSIC_FILE = stringPreferencesKey("last_music_file")
        val TOTAL_GENERATED = longPreferencesKey("total_generated")
    }

    fun getLastPrompt(): Flow<String> = context.dataStore.data.map { preferences ->
        preferences[LAST_PROMPT] ?: ""
    }

    fun getLastMusicFile(): Flow<String> = context.dataStore.data.map { preferences ->
        preferences[LAST_MUSIC_FILE] ?: ""
    }

    fun getTotalGenerated(): Flow<Long> = context.dataStore.data.map { preferences ->
        preferences[TOTAL_GENERATED] ?: 0L
    }

    suspend fun saveLastGenerated(prompt: String, musicFile: String) {
        context.dataStore.edit { preferences ->
            preferences[LAST_PROMPT] = prompt
            preferences[LAST_MUSIC_FILE] = musicFile
            preferences[TOTAL_GENERATED] = (preferences[TOTAL_GENERATED] ?: 0L) + 1
        }
    }
}
