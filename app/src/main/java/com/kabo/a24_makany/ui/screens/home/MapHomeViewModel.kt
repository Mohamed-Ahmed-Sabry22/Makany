package com.kabo.a24_makany.ui.screens.home

import android.Manifest
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import com.kabo.a24_makany.data.location.GeocoderHandler
import com.kabo.a24_makany.data.location.LocationHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class MapHomeViewModel(
    private val locationHandler : LocationHandler,
    private val geocoderHandler : GeocoderHandler
) : ViewModel() {

    //private val locationHandler = LocationHandler(getApplication())
    //private val geocoderHandler = GeocoderHandler(getApplication())

    private val _userLocation = MutableStateFlow<LatLng?>(null)
    val userLocation = _userLocation.asStateFlow()
    private val _isFetchingLocation = MutableStateFlow(false)
    val isFetchingLocation = _isFetchingLocation.asStateFlow()
    private val _currentAddress = MutableStateFlow("")
    val currentAddress = _currentAddress.asStateFlow()

    private var lastGeocoded: LatLng? = null
    @RequiresPermission(Manifest.permission.ACCESS_FINE_LOCATION)
    fun fetchCurrentLocation() {
        if (_isFetchingLocation.value) return
        viewModelScope.launch {
            _isFetchingLocation.value = true
            try {
                locationHandler.fetchCurrentLocation()?.let { _userLocation.value = it }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("MapHomeVM", "Failed to get location", e)
            } finally {
                _isFetchingLocation.value = false
            }
        }
    }

    fun fetchAddress(location: LatLng) {
        if (location == lastGeocoded && _currentAddress.value.isNotBlank()) return
        viewModelScope.launch {
            _currentAddress.value = geocoderHandler.getAddress(location)
            lastGeocoded = location
        }

    }

}