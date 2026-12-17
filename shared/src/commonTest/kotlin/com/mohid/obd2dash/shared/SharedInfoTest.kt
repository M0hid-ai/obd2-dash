package com.mohid.obd2dash.shared

import kotlin.test.Test
import kotlin.test.assertTrue

class SharedInfoTest {

    @Test
    fun greetingNamesTheVersion() {
        assertTrue(SharedInfo.greeting().contains(SharedInfo.VERSION))
    }
}
