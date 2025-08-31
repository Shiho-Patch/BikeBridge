package dev.bg.bikebridge.util.ktx

import android.bluetooth.BluetoothManager
import android.content.Context
import android.content.Intent
import android.location.LocationManager
import androidx.core.location.LocationManagerCompat

inline fun <reified T> Context.intent(): Intent =
    Intent(this, T::class.java)

fun Context.isBluetoothEnabled(): Boolean {
    return (
        getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager?
    )?.adapter?.isEnabled ?: false
}

fun Context.isLocationEnabled(): Boolean {
    return LocationManagerCompat.isLocationEnabled(
        this.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    )
}
