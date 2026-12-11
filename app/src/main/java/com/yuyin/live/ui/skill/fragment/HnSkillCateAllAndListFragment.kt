package com.yuyin.live.ui.skill.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnSkillUserListModel
import com.yuyin.live.R
import com.yuyin.live.ui.skill.activity.SkillCateAllAndListActivity
import com.yuyin.live.ui.skill.adapter.HnSkillCateUserAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.hn.library.ext.toast

/**
 * @Author: weijun
 * @Date: 2022/1/20 15:26
 * @Description:
 */
class HnSkillCateAllAndListFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {

    override fun getContentViewId(): Int = R.layout.common_layout

    private val mSkillBiz by lazy { HnSkillBiz().apply { setListener(this@HnSkillCateAllAndListFragment) } }
    private lateinit var loading: HnLoadingLayout
    private lateinit var ptr_refresh: PtrClassicFrameLayout
    private lateinit var recyclerview: RecyclerView
    var mPage = 1
    private val mSkillAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnSkillCateUserAdapter(arrayListOf(), false).apply {
            loadMoreModule.apply {
                preLoadNumber = 3
                loadMoreView = CustomLoadMoreView()
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
        }
    }
    private var mEmptyLayout: View? = null

    var mRefreshFlg = false

    private val mCateId by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString("id") ?: "" }

    private fun getData() {
        (mActivity as? SkillCateAllAndListActivity)?.apply {
            mSkillBiz.getSkillUserList(mCateId, mPage, mSelectLv, mSelectSex, mSelectOther, false)
        }
    }

    fun refreshPage() {
        getData()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(view) {
            loading = findViewById(R.id.loading)
            ptr_refresh = findViewById(R.id.ptr_refresh)
            recyclerview = findViewById(R.id.recyclerview)
        }

        /**空数据 */
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, recyclerview.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout? = mEmptyLayout?.findViewById(R.id.mLoading)
        mEmptyLayout?.setBackgroundColor(androidx.core.content.ContextCompat.getColor(mActivity, R.color.main_item_bg))
        mLoadLayout?.setEmptyText(HnUiUtils.getString(R.string.now_no_data))
        mLoadLayout?.status = HnLoadingLayout.Empty

        loading.setLoadViewState(HnLoadingLayout.Loading, loading)

        ptr_refresh.mode = PtrFrameLayout.Mode.REFRESH
        ptr_refresh.setPtrHandler(object : PtrDefaultHandler() {
            override fun onRefreshBegin(frame: PtrFrameLayout) {
                mPage = 1
                getData()
            }
        })

        initRv()
        getData()
    }

    private fun initRv() {
        recyclerview.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mSkillAdapter
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        when (type) {
            mSkillBiz.SkillUserList -> {
                HnUiUtils.closeRefresh(ptr_refresh)
                (obj as? HnSkillUserListModel)?.d?.apply {
                    if (mPage == 1) {
                        mSkillAdapter.data.clear()
                    }
                    if (list.isEmpty()) {
                        loadSuccess(false)
                        mSkillAdapter.notifyDataSetChanged()
                        return@apply
                    }
                    mSkillAdapter.addData(list)
                    loadSuccess("N" != next_page)
                }
                HnUiUtils.showEmptyView(loading, mSkillAdapter.data.size, mSkillAdapter, mEmptyLayout)
                if (mPage == 1 && mSkillAdapter.data.size > 0) {
                    recyclerview.smoothScrollToPosition(0)
                }
            }
        }
    }

    private fun loadSuccess(canLoadMore: Boolean) {
        try {
            if (mSkillAdapter == null) return
            if (!canLoadMore) {
                mSkillAdapter.loadMoreModule.loadMoreEnd(false)
            } else {
                mSkillAdapter.loadMoreModule.loadMoreComplete()
            }
        } catch (e: Exception) {
        }
    }

    override fun onHiddenChanged(hidden: Boolean) {
        super.onHiddenChanged(hidden)
        if (hidden) {
            mSkillAdapter.setPlayingStop()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        HnUiUtils.closeRefresh(ptr_refresh)
        msg?.toast()
        loading.setLoadViewState(HnLoadingLayout.Empty, loading)
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}