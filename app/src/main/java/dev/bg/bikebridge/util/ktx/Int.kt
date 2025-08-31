package dev.bg.bikebridge.util.ktx

@OptIn(ExperimentalStdlibApi::class)
fun Int.toShortHex(): String = "0x${toHexString().dropWhile { x -> x == '0' }}"

fun Int?.isValidReadout() = this != null && this >= 0
