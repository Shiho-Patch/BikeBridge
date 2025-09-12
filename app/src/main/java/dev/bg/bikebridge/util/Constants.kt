package dev.bg.bikebridge.util

import androidx.core.graphics.toColorInt
import androidx.compose.ui.graphics.Color as ComposeColor

object Constants {
    val EXCEPTION_NOTIFICATION_CHANNEL = "exception" to "Crashes"

    object IndicatorColors {
        val High = ComposeColor("#CDFAD5".toColorInt())
        val Medium = ComposeColor("#FFCF96".toColorInt())
        val Low = ComposeColor("#FF8080".toColorInt())
    }
    object Colors {
        val ErrorRed = ComposeColor("#F6685E".toColorInt())
    }
}
