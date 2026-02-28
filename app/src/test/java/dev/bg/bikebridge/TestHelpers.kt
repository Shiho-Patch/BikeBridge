package dev.bg.bikebridge

import dev.bg.bikebridge.util.ktx.toHexString

fun assertContentEquals(
    expected: ByteArray,
    actual: ByteArray
) {
    if (!expected.contentEquals(actual)) {
        throw AssertionError("Expected: ${expected.toHexString()} but was: ${actual.toHexString()}")
    }
}
