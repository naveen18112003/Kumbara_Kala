package com.kumbara.kala.ui.screen.savedcards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.domain.model.StoryCard
import com.kumbara.kala.domain.repository.StoryCardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SavedCardsUiState(
    val cards: List<StoryCard> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class SavedCardsViewModel @Inject constructor(
    private val storyCardRepository: StoryCardRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(SavedCardsUiState())
    val uiState: StateFlow<SavedCardsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            storyCardRepository.getAllCards().collect { cards ->
                _uiState.update { it.copy(cards = cards, isLoading = false) }
            }
        }
    }

    fun deleteCard(id: Long) {
        viewModelScope.launch { storyCardRepository.deleteCard(id) }
    }
}
