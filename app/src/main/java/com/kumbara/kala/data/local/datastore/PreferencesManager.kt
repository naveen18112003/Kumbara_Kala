package com.kumbara.kala.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "kumbara_preferences")

/**
 * Manages app preferences using DataStore.
 * Handles language, first launch, export quality, and API key.
 */
@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val dataStore = context.dataStore

    companion object {
        val KEY_LANGUAGE = stringPreferencesKey("language")
        val KEY_FIRST_LAUNCH = booleanPreferencesKey("first_launch")
        val KEY_ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
        val KEY_EXPORT_QUALITY = intPreferencesKey("export_quality")
        val KEY_GEMINI_API_KEY = stringPreferencesKey("gemini_api_key")
        val KEY_PROFILE_CREATED = booleanPreferencesKey("profile_created")

        const val LANGUAGE_ENGLISH = "en"
        const val LANGUAGE_KANNADA = "kn"
        const val QUALITY_STANDARD = 80
        const val QUALITY_HIGH = 95
        const val QUALITY_MAX = 100
    }

    // Language
    val language: Flow<String> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { it[KEY_LANGUAGE] ?: LANGUAGE_ENGLISH }

    suspend fun setLanguage(language: String) {
        dataStore.edit { it[KEY_LANGUAGE] = language }
    }

    // First launch
    val isFirstLaunch: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { it[KEY_FIRST_LAUNCH] ?: true }

    suspend fun setFirstLaunchComplete() {
        dataStore.edit { it[KEY_FIRST_LAUNCH] = false }
    }

    // Onboarding complete
    val isOnboardingComplete: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { it[KEY_ONBOARDING_COMPLETE] ?: false }

    suspend fun setOnboardingComplete() {
        dataStore.edit { it[KEY_ONBOARDING_COMPLETE] = true }
    }

    // Profile created
    val isProfileCreated: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { it[KEY_PROFILE_CREATED] ?: false }

    suspend fun setProfileCreated() {
        dataStore.edit { it[KEY_PROFILE_CREATED] = true }
    }

    // Export quality
    val exportQuality: Flow<Int> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { it[KEY_EXPORT_QUALITY] ?: QUALITY_HIGH }

    suspend fun setExportQuality(quality: Int) {
        dataStore.edit { it[KEY_EXPORT_QUALITY] = quality.coerceIn(50, 100) }
    }

    // Gemini API Key
    val geminiApiKey: Flow<String> = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { it[KEY_GEMINI_API_KEY] ?: "" }

    suspend fun setGeminiApiKey(key: String) {
        dataStore.edit { it[KEY_GEMINI_API_KEY] = key }
    }

    // Clear all preferences
    suspend fun clearAll() {
        dataStore.edit { it.clear() }
    }
}
