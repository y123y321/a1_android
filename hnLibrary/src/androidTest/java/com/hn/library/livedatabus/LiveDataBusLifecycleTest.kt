package com.hn.library.livedatabus

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.Observer
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LiveDataBusLifecycleTest {
    private class Owner : LifecycleOwner {
        val registry = LifecycleRegistry(this)
        override fun getLifecycle() = registry
        init {
            registry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)
            registry.handleLifecycleEvent(Lifecycle.Event.ON_START)
        }
        fun destroy() = registry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    }

    @Test fun destroyedOwnersLeaveNoEntriesAfterRepeatedRoomVisits() = onMain {
        repeat(20) { index ->
            val owner = Owner()
            val first = "leak-test-first-$index"
            val second = "leak-test-second-$index"
            LiveDataBus.with<Int>(first).observeStick(owner, Observer { })
            LiveDataBus.with<Int>(second).observeStick(owner, Observer { })
            owner.destroy()
            assertOwnerRemoved(owner)
            assertFalse(map("eventMap").containsKey(first))
            assertFalse(map("eventMap").containsKey(second))
            assertFalse(map("lifecycleMap").containsKey(first))
        }
    }

    @Test fun destroyingOneOwnerPreservesAnotherOwnersEvents() = onMain {
        val first = Owner()
        val second = Owner()
        val event = LiveDataBus.with<Int>("leak-test-shared")
        val values = mutableListOf<Int>()
        event.observeStick(first, Observer { })
        event.observeStick(second, Observer { values.add(it) })
        first.destroy()
        assertOwnerRemoved(first)
        assertSame(event, LiveDataBus.with<Int>("leak-test-shared"))
        event.setData(7)
        assertEquals(listOf(7), values)
        second.destroy()
        assertOwnerRemoved(second)
        assertFalse(map("eventMap").containsKey("leak-test-shared"))
    }

    @Test fun destroyedOwnerCannotRegisterAgain() = onMain {
        val owner = Owner()
        val event = LiveDataBus.with<Int>("leak-test-destroyed")
        event.observeStick(owner, Observer { })
        owner.destroy()
        event.observeStick(owner, Observer { fail("Destroyed owner received event") })
        event.setData(1)
        assertOwnerRemoved(owner)
        assertFalse(event.hasObservers())
    }

    @Test fun destructionInsideStickyCallbackCleansAllReferences() = onMain {
        val owner = Owner()
        val event = LiveDataBus.with<Int>("leak-test-sticky")
        event.setStickData(1)
        event.observeStick(owner, Observer { owner.destroy() })
        assertOwnerRemoved(owner)
        assertFalse(event.hasObservers())
        assertFalse(map("eventMap").containsKey("leak-test-sticky"))
    }

    private fun assertOwnerRemoved(owner: Owner) {
        assertFalse(map("eventTypeMap").containsKey(owner))
        assertTrue(map("lifecycleMap").values.none { (it as Collection<*>).contains(owner) })
    }

    private fun map(name: String): Map<*, *> = LiveDataBus::class.java.getDeclaredField(name).run {
        isAccessible = true
        get(LiveDataBus) as Map<*, *>
    }

    private fun onMain(test: () -> Unit) =
        InstrumentationRegistry.getInstrumentation().runOnMainSync(test)
}
