package com.hn.library.utils

import android.content.ComponentCallbacks2
import com.hn.library.svga.SvgaTaskPriority
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RoomResourcePressureTest {

    @Test
    fun foregroundRecoversTransientPressureAndKeepsVisibleFrames() {
        val pressure = RoomResourcePressure()

        pressure.onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW)
        assertEquals(RoomResourcePressure.State.PRESSURE, pressure.state)
        assertTrue(pressure.shouldLoad(SvgaTaskPriority.VISIBLE))
        assertFalse(pressure.shouldLoad(SvgaTaskPriority.PRELOAD))

        assertEquals(RoomResourcePressure.State.NORMAL, pressure.onForeground(0f))
        assertTrue(pressure.shouldLoad(SvgaTaskPriority.PRELOAD))
    }

    @Test
    fun criticalPressureOnlyKeepsHighPriorityFrames() {
        val pressure = RoomResourcePressure()

        pressure.onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_COMPLETE)
        assertEquals(RoomResourcePressure.State.CRITICAL, pressure.state)
        assertTrue(pressure.shouldLoad(SvgaTaskPriority.CURRENT_USER))
        assertTrue(pressure.shouldLoad(SvgaTaskPriority.ON_SEAT))
        assertFalse(pressure.shouldLoad(SvgaTaskPriority.VISIBLE))

        assertEquals(RoomResourcePressure.State.NORMAL, pressure.onForeground(0f))
        assertTrue(pressure.shouldLoad(SvgaTaskPriority.VISIBLE))
    }

    @Test
    fun uiHiddenDoesNotBecomeCritical() {
        val pressure = RoomResourcePressure()

        pressure.onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN)

        assertEquals(RoomResourcePressure.State.NORMAL, pressure.state)
        assertTrue(pressure.shouldLoad(SvgaTaskPriority.VISIBLE))
    }
}
