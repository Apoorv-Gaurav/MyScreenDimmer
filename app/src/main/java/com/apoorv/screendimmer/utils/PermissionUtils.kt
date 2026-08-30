package com.apoorv.screendimmer.utils

import android.content.Context
import android.provider.Settings

object PermissionUtils {
    fun hasOverlayPermission(context: Context): Boolean {
        return Settings.canDrawOverlays(context)
    }
}