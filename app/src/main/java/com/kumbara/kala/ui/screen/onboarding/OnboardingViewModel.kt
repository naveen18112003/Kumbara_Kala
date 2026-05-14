package com.kumbara.kala.ui.screen.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.datastore.PreferencesManager
import com.kumbara.kala.domain.model.Artisan
import com.kumbara.kala.domain.repository.ArtisanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingUiState(
    val name: String = "",
    val village: String = "",
    val experience: String = "",
    val phoneNumber: String = "",
    val heritageStory: String = "",
    val nameError: String? = null,
    val villageError: String? = null,
    val phoneError: String? = null,
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val artisanRepository: ArtisanRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    init { loadExistingProfile() }

    private fun loadExistingProfile() {
        viewModelScope.launch {
            artisanRepository.getArtisanOnce()?.let { artisan ->
                _uiState.update {
                    it.copy(
                        name = artisan.name,
                        village = artisan.village,
                        experience = artisan.yearsOfExperience.toString(),
                        phoneNumber = artisan.phoneNumber,
                        heritageStory = artisan.heritageStory
                    )
                }
            }
        }
    }

    fun updateName(value: String) { _uiState.update { it.copy(name = value.take(100), nameError = null) } }
    fun updateVillage(value: String) { _uiState.update { it.copy(village = value.take(100), villageError = null) } }
    fun updateExperience(value: String) { _uiState.update { it.copy(experience = value.filter { c -> c.isDigit() }.take(3)) } }
    fun updatePhoneNumber(value: String) { _uiState.update { it.copy(phoneNumber = value.filter { c -> c.isDigit() || c == '+' }.take(15), phoneError = null) } }
    fun updateHeritageStory(value: String) { _uiState.update { it.copy(heritageStory = value.take(500)) } }

    fun saveProfile() {
        val state = _uiState.value
        var hasError = false

        if (state.name.isBlank()) {
            _uiState.update { it.copy(nameError = "Name is required") }
            hasError = true
        }
        if (state.village.isBlank()) {
            _uiState.update { it.copy(villageError = "Village is required") }
            hasError = true
        }
        if (state.phoneNumber.length < 10) {
            _uiState.update { it.copy(phoneError = "Enter valid phone number") }
            hasError = true
        }
        if (hasError) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            try {
                val artisan = Artisan(
                    name = state.name.trim(),
                    village = state.village.trim(),
                    yearsOfExperience = state.experience.toIntOrNull() ?: 0,
                    phoneNumber = state.phoneNumber.trim(),
                    heritageStory = state.heritageStory.trim()
                )
                artisanRepository.saveArtisan(artisan)
                preferencesManager.setOnboardingComplete()
                preferencesManager.setProfileCreated()
                _uiState.update { it.copy(isSaving = false, isSaved = true) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isSaving = false, error = "Failed to save profile: ${e.message}") }
            }
        }
    }

    fun clearError() { _uiState.update { it.copy(error = null) } }
}
