package com.example.portalrm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.portalrm.data.local.entity.CharacterEntity
import com.example.portalrm.repository.CharacterRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CharacterViewModel(private val repository: CharacterRepository) : ViewModel() {

    val characters: StateFlow<UiState<List<CharacterEntity>>> = repository.getCharacters()
        .map { UiState.Success(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState.Loading)

    private val _characterDetail = MutableStateFlow<UiState<CharacterEntity>>(UiState.Loading)
    val characterDetail: StateFlow<UiState<CharacterEntity>> = _characterDetail

    fun getCharacterById(id: Int) {
        viewModelScope.launch {
            _characterDetail.value = UiState.Loading
            val character = repository.getCharacterById(id)
            if (character != null) {
                _characterDetail.value = UiState.Success(character)
            } else {
                _characterDetail.value = UiState.Error("Personagem não encontrado")
            }
        }
    }
}
