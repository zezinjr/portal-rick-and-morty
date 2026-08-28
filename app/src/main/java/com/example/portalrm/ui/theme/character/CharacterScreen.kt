package com.example.portalrm.ui.theme.character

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
import coil.compose.AsyncImage
import com.example.portalrm.PortalApp
import com.example.portalrm.data.local.entity.CharacterEntity
import com.example.portalrm.ui.components.PortalBackground
import com.example.portalrm.viewmodel.CharacterViewModel
import com.example.portalrm.viewmodel.UiState

class CharacterViewModelFactory(private val app: PortalApp) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CharacterViewModel(app.characterRepository) as T
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterScreen(onCharacterClick: (Int) -> Unit) {
    val context = LocalContext.current
    val app = context.applicationContext as PortalApp
    val viewModel: CharacterViewModel = viewModel(factory = CharacterViewModelFactory(app))
    val state by viewModel.characters.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Personagens", color = MaterialTheme.colorScheme.primary) },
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
                        val characters = (state as UiState.Success<List<CharacterEntity>>).data
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(characters) { character ->
                                CharacterItem(character, onClick = { onCharacterClick(character.id) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CharacterItem(character: CharacterEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clickable(onClick = onClick),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        )
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = character.imageUrl,
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "${character.species} - ${character.status}",
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}
