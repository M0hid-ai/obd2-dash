package com.mohid.obd2dash.shared

import android.os.Build

internal actual fun platformName(): String = "Android ${Build.VERSION.RELEASE}"
