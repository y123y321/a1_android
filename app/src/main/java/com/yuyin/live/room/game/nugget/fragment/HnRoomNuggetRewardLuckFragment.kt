package com.yuyin.live.room.game.nugget.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrFrameLayout
import com.yuyin.live.R
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.room.game.nugget.adapter.HnNuggetLuckAdapter
import com.yuyin.live.room.game.nugget.model.HnNuggetRuleConfigModel

/**
 * @Author: weijun
 * @Date: 2021/8/11 18:10
 * @Description:
 */
class HnRoomNuggetRewardLuckFragment : BaseScollFragment() {

    private lateinit var loadingLayout:HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var recyclerview: RecyclerView

    private val mPos by lazy { arguments?.getString("id","0") ?: "0" }

    private val mAdapter by lazy { HnNuggetLuckAdapter("0" == mPos) }

    override fun getContentViewId(): Int = R.layout.common_layout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewId(view)
        loadingLayout.status = HnLoadingLayout.Success
        mRefresh.mode = PtrFrameLayout.Mode.NONE
        initRv()
    }

    fun updateData(mutableList: MutableList<HnNuggetRuleConfigModel.DBean.MiningLuckyRateBean>) {
        mAdapter.setList(mutableList)
    }

    private fun initRv() {
        recyclerview.apply {
            layoutManager = object :GridLayoutManager(context,3){
                override fun canScrollHorizontally(): Boolean = false
            }
            adapter = mAdapter
        }
    }

    private fun initViewId(view: View) {
        view.apply {
            loadingLayout = findViewById(R.id.loading)
            mRefresh = findViewById(R.id.ptr_refresh)
            recyclerview = findViewById(R.id.recyclerview)
        }
    }

    override fun getScrollableView(): View = recyclerview

    companion object{

        fun getInstance():HnRoomNuggetRewardLuckFragment = HnRoomNuggetRewardLuckFragment()
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun pullToRefresh() {}
    override fun refreshComplete() {}
}