package com.hn.library.recycler

import android.content.Intent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.RecyclerView
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.hn.library.view.HeadWearTestActivity
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FlowLayoutManagerTest {
    private class CountingAdapter(var count: Int) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        var created = 0
        override fun getItemCount() = count
        override fun onCreateViewHolder(parent: ViewGroup, type: Int): RecyclerView.ViewHolder {
            created++
            return object : RecyclerView.ViewHolder(View(parent.context).apply {
                layoutParams = RecyclerView.LayoutParams(90, 24)
            }) {}
        }
        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) { }
    }

    @Test fun repeatedLayoutsReuseBlindBoxChildren() = withRecycler { recycler, adapter ->
        layout(recycler, 320, 240)
        val createdAfterFirstLayout = adapter.created
        val firstChildren = (0 until recycler.childCount).map { recycler.getChildAt(it) }.toSet()
        repeat(4) { layout(recycler, if (it % 2 == 0) 280 else 320, 240) }
        assertEquals("Unchanged gifts must not inflate again on room layout", createdAfterFirstLayout, adapter.created)
        assertEquals(firstChildren, (0 until recycler.childCount).map { recycler.getChildAt(it) }.toSet())
        assertEquals(adapter.count, recycler.childCount)
    }

    @Test fun scrollAndDataChangesKeepChildrenConsistent() = withRecycler { recycler, adapter ->
        layout(recycler, 320, 60)
        val firstTop = recycler.getChildAt(0).top
        recycler.scrollBy(0, 24)
        assertEquals(firstTop - 24, recycler.getChildAt(0).top)
        assertEquals(adapter.count, recycler.childCount)
        assertEquals(adapter.count, (0 until recycler.childCount).map {
            recycler.getChildAdapterPosition(recycler.getChildAt(it))
        }.toSet().size)

        adapter.count = 4
        adapter.notifyDataSetChanged()
        layout(recycler, 320, 60)
        assertEquals(4, recycler.childCount)
        assertEquals(0, recycler.getChildAt(0).top)
        adapter.count = 0
        adapter.notifyDataSetChanged()
        layout(recycler, 320, 60)
        assertEquals(0, recycler.childCount)
    }

    private fun layout(recycler: RecyclerView, width: Int, height: Int) {
        recycler.requestLayout()
        recycler.measure(View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY))
        recycler.layout(0, 0, width, height)
    }

    private fun withRecycler(test: (RecyclerView, CountingAdapter) -> Unit) {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val activity = instrumentation.startActivitySync(Intent(instrumentation.context,
            HeadWearTestActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) as HeadWearTestActivity
        try {
            instrumentation.runOnMainSync {
                val recycler = RecyclerView(activity)
                val adapter = CountingAdapter(24)
                recycler.itemAnimator = null
                recycler.layoutManager = FlowLayoutManager()
                recycler.adapter = adapter
                activity.container.addView(recycler, FrameLayout.LayoutParams(320, 240))
                test(recycler, adapter)
            }
        } finally {
            instrumentation.runOnMainSync { activity.finish() }
        }
    }
}
