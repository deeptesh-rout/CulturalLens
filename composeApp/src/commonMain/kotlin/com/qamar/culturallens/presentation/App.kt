package com.qamar.culturallens.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.qamar.culturallens.ai.GeminiKeyProvider
import com.qamar.culturallens.data.GeminiAiRepository
import com.qamar.culturallens.domain.usecase.GetCulturalInsightUseCase
import com.qamar.culturallens.navigation.CultureLensDestination
import com.qamar.culturallens.theme.CulturalLensTheme
import io.github.ismoy.imagepickerkmp.domain.config.ImagePickerConfig
import io.github.ismoy.imagepickerkmp.presentation.ui.components.GalleryPickerLauncher
import io.github.ismoy.imagepickerkmp.presentation.ui.components.ImagePickerLauncher
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.qamar.culturallens.presentation.screens.AnalyzingScreen
import com.qamar.culturallens.presentation.screens.CultureLensViewModel
import com.qamar.culturallens.presentation.screens.HomeScreen
import com.qamar.culturallens.presentation.screens.SplashScreen
import kotlinx.coroutines.flow.collectLatest

@Composable
fun App() {
    CulturalLensTheme {
        val viewModel = remember {
            val repository = GeminiAiRepository(GeminiKeyProvider.apiKey)
            val useCase = GetCulturalInsightUseCase(repository)
            CultureLensViewModel(useCase)
        }

        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val navController = rememberNavController()
        var showCamera by rememberSaveable { mutableStateOf(false) }
        var showGallery by rememberSaveable { mutableStateOf(false) }

        LaunchedEffect(navController) {
            navController.currentBackStackEntryFlow.collectLatest { entry ->
                if (entry.destination.route == CultureLensDestination.Home.name &&
                    viewModel.uiState.value.destination == CultureLensDestination.Analyzing
                ) {
                    viewModel.onCancelAnalysis()
                }
            }
        }

        LaunchedEffect(uiState.destination) {
            when (uiState.destination) {
                CultureLensDestination.Splash -> Unit
                CultureLensDestination.Home -> {
                    if (navController.currentDestination?.route != CultureLensDestination.Home.name) {
                        navController.navigate(CultureLensDestination.Home.name) {
                            popUpTo(CultureLensDestination.Splash.name) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                }
                CultureLensDestination.Analyzing -> {
                    if (navController.currentDestination?.route != CultureLensDestination.Analyzing.name) {
                        navController.navigate(CultureLensDestination.Analyzing.name)
                    }
                }
            }
        }

        DisposableEffect(Unit) {
            onDispose { viewModel.clear() }
        }

        NavHost(
            navController = navController,
            startDestination = CultureLensDestination.Splash.name
        ) {
            composable(CultureLensDestination.Splash.name) {
                SplashScreen(onFinished = viewModel::onSplashFinished)
            }
            composable(CultureLensDestination.Home.name) {
                HomeScreen(
                    onPickImage = { showGallery = true },
                    onCaptureImage = { showCamera = true }
                )
            }
            composable(CultureLensDestination.Analyzing.name) {
                AnalyzingScreen(
                    aiState = uiState.aiState,
                    selectedImageName = uiState.selectedImageName,
                    onBack = viewModel::onCancelAnalysis,
                    onRetry = viewModel::onRetry
                )
            }
        }

        if (showCamera) {
            ImagePickerLauncher(
                config = ImagePickerConfig(
                    onPhotoCaptured = { result ->
                        showCamera = false
                        viewModel.onCapturePhoto(result)
                    },
                    onError = { error ->
                        showCamera = false
                        viewModel.onImageSelectionFailed(error?.message)
                    },
                    onDismiss = { showCamera = false }
                )
            )
        }

        if (showGallery) {
            GalleryPickerLauncher(
                allowMultiple = false,
                onPhotosSelected = { photos ->
                    showGallery = false
                    photos.firstOrNull()?.let(viewModel::onPickFromGallery)
                        ?: viewModel.onImageSelectionFailed("No image selected")
                },
                onError = { throwable ->
                    showGallery = false
                    viewModel.onImageSelectionFailed(throwable?.message)
                },
                onDismiss = { showGallery = false }
            )
        }
    }
}
