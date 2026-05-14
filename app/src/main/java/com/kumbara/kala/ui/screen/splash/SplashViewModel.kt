package com.kumbara.kala.ui.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.datastore.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SplashUiState(
    val isLoading: Boolean = true,
    val destination: SplashDestination = SplashDestination.LOADING
)

enum class SplashDestination { LOADING, LANGUAGE, ONBOARDING, HOME }

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init { checkDestination() }

    private fun checkDestination() {
        viewModelScope.launch {
            try {
                val isFirstLaunch = preferencesManager.isFirstLaunch.first()
                val isOnboardingComplete = preferencesManager.isOnboardingComplete.first()
                val isProfileCreated = preferencesManager.isProfileCreated.first()

                val destination = when {
                    isFirstLaunch -> SplashDestination.LANGUAGE
                    !isOnboardingComplete || !isProfileCreated -> SplashDestination.ONBOARDING
                    else -> SplashDestination.HOME
                }

                _uiState.value = SplashUiState(isLoading = false, destination = destination)
            } catch (e: Exception) {
                _uiState.value = SplashUiState(isLoading = false, destination = SplashDestination.LANGUAGE)
            }
        }
    }
}
