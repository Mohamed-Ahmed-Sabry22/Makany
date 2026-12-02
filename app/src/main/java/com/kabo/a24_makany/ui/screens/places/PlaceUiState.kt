package com.kabo.a24_makany.ui.screens.places

import com.kabo.a24_makany.data.local.PlaceEntity

data class PlacesUiState(
    val isLoading: Boolean = true,
    val places: List<PlaceEntity> = emptyList()
)

sealed interface PlaceSaveState {
    data object Idle : PlaceSaveState
    data object Saving : PlaceSaveState
    data object InvalidName : PlaceSaveState
    data object DuplicateName : PlaceSaveState
    data object Saved : PlaceSaveState
    data object Failure : PlaceSaveState
}