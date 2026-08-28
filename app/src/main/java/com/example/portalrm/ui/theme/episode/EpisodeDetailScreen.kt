package com.example.portalrm.ui.theme.episode

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.portalrm.PortalApp
import com.example.portalrm.ui.components.PortalBackground
import com.example.portalrm.viewmodel.EpisodeViewModel
import com.example.portalrm.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodeDetailScreen(episodeId: Int) {
    val context = LocalContext.current
    val app = context.applicationContext as PortalApp
    val viewModel: EpisodeViewModel = viewModel(factory = EpisodeViewModelFactory(app))
    val state by viewModel.episodeDetail.collectAsState()

    LaunchedEffect(episodeId) {
        viewModel.getEpisodeById(episodeId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do Episódio", color = MaterialTheme.colorScheme.primary) },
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
                        val episode = (state as UiState.Success).data
                        Column(modifier = Modifier.padding(16.dp)) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                                )
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Nome: ${episode.name}",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("Código do Episódio: ${episode.episodeCode}", color = MaterialTheme.colorScheme.secondary)
                                    Text("Data de Estreia: ${episode.airDate}", color = MaterialTheme.colorScheme.tertiary)
                                    Text("Elenco (Quantidade): ${episode.charactersCount}", color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
