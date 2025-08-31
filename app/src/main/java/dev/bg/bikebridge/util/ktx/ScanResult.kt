package dev.bg.bikebridge.util.ktx

import android.bluetooth.le.ScanResult
import androidx.core.util.keyIterator

fun ScanResult.getManufacturerId(): Int? {
    return this
        .scanRecord
        ?.manufacturerSpecificData
        ?.keyIterator()
        ?.asSequence()
        ?.firstOrNull()
}
