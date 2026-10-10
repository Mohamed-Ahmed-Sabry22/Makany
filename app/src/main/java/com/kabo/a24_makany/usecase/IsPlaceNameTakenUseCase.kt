    package com.kabo.a24_makany.usecase

    import android.R.attr.excludeId
    import com.kabo.a24_makany.data.repository.PlacesRepository
    import kotlinx.coroutines.flow.first

    class IsPlaceNameTakenUseCase(private val repo : PlacesRepository) {
            suspend operator fun invoke(name : String ,excludeId: Int = 0): Boolean{
                val places = repo.getAllPlaces().first()
                return places.any { it.name == name && it.id != excludeId}
            }
    }