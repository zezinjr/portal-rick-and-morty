package com.example.portalrm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.portalrm.data.local.entity.LocationEntity
import com.example.portalrm.repository.LocationRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class LocationViewModel(private val repository: LocationRepository) : ViewModel() {

    val locations: StateFlow<UiState<List<LocationEntity>>> = repository.getLocations()
        .map { UiState.Success(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState.Loading)

    private val _locationDetail = MutableStateFlow<UiState<LocationEntity>>(UiState.Loading)
    val locationDetail: StateFlow<UiState<LocationEntity>> = _locationDetail

    fun getLocationById(id: Int) {
        viewModelScope.launch {
            _locationDetail.value = UiState.Loading
            val location = repository.getLocationById(id)
            if (location != null) {
                _locationDetail.value = UiState.Success(location)
            } else {
                _locationDetail.value = UiState.Error("Localização não encontrada")
            }
        }
    }
}
