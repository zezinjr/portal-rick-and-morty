package com.example.portalrm.ui.theme.character

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.portalrm.PortalApp
import com.example.portalrm.ui.components.PortalBackground
import com.example.portalrm.viewmodel.CharacterViewModel
import com.example.portalrm.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(characterId: Int) {
    val context = LocalContext.current
    val app = context.applicationContext as PortalApp
    val viewModel: CharacterViewModel = viewModel(factory = CharacterViewModelFactory(app))
    val state by viewModel.characterDetail.collectAsState()

    LaunchedEffect(characterId) {
        viewModel.getCharacterById(characterId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do Personagem", color = MaterialTheme.colorScheme.primary) },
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
                        val character = (state as UiState.Success).data
                        Column(modifier = Modifier.padding(16.dp)) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                                )
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    AsyncImage(
                                        model = character.imageUrl,
                                        contentDescription = null,
                                        modifier = Modifier.fillMaxWidth().height(300.dp)
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "Nome: ${character.name}",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text("Status: ${character.status}", color = MaterialTheme.colorScheme.secondary)
                                    Text("Espécie: ${character.species}", color = MaterialTheme.colorScheme.secondary)
                                    Text("Gênero: ${character.gender}", color = MaterialTheme.colorScheme.tertiary)
                                    Text("Origem: ${character.origin}", color = MaterialTheme.colorScheme.tertiary)
                                    Text("Episódios em que aparece: ${character.episodeCount}", color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
