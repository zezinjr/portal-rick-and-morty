package com.example.portalrm.ui.theme.portal

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.portalrm.PortalApp
import com.example.portalrm.service.SyncForegroundService
import com.example.portalrm.ui.components.PortalBackground
import com.example.portalrm.viewmodel.PortalViewModel
import com.google.android.gms.location.LocationServices
import java.text.SimpleDateFormat
import java.util.*

class PortalViewModelFactory(private val app: PortalApp) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PortalViewModel(app.userRepository) as T
    }
}

@SuppressLint("MissingPermission")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPortalScreen(onLogout: () -> Unit) {
    val context = LocalContext.current
    val app = context.applicationContext as PortalApp
    val viewModel: PortalViewModel = viewModel(factory = PortalViewModelFactory(app))
    val user by viewModel.user.collectAsState()
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    var locationError by remember { mutableStateOf<String?>(null) }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.entries.all { it.value }
        if (granted) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    viewModel.updateLocation(location.latitude, location.longitude)
                }
            }
        } else {
            locationError = "Permissão de localização negada. O portal precisa disso para funcionar."
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meu Portal", color = MaterialTheme.colorScheme.primary) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.8f)
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        PortalBackground {
            Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()) {
                Text(
                    text = "Status da Localização",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        user?.let {
                            Text("LATITUDE: ${it.latitude ?: "N/A"}", color = MaterialTheme.colorScheme.primary)
                            Text("LONGITUDE: ${it.longitude ?: "N/A"}", color = MaterialTheme.colorScheme.primary)

                            it.lastSyncTime?.let { time ->
                                val date = Date(time)
                                val format = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
                                Text("ÚLTIMA SINCRONIZAÇÃO: ${format.format(date)}", color = MaterialTheme.colorScheme.tertiary)
                            } ?: Text("ÚLTIMA SINCRONIZAÇÃO: NUNCA", color = MaterialTheme.colorScheme.tertiary)
                        }
                    }
                }

                locationError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        locationPermissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("LOCALIZAR MEU PORTAL")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        val intent = Intent(context, SyncForegroundService::class.java)
                        context.startForegroundService(intent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text("SINCRONIZAR AGORA")
                }

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = onLogout,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("SAIR DO PORTAL")
                }
            }
        }
    }
}
