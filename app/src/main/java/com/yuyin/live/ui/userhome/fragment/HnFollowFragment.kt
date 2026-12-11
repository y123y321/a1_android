package com.yuyin.live.ui.userhome.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.control.HnUserControl
import com.hn.library.control.HnUserControl.OnUserFollowListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnFollowModel
import com.reslibrarytwo.model.HnUserListModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.ui.user.adapter.HnFollowAdapter
import com.yuyin.live.biz.HnUserBiz

/**
 * @Author: weijun
 * @Date: 2021/7/7 11:43
 * @Description:
 */
const val PARAM_FANS_FOLLOW_USER_ID = "PARAM_FANS_FOLLOW_USER_ID"

fun getFollowInstance(userId: String) : HnFollowFragment = HnFollowFragment().apply { arguments = Bundle().apply { putString(PARAM_FANS_FOLLOW_USER_ID, userId) } }

class HnFollowFragment : HnViewPagerBaseFragment(),BaseRequestStateListener {

    private lateinit var mLoadLayout: HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var mRecycler: RecyclerView

    private val mUserBiz by lazy { HnUserBiz(mActivity).apply { setListener(this@HnFollowFragment) } }
    private val mUserId: String by lazy { arguments?.getString("id") ?: "" }
    private var mPage: Int = 1
    private val mAdapter by lazy {
        HnFollowAdapter(mData).apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
            setOnItemChildClickListener { adapter, view, position ->
                if (mActivity == null || position >= adapter.data.size || adapter.data.size <= 0) return@setOnItemChildClickListener
                (adapter.data[position] as HnUserListModel.DBean.ListBean).apply {
                    when (view.id){
                        R.id.mIvHead -> {
                            HnUserHomeActivity.luncher(mActivity, user_id)
                        }
                        R.id.mTvFollow -> {
                            HnUserControl.getInstance().setFollowState(user_id, user_follow_flg, object : OnUserFollowListener {
                                override fun onSuccess(uid: String, state: String, obj: Any) {
                                    if (mActivity == null || mActivity.isFinishing || user_id != uid) return
                                    user_follow_flg = if ("Y" == state) {
                                        "N"
                                    } else {
                                        "Y"
                                    }
                                    adapter.notifyItemChanged(position)
                                    if ("N" == state) {
                                        val model = obj as HnFollowModel
                                        HnUserControl.getInstance().setCollectRoom(mActivity, model.d.room_collect_flg, model.d.room_id)
                                    }
                                }

                                override fun onError(errCode: Int, msg: String) {
                                    if (mActivity == null || mActivity.isFinishing) return
                                    HnToastUtils.showCenterToast( msg)
                                }
                            })
                        }
                    }
                }
            }
        }
    }
    private val mData = ArrayList<HnUserListModel.DBean.ListBean>()
    private var mEmptyLayout: View? = null

    override fun getContentViewId(): Int = R.layout.common_layout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewId(view)
        initEmptyView()
        initRefresh()
        initRv()
        getData()
    }

    private fun initEmptyView() {
        /**空数据 */
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, mRecycler.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout = mEmptyLayout!!.findViewById(R.id.mLoading)
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data))
        mLoadLayout.status = HnLoadingLayout.Empty
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    getData()
                }
            })
        }
        mLoadLayout.apply {
            setLoadViewState(HnLoadingLayout.Loading, this)
            mLoadLayout.setOnReloadListener {
                mPage = 1
                getData()
            }
        }
    }

    private fun initRv() {
        mRecycler.apply {
            layoutManager = HnLinearLayoutManager(
                mActivity,
                LinearLayoutManager.VERTICAL,
                false
            )
            setHasFixedSize(true)
            adapter = mAdapter
        }
    }

    private fun getData(){
        mUserBiz.getUserList(HnUserBiz.UserLocationFollow, null, mPage, null, mUserId)
    }

    private fun initViewId(view: View) {
        mLoadLayout = view.findViewById(R.id.loading)
        mRefresh = view.findViewById(R.id.ptr_refresh)
        mRecycler = view.findViewById(R.id.recyclerview)
        mLoadLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_line_bg))
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity.done()
        if (mUserBiz.UserList == type) {
            refreshFinish()
            val model = obj as HnUserListModel?
            if (model == null || model.d == null || model.d.list == null) {
                showEmptyView()
            } else {
                if (mPage == 1) mData.clear()
                mData.addAll(model.d.list)
                mAdapter.notifyDataSetChanged()
                showEmptyView()
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size)
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity.done()
        if (mUserBiz.UserList == type) {
            HnToastUtils.showCenterToast( msg)
            refreshFinish()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size)
        }
    }

    @Synchronized
    fun showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        if (mData == null || mData.size < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                mEmptyLayout?.let {
                    if (it.parent != null){
                        (it.parent as ViewGroup).removeView(mEmptyLayout)
                    }
                    mAdapter.setEmptyView(it)
                }
            }
        }
        setNetwork(mLoadLayout)
    }

    private fun refreshFinish() {
        mRefresh.refreshComplete()
    }
}