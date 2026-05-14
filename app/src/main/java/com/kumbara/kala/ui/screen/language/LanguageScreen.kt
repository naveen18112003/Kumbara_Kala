package com.kumbara.kala.ui.screen.language

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kumbara.kala.ui.components.KumbaraButton
import com.kumbara.kala.ui.theme.*

@Composable
fun LanguageScreen(
    viewModel: LanguageViewModel = hiltViewModel(),
    onLanguageSelected: () -> Unit
) {
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()
    val isLanguageSet by viewModel.isLanguageSet.collectAsState()

    LaunchedEffect(isLanguageSet) {
        if (isLanguageSet) onLanguageSelected()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BackgroundLight, Terracotta50)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "🏺", fontSize = 56.sp)
            Spacer(Modifier.height(24.dp))

            Text(
                text = "Choose Your Language",
                style = MaterialTheme.typography.headlineLarge,
                color = TextPrimaryLight,
                textAlign = TextAlign.Center
            )
            Text(
                text = "ನಿಮ್ಮ ಭಾಷೆಯನ್ನು ಆರಿಸಿ",
                style = MaterialTheme.typography.headlineSmall,
                color = TextSecondaryLight,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(48.dp))

            LanguageOption(
                title = "English",
                subtitle = "Continue in English",
                isSelected = selectedLanguage == "en",
                onClick = { viewModel.selectLanguage("en") }
            )

            Spacer(Modifier.height(16.dp))

            LanguageOption(
                title = "ಕನ್ನಡ",
                subtitle = "ಕನ್ನಡದಲ್ಲಿ ಮುಂದುವರಿಸಿ",
                isSelected = selectedLanguage == "kn",
                onClick = { viewModel.selectLanguage("kn") }
            )

            Spacer(Modifier.height(48.dp))

            KumbaraButton(
                text = if (selectedLanguage == "kn") "ಮುಂದುವರಿಸಿ" else "Continue",
                onClick = { viewModel.confirmLanguage() }
            )
        }
    }
}

@Composable
private fun LanguageOption(
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) Terracotta500 else EarthSand,
        label = "border"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) Terracotta50 else CardLight,
        label = "bg"
    )

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().heightIn(min = 80.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(2.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = Terracotta500)
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Terracotta700 else TextPrimaryLight
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondaryLight
                )
            }
        }
    }
}
