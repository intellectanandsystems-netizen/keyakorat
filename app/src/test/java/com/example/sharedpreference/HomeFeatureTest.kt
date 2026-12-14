package com.example.sharedpreference

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeFeatureTest {

    @Test
    fun featureFlag_defaultIsEnabled() {
        assertTrue(FeatureFlags.isHomeComposeEnabled)
    }

    @Test
    fun featureFlag_canBeToggled() {
        FeatureFlags.isHomeComposeEnabled = false
        assertFalse(FeatureFlags.isHomeComposeEnabled)
        FeatureFlags.isHomeComposeEnabled = true
        assertTrue(FeatureFlags.isHomeComposeEnabled)
    }
}
