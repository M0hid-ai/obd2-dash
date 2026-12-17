package com.mohid.obd2dash.shared

/**
 * Placeholder that proves the shared module reaches both apps. It goes away once the
 * OBD layer moves in here.
 */
object SharedInfo {
    const val VERSION = "0.7.1"

    fun greeting(): String = "OBD2 Dash $VERSION shared core on ${platformName()}"
}

internal expect fun platformName(): String
