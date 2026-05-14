package com.kumbara.kala.ui.screen.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kumbara.kala.ui.components.*
import com.kumbara.kala.ui.theme.*

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel = hiltViewModel(),
    onOnboardingComplete: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) onOnboardingComplete()
    }

    uiState.error?.let { error ->
        ErrorDialog(title = "Error", message = error, onDismiss = { viewModel.clearError() })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundLight, Terracotta50)))
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Spacer(Modifier.height(48.dp))

        Text(text = "🎨", style = MaterialTheme.typography.displayLarge, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Welcome, Artisan!",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = Terracotta700,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Tell us about yourself",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondaryLight,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(32.dp))

        KumbaraTextField(
            value = uiState.name,
            onValueChange = viewModel::updateName,
            label = "Your Name / ನಿಮ್ಮ ಹೆಸರು",
            isError = uiState.nameError != null,
            errorMessage = uiState.nameError,
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
        )

        Spacer(Modifier.height(16.dp))

        KumbaraTextField(
            value = uiState.village,
            onValueChange = viewModel::updateVillage,
            label = "Village / ಗ್ರಾಮ",
            isError = uiState.villageError != null,
            errorMessage = uiState.villageError,
            leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) }
        )

        Spacer(Modifier.height(16.dp))

        KumbaraTextField(
            value = uiState.experience,
            onValueChange = viewModel::updateExperience,
            label = "Years of Experience / ಅನುಭವ (ವರ್ಷಗಳು)",
            placeholder = "e.g., 15",
            leadingIcon = { Icon(Icons.Default.Star, contentDescription = null) }
        )

        Spacer(Modifier.height(16.dp))

        KumbaraTextField(
            value = uiState.phoneNumber,
            onValueChange = viewModel::updatePhoneNumber,
            label = "Phone Number / ಫೋನ್ ಸಂಖ್ಯೆ",
            isError = uiState.phoneError != null,
            errorMessage = uiState.phoneError,
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) }
        )

        Spacer(Modifier.height(16.dp))

        KumbaraTextField(
            value = uiState.heritageStory,
            onValueChange = viewModel::updateHeritageStory,
            label = "Your Heritage Story / ನಿಮ್ಮ ಪರಂಪರೆಯ ಕಥೆ",
            placeholder = "Share your pottery journey...",
            singleLine = false,
            maxLines = 4,
            minLines = 3,
            leadingIcon = { Icon(Icons.Default.AutoStories, contentDescription = null) }
        )

        Spacer(Modifier.height(32.dp))

        KumbaraButton(
            text = "Save & Continue",
            onClick = viewModel::saveProfile,
            isLoading = uiState.isSaving,
            icon = Icons.Default.ArrowForward
        )

        Spacer(Modifier.height(32.dp))
    }
}
