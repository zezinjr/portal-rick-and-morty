package com.example.portalrm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.portalrm.data.local.entity.EpisodeEntity
import com.example.portalrm.repository.EpisodeRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class EpisodeViewModel(private val repository: EpisodeRepository) : ViewModel() {

    val episodes: StateFlow<UiState<List<EpisodeEntity>>> = repository.getEpisodes()
        .map { UiState.Success(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UiState.Loading)

    private val _episodeDetail = MutableStateFlow<UiState<EpisodeEntity>>(UiState.Loading)
    val episodeDetail: StateFlow<UiState<EpisodeEntity>> = _episodeDetail

    fun getEpisodeById(id: Int) {
        viewModelScope.launch {
            _episodeDetail.value = UiState.Loading
            val episode = repository.getEpisodeById(id)
            if (episode != null) {
                _episodeDetail.value = UiState.Success(episode)
            } else {
                _episodeDetail.value = UiState.Error("Episódio não encontrado")
            }
        }
    }
}
