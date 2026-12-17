package com.mohid.obd2dash.shared

import platform.UIKit.UIDevice

internal actual fun platformName(): String =
    "${UIDevice.currentDevice.systemName} ${UIDevice.currentDevice.systemVersion}"
