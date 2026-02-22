package dev.bg.bikebridge.data.state

import dev.bg.bikebridge.ble.BleConstants

data class ShimanoState(
    val mode: BleConstants.Characteristics.Shimano.Mode,
    val speed: Float, // kmh
    val cadence: Int,
    val gear: Int?,
    val totalDistance: Float?, // km
    val averageSpeed: Float?,
    val maxSpeed: Float?,
    val passkey: String?
)
