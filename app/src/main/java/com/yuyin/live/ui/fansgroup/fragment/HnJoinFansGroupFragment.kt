package com.yuyin.live.ui.fansgroup.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.refresh.PtrHandler
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnFansGroupUserJoinModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnFansGroupBiz
import com.hn.library.ext.no
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes
import com.yuyin.live.ui.fansgroup.adapter.HnJoinFansGroupAdapter

/**
 * @Author: weijun
 * @Date: 2021/5/24 16:05
 * @Description:我加入的粉丝团
 */
class HnJoinFansGroupFragment: BaseScollFragment(),BaseRequestStateListener {

    private val mFansBiz by lazy { HnFansGroupBiz(mActivity).apply { setListener(this@HnJoinFansGroupFragment) } }
    private lateinit var rvFansList:RecyclerView
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var mHnLoadingLayout: HnLoadingLayout
    private lateinit var mEmptyLayout:View

    private val mAdapter by lazy {
        HnJoinFansGroupAdapter().apply {
            setOnItemClickListener { _, _, position ->
                (mActivity == null || position >= data.size).no {
                    HnUserHomeActivity.luncher(mActivity, data[position].user_id)
                }
            }
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
        }
    }
    private var mPage = 1

    override fun getContentViewId(): Int = R.layout.fragment_join_fans_group
    override fun getScrollableView(): View = mRefresh

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        rvFansList = view.findViewById(R.id.rvFansList)
        mRefresh = view.findViewById(R.id.mRefresh)
        mHnLoadingLayout = view.findViewById(R.id.loading)
        mHnLoadingLayout.status = HnLoadingLayout.Loading
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrHandler {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    getData()
                }

                override fun checkCanDoRefresh(frame: PtrFrameLayout?, content: View?, header: View?): Boolean = true
            })
        }

        rvFansList.apply {
            layoutManager =
                HnLinearLayoutManager(context)
            adapter = mAdapter
        }

        initEmptyView()
        getData()

    }

    private fun initEmptyView() {
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, rvFansList.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout = mEmptyLayout.findViewById(R.id.mLoading)
        mLoadLayout.setEmptyText("这片荒土什么也没有~")
        mLoadLayout.status = HnLoadingLayout.Empty
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun refreshComplete() {}
    override fun requesting() {}

    private fun getData(){
        mFansBiz.getUserJoinFansGroup(HnUserControl.getInstance().userId, mPage)
    }

    override fun pullToRefresh() {
        getData()
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (mActivity == null || mActivity.isFinishing).no{
            (mFansBiz.UserJoinFansGroup == type).yes {
                mRefresh.refreshComplete()
                (obj as HnFansGroupUserJoinModel?)?.d?.apply {
                    mAdapter.apply {
                        (mPage == 1).yes {
                            setList(list)
                        }.otherwise {
                            addData(list)
                        }
                        HnUiUtils.setRefreshMode(mAdapter, mPage, 20, data.size)
                    }
                }
                HnUiUtils.showEmptyView(mHnLoadingLayout, mAdapter.data.size, mAdapter, mEmptyLayout)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (mActivity == null || mActivity.isFinishing).no{
            mRefresh.refreshComplete()
            (TextUtils.isEmpty(msg)).no { HnToastUtils.showBottomToast(msg) }
            HnUiUtils.showEmptyView(mHnLoadingLayout, mAdapter.data.size, mAdapter, mEmptyLayout)
        }
    }
}