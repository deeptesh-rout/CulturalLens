package com.qamar.culturallens.presentation.screens

import com.qamar.culturallens.domain.model.AiState
import com.qamar.culturallens.domain.model.AiState.Error
import com.qamar.culturallens.domain.model.AiState.Idle
import com.qamar.culturallens.domain.model.AiState.Loading
import com.qamar.culturallens.domain.model.AiState.Success
import com.qamar.culturallens.domain.usecase.GetCulturalInsightUseCase
import com.qamar.culturallens.navigation.CultureLensDestination
import io.github.ismoy.imagepickerkmp.domain.extensions.loadBytes
import io.github.ismoy.imagepickerkmp.domain.models.GalleryPhotoResult
import io.github.ismoy.imagepickerkmp.domain.models.PhotoResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CultureLensViewModel(
    private val getCulturalInsight: GetCulturalInsightUseCase,
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Main),
) {
    private val _uiState = MutableStateFlow(CultureLensUiState())
    val uiState: StateFlow<CultureLensUiState> = _uiState.asStateFlow()

    fun onSplashFinished() {
        _uiState.update { it.copy(destination = CultureLensDestination.Home) }
    }

    fun onPickFromGallery(result: GalleryPhotoResult) {
        scope.launch {
            handleImage(
                bytes = result.safeBytes(),
                name = result.fileName.orEmpty().ifBlank { "Gallery photo" }
            )
        }
    }

    fun onCapturePhoto(result: PhotoResult) {
        scope.launch {
            handleImage(
                bytes = result.safeBytes(),
                name = result.fileName.orEmpty().ifBlank { "Captured photo" }
            )
        }
    }

    fun onCancelAnalysis() {
        _uiState.update {
            it.copy(
                destination = CultureLensDestination.Home,
                aiState = Idle,
                lastImageBytes = null,
                selectedImageName = null,
            )
        }
    }

    fun onRetry() {
        val bytes = _uiState.value.lastImageBytes ?: return
        val name = _uiState.value.selectedImageName ?: "Captured photo"
        scope.launch {
            requestInsight(bytes, name)
        }
    }

    fun onImageSelectionFailed(message: String?) {
        _uiState.update {
            it.copy(
                destination = CultureLensDestination.Home,
                aiState = Error(message ?: "Unable to load image")
            )
        }
    }

    fun clear() {
        scope.cancel()
    }

    private suspend fun handleImage(bytes: ByteArray, name: String) {
        if (bytes.isEmpty()) {
            onImageSelectionFailed("Received empty image data")
            return
        }
        requestInsight(bytes, name)
    }

    private suspend fun requestInsight(imageBytes: ByteArray, name: String) {
        _uiState.update {
            it.copy(
                destination = CultureLensDestination.Analyzing,
                aiState = Loading,
                selectedImageName = name,
                lastImageBytes = imageBytes
            )
        }

        val subjectName = name.ifBlank { "Captured photo" }
        val result = getCulturalInsight(imageBytes, subjectName)
        _uiState.update { current ->
            result.fold(
                onSuccess = { insight -> current.copy(aiState = Success(insight)) },
                onFailure = { throwable ->
                    current.copy(
                        aiState = Error(throwable.message ?: "We couldn't get an insight. Try again.")
                    )
                }
            )
        }
    }

    private suspend fun GalleryPhotoResult.safeBytes(): ByteArray =
        withContext(Dispatchers.Default) { loadBytes() }

    private suspend fun PhotoResult.safeBytes(): ByteArray =
        withContext(Dispatchers.Default) { loadBytes() }
}

data class CultureLensUiState(
    val destination: CultureLensDestination = CultureLensDestination.Splash,
    val aiState: AiState = Idle,
    val selectedImageName: String? = null,
    val lastImageBytes: ByteArray? = null,
)

