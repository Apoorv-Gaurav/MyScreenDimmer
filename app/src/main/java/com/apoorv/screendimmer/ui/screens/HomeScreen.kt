package com.apoorv.screendimmer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DimmerScreen(
    hasPermission: Boolean,
    overlayEnabled: Boolean,
    opacity: Float,
    onRequestPermission: () -> Unit,
    onToggleOverlay: () -> Unit,
    onOpacityChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Screen Dimmer", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        if (!hasPermission) {
            Text("Overlay permission is required to use Screen Dimmer.")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onRequestPermission) {
                Text("Open Settings")
            }
        } else {
            Text("Dimming: ${(opacity * 100).toInt()}%")
            Slider(
                value = opacity,
                onValueChange = onOpacityChange,
                valueRange = 0f..0.8f,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onToggleOverlay) {
                Text(if (overlayEnabled) "Disable Dimmer" else "Enable Dimmer")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Status: ${if (overlayEnabled) "Active" else "Inactive"}")
        }
    }
}