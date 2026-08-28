package com.example.portalrm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.portalrm.data.local.entity.UserEntity
import com.example.portalrm.repository.UserRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PortalViewModel(private val repository: UserRepository) : ViewModel() {

    val user: StateFlow<UserEntity?> = repository.getUserFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun updateLocation(lat: Double, long: Double) {
        viewModelScope.launch {
            repository.updateLocation("admin", lat, long)
        }
    }
}
