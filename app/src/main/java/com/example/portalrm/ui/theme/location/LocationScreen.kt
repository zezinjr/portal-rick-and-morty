package com.example.portalrm.ui.theme.location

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
import com.example.portalrm.data.local.entity.LocationEntity
import com.example.portalrm.ui.components.PortalBackground
import com.example.portalrm.viewmodel.LocationViewModel
import com.example.portalrm.viewmodel.UiState

class LocationViewModelFactory(private val app: PortalApp) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LocationViewModel(app.locationRepository) as T
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationScreen(onLocationClick: (Int) -> Unit) {
    val context = LocalContext.current
    val app = context.applicationContext as PortalApp
    val viewModel: LocationViewModel = viewModel(factory = LocationViewModelFactory(app))
    val state by viewModel.locations.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Localizações", color = MaterialTheme.colorScheme.primary) },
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
                        val locations = (state as UiState.Success<List<LocationEntity>>).data
                        LazyColumn {
                            items(locations) { location ->
                                LocationItem(location, onClick = { onLocationClick(location.id) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LocationItem(location: LocationEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clickable(onClick = onClick),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = location.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text("Tipo: ${location.type}", color = MaterialTheme.colorScheme.secondary)
            Text("Dimensão: ${location.dimension}", color = MaterialTheme.colorScheme.tertiary)
        }
    }
}
