package dev.bg.bikebridge.util.ktx

fun String.censor(
    enabled: Boolean
): String {
    return if (enabled) {
        replace("[A-Za-z0-9]".toRegex(), "*")
    } else {
        this
    }
}
