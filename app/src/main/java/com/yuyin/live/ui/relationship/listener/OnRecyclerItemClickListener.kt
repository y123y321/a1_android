package com.yuyin.live.ui.relationship.listener

import android.view.GestureDetector
import android.view.MotionEvent
import androidx.core.view.GestureDetectorCompat
import androidx.recyclerview.widget.RecyclerView

/**
 * @Author: weijun
 * @Date: 2021/10/13 17:06
 * @Description:
 */
abstract class OnRecyclerItemClickListener(private val recyclerView: RecyclerView) : RecyclerView.OnItemTouchListener {

    private val mGestureDetector: GestureDetectorCompat

    init {
        mGestureDetector = GestureDetectorCompat(recyclerView.context, ItemTouchHelperGestureListener())
    }

    override fun onInterceptTouchEvent(rv: RecyclerView, e: MotionEvent): Boolean {
        mGestureDetector.onTouchEvent(e)
        return false
    }

    override fun onTouchEvent(rv: RecyclerView, e: MotionEvent) {
        mGestureDetector.onTouchEvent(e)
    }

    override fun onRequestDisallowInterceptTouchEvent(disallowIntercept: Boolean) {}

    private inner class ItemTouchHelperGestureListener : GestureDetector.SimpleOnGestureListener() {
        override fun onSingleTapUp(e: MotionEvent): Boolean {
            recyclerView.findChildViewUnder(e.x, e.y)?.apply {
                onItemClick(recyclerView.getChildViewHolder(this))
            }
            return true
        }

        override fun onLongPress(e: MotionEvent) {
            recyclerView.findChildViewUnder(e.x, e.y)?.apply {
                onItemLongClick(recyclerView.getChildViewHolder(this))
            }
        }
    }

    abstract fun onItemClick(vh: RecyclerView.ViewHolder?)
    abstract fun onItemLongClick(vh: RecyclerView.ViewHolder?)
}