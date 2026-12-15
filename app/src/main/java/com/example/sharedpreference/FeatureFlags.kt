package com.example.sharedpreference

import java.util.concurrent.atomic.AtomicBoolean

object FeatureFlags {
    private val enableHomeCompose = AtomicBoolean(true)

    @JvmStatic
    var isHomeComposeEnabled: Boolean
        get() = enableHomeCompose.get()
        set(value) = enableHomeCompose.set(value)
}
