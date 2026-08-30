package com.apoorv.screendimmer

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.apoorv.screendimmer.overlay.DimmerOverlayManager
import com.apoorv.screendimmer.ui.screens.DimmerScreen
import com.apoorv.screendimmer.ui.theme.MyScreenDimmerTheme
import com.apoorv.screendimmer.utils.PermissionUtils

import androidx.core.net.toUri
import androidx.compose.runtime.mutableFloatStateOf
class MainActivity : ComponentActivity() {

    private lateinit var overlayManager: DimmerOverlayManager
    private var overlayEnabled by mutableStateOf(false)
    private var opacity by mutableFloatStateOf(0.4f)
    private var hasOverlayPermission by mutableStateOf(false)

    private val overlaySettingsLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        hasOverlayPermission = PermissionUtils.hasOverlayPermission(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        overlayManager = DimmerOverlayManager(this)

        setContent {
            MyScreenDimmerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DimmerScreen(
                        hasPermission = hasOverlayPermission,
                        overlayEnabled = overlayEnabled,
                        opacity = opacity,
                        onRequestPermission = { requestOverlayPermission() },
                        onToggleOverlay = { toggleOverlay() },
                        onOpacityChange = { newOpacity ->
                            opacity = newOpacity
                            if (overlayEnabled) overlayManager.updateOpacity(newOpacity)
                        }
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        hasOverlayPermission = PermissionUtils.hasOverlayPermission(this)
    }

    private fun requestOverlayPermission() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            "package:$packageName".toUri()
        )
        overlaySettingsLauncher.launch(intent)
    }

    private fun toggleOverlay() {
        if (!hasOverlayPermission) return
        overlayEnabled = if (overlayEnabled) {
            overlayManager.removeOverlay()
            false
        } else {
            overlayManager.showOverlay(opacity)
            true
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Expected for this increment: overlay is tied to the Activity, so it
        // disappears when you leave the app. The foreground service (next
        // increment) is what makes it survive app-switching.
        overlayManager.removeOverlay()
    }
}