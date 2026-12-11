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
import com.hn.library.utils.HnUiUtils
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnGuildJoinLogModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.getResColor
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.hn.library.fresco.setControllerDefUrl
import kotlinx.android.synthetic.main.activity_room.*
import kotlinx.android.synthetic.main.bbs_adapter_community.*

/**
 * @Author: weijun
 * @Date: 2022/1/12 15:53
 * @Description:
 */
class HnGuildMessageJoinFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {

    private lateinit var mLoadLayout: HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var recyclerview: RecyclerView
    private var mPage = 1
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildMessageJoinAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
            setOnItemChildClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= data.size }?.run { return@setOnItemChildClickListener }
                with(data[position]) {
                    if (view.id == R.id.mIvHead) {
                        mActivity?.let { act -> HnUserHomeActivity.luncher(act, data[position].user_id) }
                        return@setOnItemChildClickListener
                    }
                    if (status == "checking") {
                        when (view.id) {
                            R.id.tvPass -> {
                                mBiz.agree(log_id, object : BaseRequestStateListener {
                                    override fun requesting() {}
                                    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                                        if (mActivity == null || mActivity.isFinishing) {
                                            return
                                        }
                                        data[position].status = "pass"
                                        notifyItemChanged(position)
                                    }

                                    override fun requestFail(type: String?, code: Int, msg: String?) {
                                        if (mActivity == null || mActivity.isFinishing) {
                                            return
                                        }
                                        msg?.toast()
                                    }
                                })
                            }
                            R.id.tvRefruse -> {
                                mBiz.refuse(log_id, object : BaseRequestStateListener {
                                    override fun requesting() {}
                                    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                                        if (mActivity == null || mActivity.isFinishing) {
                                            return
                                        }
                                        data[position].status = "not_pass"
                                        notifyItemChanged(position)
                                    }

                                    override fun requestFail(type: String?, code: Int, msg: String?) {
                                        if (mActivity == null || mActivity.isFinishing) {
                                            return
                                        }
                                        msg?.toast()
                                    }
                                })
                            }
                        }
                    }

                }

            }
        }
    }
    private val mBiz by lazy { HnGuildBiz().apply { setListener(this@HnGuildMessageJoinFragment) } }

    override fun getContentViewId(): Int = R.layout.fragment_guild_msg_join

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
        mBiz.joinLog(mPage)
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {
        getData()
    }
    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        when (type) {
            mBiz.GuildjOinLog -> {
                mRefresh.refreshComplete()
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
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
        mRefresh.refreshComplete()
        mLoadLayout.setLoadViewState(HnLoadingLayout.Error, mLoadLayout)
    }
}

class HnGuildMessageJoinAdapter : BaseQuickAdapter<HnGuildJoinLogModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_guild_message_join), LoadMoreModule {
    override fun convert(holder: BaseViewHolder, item: HnGuildJoinLogModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(user_avatar)
                with(getView<TextView>(R.id.tvPass)) {
                    visible(true)
                    when (status) {
                        "checking" -> {
                            text = "通过"
                            background = context.getResDrawable(R.drawable.shape_main_max)
                            setTextColor(context.getResColor(R.color.comm_text_color_white))
                            setGone(R.id.tvRefruse, false)
                        }
                        "pass" -> {
                            text = "已通过"
                            background = context.getResDrawable(R.drawable.shape_main_max_t50)
                            setTextColor(context.getResColor(R.color.comm_text_color_white_t50))
                            setGone(R.id.tvRefruse, true)
                        }
                        "not_pass" -> {
                            text = "已拒绝"
                            background = context.getResDrawable(R.drawable.shape_main_color_border_1_radius_max_t50)
                            setTextColor(context.getResColor(R.color.main_color_theme_tra_50))
                            setGone(R.id.tvRefruse, true)
                        }
                        "invalid" -> {
                            text = "已失效"
                            background = context.getResDrawable(R.drawable.shape_gray_max)
                            setTextColor(context.getResColor(R.color.comm_text_color_white))
                            setGone(R.id.tvRefruse, true)
                        }
                        else -> {
                            visible(false)
                            setGone(R.id.tvRefruse, true)
                        }
                    }
                }

                getView<TextView>(R.id.tvnae).apply {
                    text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
                    setCompoundDrawablesWithIntrinsicBounds(0, 0, if (HnConstants.BOY == user_gender) R.drawable.icon_boy_single_community else R.drawable.icon_gril_single_cummunity, 0)
                }
                setText(R.id.tvID, "ID:$user_number")
            }
        }
    }

    init {
        addChildClickViewIds(R.id.tvPass, R.id.tvRefruse, R.id.mIvHead)
    }
}
