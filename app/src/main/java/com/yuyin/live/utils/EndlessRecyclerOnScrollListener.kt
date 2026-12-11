package com.yuyin.live.utils

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * @ClassName: EndlessRecyclerOnScrollListener
 * @Author: TTKJ-A
 * @Date: 2020/11/17 9:42
 * @Description:
 */
abstract class EndlessRecyclerOnScrollListener : androidx.recyclerview.widget.RecyclerView.OnScrollListener() {
    //标记是否正在向左滑动
    private var isSlidingUpward = false

    override fun onScrollStateChanged(recyclerView: androidx.recyclerview.widget.RecyclerView, newState: Int) {
        super.onScrollStateChanged(recyclerView, newState)
        if (newState == androidx.recyclerview.widget.RecyclerView.SCROLL_STATE_IDLE) {
            (recyclerView.layoutManager as androidx.recyclerview.widget.LinearLayoutManager).apply {
                if (findLastCompletelyVisibleItemPosition() == itemCount - 1) {
                    onScrollEnd()
                }else{
                    onScrollStart()
                }
            }

        }
    }

    override fun onScrolled(recyclerView: androidx.recyclerview.widget.RecyclerView, dx: Int, dy: Int) {
        super.onScrolled(recyclerView, dx, dy)
//        "dx：${dx}，dy：${dy}".logE("******")
        isSlidingUpward = dx > 0
    }

    /**
     * 松手查看
     */
    abstract fun onScrollEnd()
    abstract fun onScrollStart()
}