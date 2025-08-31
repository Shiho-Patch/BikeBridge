package dev.bg.bikebridge.util

fun byteArrayOfInts(vararg ints: Int) = ByteArray(ints.size) { idx -> ints[idx].toByte() }
