package com.kumbara.kala.ui.screen.onboarding

import com.kumbara.kala.data.local.datastore.PreferencesManager
import com.kumbara.kala.domain.model.Artisan
import com.kumbara.kala.domain.repository.ArtisanRepository
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var artisanRepository: ArtisanRepository
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var viewModel: OnboardingViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        artisanRepository = mockk(relaxed = true)
        preferencesManager = mockk(relaxed = true)

        coEvery { artisanRepository.getArtisanOnce() } returns null
        coEvery { artisanRepository.saveArtisan(any()) } returns 1L
        coEvery { preferencesManager.setOnboardingComplete() } just Runs
        coEvery { preferencesManager.setProfileCreated() } just Runs

        viewModel = OnboardingViewModel(artisanRepository, preferencesManager)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state has empty fields`() {
        val state = viewModel.uiState.value
        assertEquals("", state.name)
        assertEquals("", state.village)
        assertEquals("", state.phoneNumber)
        assertFalse(state.isSaving)
        assertFalse(state.isSaved)
    }

    @Test
    fun `updateName updates state`() {
        viewModel.updateName("Raju")
        assertEquals("Raju", viewModel.uiState.value.name)
    }

    @Test
    fun `saveProfile validates blank name`() {
        viewModel.updateVillage("Hubli")
        viewModel.updatePhoneNumber("9876543210")
        viewModel.saveProfile()
        assertNotNull(viewModel.uiState.value.nameError)
    }

    @Test
    fun `saveProfile validates short phone`() {
        viewModel.updateName("Raju")
        viewModel.updateVillage("Hubli")
        viewModel.updatePhoneNumber("12345")
        viewModel.saveProfile()
        assertNotNull(viewModel.uiState.value.phoneError)
    }

    @Test
    fun `saveProfile with valid data saves successfully`() = runTest {
        viewModel.updateName("Raju")
        viewModel.updateVillage("Hubli")
        viewModel.updatePhoneNumber("9876543210")
        viewModel.updateExperience("15")

        viewModel.saveProfile()
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value.isSaved)
        coVerify { artisanRepository.saveArtisan(any()) }
        coVerify { preferencesManager.setOnboardingComplete() }
    }

    @Test
    fun `name truncated at 100 chars`() {
        val longName = "A".repeat(150)
        viewModel.updateName(longName)
        assertEquals(100, viewModel.uiState.value.name.length)
    }

    @Test
    fun `phone only accepts digits and plus`() {
        viewModel.updatePhoneNumber("+91abc9876543210xyz")
        assertEquals("+919876543210", viewModel.uiState.value.phoneNumber)
    }
}
