package com.workplacepsychsafetyos.core.demo

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoNetworkSimulator @Inject constructor() {
    @Volatile var forceFailure: Boolean = false
    @Volatile var latencyMillis: Long = 250L

    fun cycleLatency(): Long {
        latencyMillis = when (latencyMillis) {
            250L -> 1000L
            1000L -> 2000L
            else -> 250L
        }
        return latencyMillis
    }
}
