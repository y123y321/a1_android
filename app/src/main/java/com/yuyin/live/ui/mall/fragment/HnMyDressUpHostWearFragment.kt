package com.yuyin.live.ui.mall.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.SimpleItemAnimator
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnMallListModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnMallBiz
import com.hn.library.ext.toast
import com.yuyin.live.ui.mall.adapter.HnMyDressUpHostWearAdapter

/**
 * @Author: weijun
 * @Date: 2021/9/9 15:07
 * @Description:头饰
 */
class HnMyDressUpHostWearFragment:HnViewPagerBaseFragment(),BaseRequestStateListener {

    private lateinit var mLoadLayout:HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var recyclerView: RecyclerView

    private val mType by lazy { arguments?.getString("type", "") ?: "" }
    private var mPage = 1
    private val mBiz by lazy { HnMallBiz(mActivity).apply { setListener(this@HnMyDressUpHostWearFragment) } }
    private val mAdapter by lazy {
        HnMyDressUpHostWearAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
            setUseListener {
                if (useage_id == it.ornament_id || "Y" == it.expire_flg || mActivity == null || mActivity.isFinishing) return@setUseListener
                mActivity.showDoing("",null)
                when(mType){
                    HnPersonalityTireFragment.HostSeat -> mBiz.editHostFrame(it.ornament_id)
                    HnPersonalityTireFragment.PersonalityEntranceEffects -> mBiz.editUserEntranceEffects(it.ornament_id)
                    else -> mActivity.done()
                }
            }
        }
    }

    private lateinit var mEmptyLayout: View

    override fun getContentViewId(): Int = R.layout.fragment_my_dress_up_host_wear

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            mLoadLayout = findViewById(R.id.loading)
            mRefresh = findViewById(R.id.ptr_refresh)
            recyclerView = findViewById(R.id.recyclerview)
        }
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout)

        /**空数据 */
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, recyclerView.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout = mEmptyLayout.findViewById(R.id.mLoading)
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data))
        mLoadLayout.status = HnLoadingLayout.Empty

        initRefresh()
        initRv()
        getData()
    }

    fun clearDress(){
        if (isAdded && !isDetached){
            when(mType){
                HnPersonalityTireFragment.HostSeat -> mBiz.editHostFrame("0")
                HnPersonalityTireFragment.PersonalityEntranceEffects -> mBiz.editUserEntranceEffects("0")
                else -> mActivity.done()
            }
        }
    }

    private fun initRv() {
        recyclerView.apply {
            try {
                itemAnimator?.changeDuration = 0
                if (itemAnimator is SimpleItemAnimator) {
                    (itemAnimator as SimpleItemAnimator).supportsChangeAnimations = false
                }
            }catch (e: Throwable){
                e.printStackTrace()
            }
            layoutManager = GridLayoutManager(mActivity,2)
            adapter = mAdapter
        }
    }

    private fun getData(){
        mBiz.getMyMallList(mType, mPage)
    }

    private fun initRefresh() {
        mLoadLayout.setOnReloadListener { v: View? ->
            mPage = 1
            getData()
        }
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getData()
                }
            })
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.MallMyDressUpList == type) {
            mRefresh.refreshComplete()
            val model = obj as HnMallListModel?

            model?.d?.apply {
                when(mType){
                    HnPersonalityTireFragment.HostSeat -> user_host_seat?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalityEntranceEffects -> user_entrance_effects?.let { mAdapter.useage_id = it.ornament_id }
                    else -> {}
                }
            }

            if (model == null || model.d == null || model.d.list == null) {

            } else {
                if (mPage == 1) {
                    mAdapter.setList(model.d.list)
                }else{
                    mAdapter.addData(model.d.list)
                }
            }
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }else if (mBiz.MallEditHostFrame == type
                    || mBiz.MallEditUserEntranceEffects == type){
            mActivity.done()
            response?.let {
                mAdapter.useage_id = it
                mAdapter.notifyDataSetChanged()
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.MallMyDressUpList == type) {
            mRefresh.refreshComplete()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }
        msg?.toast()
    }

    companion object{
        fun getInstance():HnMyDressUpHostWearFragment = HnMyDressUpHostWearFragment()
    }

    @Synchronized
    fun showEmptyView() {
        if (mAdapter.data.size < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout)
//            (mEmptyLayout.parent as ViewGroup).removeView(mEmptyLayout)
//            mAdapter.setEmptyView(mEmptyLayout)
        }else{
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}