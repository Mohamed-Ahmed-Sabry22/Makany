package com.kabo.a24_makany.usecase

import com.kabo.a24_makany.data.repository.PlacesRepository
import kotlinx.coroutines.flow.first

class IsPlaceNameTakenUseCase(private val repo: PlacesRepository) {
    suspend operator fun invoke(name: String, excludeId: Int = 0): Boolean {
        val normalizedName = name.trim()
        val places = repo.getAllPlaces().first()
        return places.any {
            it.name.trim().equals(normalizedName, ignoreCase = true) && it.id != excludeId
        }
    }
}