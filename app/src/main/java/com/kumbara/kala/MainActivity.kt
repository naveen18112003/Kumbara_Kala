package com.kumbara.kala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.kumbara.kala.ui.navigation.KumbaraNavGraph
import com.kumbara.kala.ui.theme.KumbaraKalaTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single Activity host for the entire Kumbara-Kala app.
 * Uses Jetpack Compose for all UI rendering.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KumbaraKalaTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    KumbaraNavGraph()
                }
            }
        }
    }
}
