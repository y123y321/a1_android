package com.hn.library.recycler

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Recycler
import com.hn.library.utils.HnUtils

/**
 * @Author: weijun
 * @Date: 2021/9/10 17:23
 * @Description:
 */
class HnLinearLayoutCardManager : LinearLayoutManager {

    private var mContext:Context ?= null

    constructor(context: Context?) : super(context)
    constructor(context: Context?, orientation: Int, reverseLayout: Boolean) : super(context, orientation, reverseLayout){
        mContext = context
    }
    constructor(context: Context?, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(context, attrs, defStyleAttr, defStyleRes)

    override fun onLayoutChildren(recycler: Recycler?, state: RecyclerView.State?) {
        try {
            super.onLayoutChildren(recycler, state)

            recycler?.let {
                detachAndScrapAttachedViews(it)
                for (i in 0 until itemCount) {
                    val child: View = it.getViewForPosition(i)
                    addView(child)
                    measureChildWithMargins(child, 0, 0)
                    val width = getDecoratedMeasuredWidth(child)
                    val height = getDecoratedMeasuredHeight(child)
//                    layoutDecorated(child, 0, 0, width, height)
                    when(i){
                        0 -> layoutDecorated(child, 0, 16.toPx(), width, height)
                        1 -> layoutDecorated(child, 8.toPx(), 8.toPx(), width - 8.toPx(), height - 8.toPx())
                        2 -> layoutDecorated(child, 16.toPx(), 0, width - 16.toPx(), height)
                        else -> {}
                    }
                    if (i < itemCount - 1) {
                        child.scaleX = 0.8f
                        child.scaleY = 0.8f
                    }
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
        } catch (ignored: Error) {
            ignored.printStackTrace()
        }
    }

    override fun scrollVerticallyBy(dy: Int, recycler: Recycler?, state: RecyclerView.State?): Int {
        try {
            return super.scrollVerticallyBy(dy, recycler, state)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return 0
    }

    private fun Int.toPx():Int{
        var res = 0
        mContext?.let {
            res = HnUtils.dp2px(it.resources,this.toFloat()).toInt()
        }
        return res
    }

}

