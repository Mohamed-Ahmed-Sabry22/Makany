package com.kabo.a24_makany.ui.screens.places

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kabo.a24_makany.data.local.PlaceEntity
import com.kabo.a24_makany.data.repository.PlacesRepository
import com.kabo.a24_makany.usecase.IsPlaceNameTakenUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlacesViewModel(
    private val repo: PlacesRepository,
    private val isPlaceNameTakenUseCase: IsPlaceNameTakenUseCase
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

    fun savePlace(place: PlaceEntity) {
        if (_saveState.value is PlaceSaveState.Saving) return
        _saveState.value = PlaceSaveState.Saving

        viewModelScope.launch {
            try {
                val normalizedName = place.name.trim()
                if (isPlaceNameTakenUseCase(normalizedName, excludeId = place.id)) {
                    _saveState.value = PlaceSaveState.DuplicateName
                    return@launch
                }

                repo.upsert(place)
                _saveState.value = PlaceSaveState.Saved
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _saveState.value = PlaceSaveState.Failure
            }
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