package com.dinilmusick.ultrstarmada.krnl

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class KrnlTest {
    @Test
    fun serviceLifecycleFollowsValidTransitions() {
        val lifecycle = ServiceLifecycle()
        assertEquals(ServiceState.UNINITIALIZED, lifecycle.state)
        assertTrue(lifecycle.start() is KrnlResult.Err)

        assertTrue(lifecycle.initialize() is KrnlResult.Ok)
        assertTrue(lifecycle.markReady() is KrnlResult.Ok)
        assertTrue(lifecycle.start() is KrnlResult.Ok)
        assertEquals(ServiceState.RUNNING, lifecycle.state)

        assertTrue(lifecycle.restart() is KrnlResult.Ok)
        assertEquals(ServiceState.RUNNING, lifecycle.state)

        assertTrue(lifecycle.stop() is KrnlResult.Ok)
        assertEquals(ServiceState.STOPPED, lifecycle.state)
    }

    @Test
    fun telemetryControllerRespectsLevelFiltering() {
        val telemetry = TelemetryController(TelemetryLevel.STANDARD)
        assertTrue(telemetry.record("boot", TelemetryLevel.STANDARD))
        assertFalse(telemetry.record("trace", TelemetryLevel.DETAILED))
        assertEquals(1, telemetry.records().size)

        telemetry.setLevel(TelemetryLevel.OFF)
        assertFalse(telemetry.record("boot", TelemetryLevel.STANDARD))
    }

    @Test
    fun serviceRegistryRegistersAndListsOperations() {
        val registry = ServiceRegistry()
        val op = ServiceOperation("sync", "Sync state", TelemetryLevel.STANDARD)
        assertTrue(registry.register(op) is KrnlResult.Ok)
        assertEquals(op, registry.get("sync"))
        assertEquals(1, registry.list().size)
        assertTrue(registry.unregister("sync"))
    }
}
