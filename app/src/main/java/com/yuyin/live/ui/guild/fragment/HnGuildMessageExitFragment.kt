package com.yuyin.live.ui.guild.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnDateUtils
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnGuildJoinLogModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.toast
import com.hn.library.fresco.setControllerDefUrl

/**
 * @Author: weijun
 * @Date: 2022/1/12 15:53
 * @Description:
 */
class HnGuildMessageExitFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {

    private lateinit var mLoadLayout: HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var recyclerview: RecyclerView
    private var mPage = 1
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildMessageExitAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
            setOnItemChildClickListener { adapter, view, position ->
                takeIf { position < 0 || position > data.size }?.run { return@setOnItemChildClickListener }
                mActivity?.let { act -> HnUserHomeActivity.luncher(act, data[position].user_id) }
            }
        }
    }
    private val mBiz by lazy { HnGuildBiz().apply { setListener(this@HnGuildMessageExitFragment) } }


    override fun getContentViewId(): Int = R.layout.fragment_guild_msg_exit

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            mLoadLayout = findViewById(R.id.loading)
            mRefresh = findViewById(R.id.ptr_refresh)
            recyclerview = findViewById(R.id.recyclerview)
        }
        mLoadLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout)
        initRefresh()
        initRv()

    }

    private fun initRv() {
        recyclerview.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mAdapter
        }
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getData()
                }
            })
        }
        mLoadLayout.setOnReloadListener {
            mPage = 1
            getData()
        }
    }

    private fun getData() {
        mBiz.exitLog(mPage)
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {  getData()}
    override fun requesting() {}
    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        HnUiUtils.closeRefresh(mRefresh)
        when (type) {
            mBiz.GuildExitLog -> {
                (obj as? HnGuildJoinLogModel)?.d?.apply {
                    if (mPage == 1) {
                        mAdapter.data.clear()
                    }
                    mAdapter.addData(list)
                    HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
                    if (mAdapter.data.isEmpty()) {
                        mLoadLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout)
                    } else {
                        mLoadLayout.setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        HnUiUtils.closeRefresh(mRefresh)
        HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        msg?.toast()
        if (mAdapter.data.isEmpty()) {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout)
        } else {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        }
    }
}

class HnGuildMessageExitAdapter : BaseQuickAdapter<HnGuildJoinLogModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_guild_message_exit), LoadMoreModule {
    override fun convert(holder: BaseViewHolder, item: HnGuildJoinLogModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(user_avatar)
                getView<TextView>(R.id.tvname).apply {
                    text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
                    setCompoundDrawablesWithIntrinsicBounds(0, 0, if (HnConstants.BOY == user_gender) R.drawable.icon_boy_single_community else R.drawable.icon_gril_single_cummunity, 0)
                }
                setText(R.id.tvId, "ID:$user_number")
                setText(R.id.tvPass, "${HnDateUtils.getDateFormat(exit_organization_log_create_time.toLong() * 1000, "MM-dd HH:mm")}")
            }
        }
    }

    init {
        addChildClickViewIds(R.id.mIvHead)
    }
}
