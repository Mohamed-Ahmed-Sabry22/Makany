package com.kabo.a24_makany.ui.screens.places

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kabo.a24_makany.data.local.PlaceEntity
import com.kabo.a24_makany.data.repository.PlacesRepository
import com.kabo.a24_makany.usecase.IsPlaceNameTakenUseCase
import com.kabo.a24_makany.utils.ImageStorageHelper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PlacesViewModel(
    private val repo: PlacesRepository,
    private val isPlaceNameTakenUseCase: IsPlaceNameTakenUseCase,
    private val imageStorageHelper: ImageStorageHelper
) : ViewModel() {
    private val _uiState = MutableStateFlow(PlacesUiState())
    val uiState = _uiState.asStateFlow()

    private val _saveState = MutableStateFlow<PlaceSaveState>(PlaceSaveState.Idle)
    val saveState = _saveState.asStateFlow()

    init {
        viewModelScope.launch {
            repo.getAllPlaces().collect { places ->
                _uiState.value = PlacesUiState(
                    isLoading = false,
                    places = places
                )
            }
        }
    }

    fun savePlace(
        place: PlaceEntity,
        selectedImageUri: Uri? = null,
        originalImagePath: String? = place.imageUri
    ) {
        if (_saveState.value is PlaceSaveState.Saving) return
        _saveState.value = PlaceSaveState.Saving

        viewModelScope.launch {
            var newImagePath: String? = null
            var databaseWriteSucceeded = false

            try {
                if (place.name.isBlank()) {
                    _saveState.value = PlaceSaveState.InvalidName
                    return@launch
                }

                val normalizedName = place.name.trim()
                if (isPlaceNameTakenUseCase(normalizedName, excludeId = place.id)) {
                    _saveState.value = PlaceSaveState.DuplicateName
                    return@launch
                }

                if (selectedImageUri != null) {
                    newImagePath = imageStorageHelper.saveImage(selectedImageUri)
                }

                val placeToSave = if (newImagePath != null) {
                    place.copy(imageUri = newImagePath)
                } else {
                    place
                }
                repo.upsert(placeToSave)
                databaseWriteSucceeded = true

                if (
                    newImagePath != null &&
                    originalImagePath != null &&
                    originalImagePath != newImagePath
                ) {
                    try {
                        if (!imageStorageHelper.deleteImage(originalImagePath)) {
                            Log.w("PlacesViewModel", "Could not delete replaced place image")
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.w("PlacesViewModel", "Could not delete replaced place image", e)
                    }
                }

                _saveState.value = PlaceSaveState.Saved
            } catch (e: CancellationException) {
                if (!databaseWriteSucceeded && newImagePath != null) {
                    cleanupNewImage(newImagePath)
                }
                throw e
            } catch (e: Exception) {
                if (!databaseWriteSucceeded && newImagePath != null) {
                    cleanupNewImage(newImagePath)
                }
                _saveState.value = PlaceSaveState.Failure
            }
        }
    }

    private suspend fun cleanupNewImage(path: String) {
        try {
            withContext(NonCancellable) {
                imageStorageHelper.deleteImage(path)
            }
        } catch (e: Exception) {
            Log.w("PlacesViewModel", "Could not clean up failed place image", e)
        }
    }

    fun resetSaveState() {
        _saveState.value = PlaceSaveState.Idle
    }

    fun deletePlace(place: PlaceEntity) {
        viewModelScope.launch {
            repo.delete(place)
        }
    }
}