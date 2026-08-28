package com.example.portalrm.ui.theme.episode

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.portalrm.PortalApp
import com.example.portalrm.data.local.entity.EpisodeEntity
import com.example.portalrm.ui.components.PortalBackground
import com.example.portalrm.viewmodel.EpisodeViewModel
import com.example.portalrm.viewmodel.UiState

class EpisodeViewModelFactory(private val app: PortalApp) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return EpisodeViewModel(app.episodeRepository) as T
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodeScreen(onEpisodeClick: (Int) -> Unit) {
    val context = LocalContext.current
    val app = context.applicationContext as PortalApp
    val viewModel: EpisodeViewModel = viewModel(factory = EpisodeViewModelFactory(app))
    val state by viewModel.episodes.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Episódios", color = MaterialTheme.colorScheme.primary) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.8f)
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        PortalBackground {
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {
                when (state) {
                    is UiState.Loading -> CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                    is UiState.Error -> Text((state as UiState.Error).message, color = MaterialTheme.colorScheme.error)
                    is UiState.Success -> {
                        val episodes = (state as UiState.Success<List<EpisodeEntity>>).data
                        LazyColumn {
                            items(episodes) { episode ->
                                EpisodeItem(episode, onClick = { onEpisodeClick(episode.id) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EpisodeItem(episode: EpisodeEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clickable(onClick = onClick),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = episode.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text("Temporada/Episódio: ${episode.episodeCode}", color = MaterialTheme.colorScheme.secondary)
            Text("Data de Estreia: ${episode.airDate}", color = MaterialTheme.colorScheme.tertiary)
        }
    }
}
