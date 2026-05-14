package com.kumbara.kala.ui.screen.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.datastore.PreferencesManager
import com.kumbara.kala.data.local.file.FileStorageManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val language: String = "en",
    val exportQuality: Int = 95,
    val storageUsed: String = "Calculating...",
    val apiKey: String = "",
    val cacheCleared: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager,
    private val fileStorageManager: FileStorageManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch { preferencesManager.language.collect { lang -> _uiState.update { it.copy(language = lang) } } }
        viewModelScope.launch { preferencesManager.exportQuality.collect { q -> _uiState.update { it.copy(exportQuality = q) } } }
        viewModelScope.launch { preferencesManager.geminiApiKey.collect { k -> _uiState.update { it.copy(apiKey = k) } } }
        viewModelScope.launch {
            val bytes = fileStorageManager.getStorageUsed()
            val mb = bytes / (1024.0 * 1024.0)
            _uiState.update { it.copy(storageUsed = "${"%.1f".format(mb)} MB") }
        }
    }

    fun setLanguage(lang: String) { viewModelScope.launch { preferencesManager.setLanguage(lang) } }
    fun setExportQuality(quality: Int) { viewModelScope.launch { preferencesManager.setExportQuality(quality) } }
    fun setApiKey(key: String) { viewModelScope.launch { preferencesManager.setGeminiApiKey(key) } }

    fun clearCache() {
        viewModelScope.launch {
            fileStorageManager.clearCache()
            val bytes = fileStorageManager.getStorageUsed()
            val mb = bytes / (1024.0 * 1024.0)
            _uiState.update { it.copy(storageUsed = "${"%.1f".format(mb)} MB", cacheCleared = true) }
        }
    }
}
