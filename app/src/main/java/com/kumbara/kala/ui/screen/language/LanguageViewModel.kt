package com.kumbara.kala.ui.screen.language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.datastore.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _selectedLanguage = MutableStateFlow("en")
    val selectedLanguage: StateFlow<String> = _selectedLanguage.asStateFlow()

    private val _isLanguageSet = MutableStateFlow(false)
    val isLanguageSet: StateFlow<Boolean> = _isLanguageSet.asStateFlow()

    init {
        viewModelScope.launch {
            preferencesManager.language.collect { _selectedLanguage.value = it }
        }
    }

    fun selectLanguage(language: String) {
        _selectedLanguage.value = language
    }

    fun confirmLanguage() {
        viewModelScope.launch {
            preferencesManager.setLanguage(_selectedLanguage.value)
            preferencesManager.setFirstLaunchComplete()
            _isLanguageSet.value = true
        }
    }
}
