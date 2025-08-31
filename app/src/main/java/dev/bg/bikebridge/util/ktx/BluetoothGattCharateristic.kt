package dev.bg.bikebridge.util.ktx

import android.bluetooth.BluetoothGattCharacteristic

fun BluetoothGattCharacteristic.getShortUuid(): String {
    return "0x${uuid.toString().split("-").first().dropWhile { x -> x == '0' }.lowercase()}"
}
