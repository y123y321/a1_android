package com.yuyin.live.ui.mine.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.refresh.PtrHandler
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.yuyin.live.R
import com.yuyin.live.ui.mine.adapter.HnMyActivityCenterAdapter
import com.yuyin.live.biz.HnHomeBiz
import com.yuyin.live.model.HnMyActivityCenterModel
import kotlinx.android.synthetic.main.activity_hn_my_center.*

/**
 * 我的 -> 活动中心
 */
class HnMyActivityCenterActivity : BaseActivity(),BaseRequestStateListener {

    private var mPage = 1
    private val mHomeBiz by lazy {
        HnHomeBiz(this).run {
            setListener(this@HnMyActivityCenterActivity)
            this
        }
    }
    private val mEmptyLayout by lazy {
        LayoutInflater.from(this).inflate(R.layout.empty_data_layout, mRecycler.parent as ViewGroup, false)
                .run {
                    findViewById<HnLoadingLayout>(R.id.mLoading).apply {
                        setEmptyText(HnUiUtils.getString(R.string.now_no_data))
                        status = HnLoadingLayout.Empty
                    }
                    this
                }
    }
    private val mAdapter by lazy {
        HnMyActivityCenterAdapter().run {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getInitData()
                }
            }
            this
        }
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_my_center

    override fun onCreateNew(savedInstanceState: Bundle?) {
        title = "活动中心"
        setShowBack(true)
        setSwipeBackEnable(true)
//        setColorStatue(R.color.white, false)

        initRefresh()
        initRv()

//        BaseDialog(this,
//                DialogBuilder()
//                        .setResId(R.layout.comm_dialog)
//                        .setShowBottomEnable(false)
//        ).apply {
//            setCallBack {
//                it.findViewById<TextView>(R.id.mTvHintContent).text = "拉力赛啦大所到is或都奥所所所所所所所所所所所所所所所所所所所所所所所所所所所所所所"
//                it.findViewById<TextView>(R.id.mTvLeft).onClick { dismissDialog() }
//            }
//            showDialog()
//        }
//        mRefresh.postDelayed({
//            EventBus.getDefault().post(BaseParseModel(BaseParseModel.TYPE_REAL_NAME_DIRECT, "为保障你的资金安全，需进行人脸认证，请确保是你本人操作"))
//            EventBus.getDefault().post(BaseParseModel(BaseParseModel.TYPE_SHOW_ONE_BTN_DIALOG, "尊敬的玩柚用户您好，为更好的维护您的权益，我们近期优化了部分条款，你可前往”我“-”设置“查看更新后的协议全文"))
//        }, 1000)
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.NONE
            setPtrHandler(object : PtrHandler {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    getInitData()
                }

                override fun checkCanDoRefresh(frame: PtrFrameLayout?, content: View?, header: View?): Boolean = true
            })
        }
        mLoadLayout.let {
            setLoadViewState(HnLoadingLayout.Loading, it)
            it.setOnReloadListener { v: View? ->
                mPage = 1
                getInitData()
            }
            it
        }

    }

    private fun initRv() {
        mRecycler.apply {
            setBackgroundColor(ContextCompat.getColor(this@HnMyActivityCenterActivity, R.color.main_color))
            layoutManager = HnLinearLayoutManager(
                this@HnMyActivityCenterActivity,
                LinearLayoutManager.VERTICAL,
                false
            )
            setHasFixedSize(true)
            adapter = mAdapter

        }
    }

    override fun getInitData() {
        mHomeBiz.getActivityCenterData()
    }

    @Synchronized
    fun showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        if (mAdapter.data.size < 1) {
            mEmptyLayout.parent?.let {
                (it as ViewGroup).removeView(mEmptyLayout)
            }
            mAdapter.setEmptyView(mEmptyLayout)
        }
        setNetwork(mLoadLayout)
    }

    private fun refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        if (mHomeBiz.Home_My_Activity_Center == type) {
            refreshFinish()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }
        HnToastUtils.showToastShort(msg)
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        if (mHomeBiz.Home_My_Activity_Center == type){
            refreshFinish()
            (obj as HnMyActivityCenterModel).apply {
                if (d == null || d.list == null || d.list.size <= 0){
                    showEmptyView()
                }else{
                    mAdapter.apply {
                        data.apply {
                            if (mPage == 1){
                                clear()
                            }
                            addAll(d.list)
                        }
                        notifyDataSetChanged()
                        showEmptyView()
                    }

                }
            }
            mAdapter.loadMoreModule.loadMoreEnd(true)
        }
    }

    override fun requesting() {

    }

    companion object{
        fun actionStart(activity: Activity) {
            activity.startActivity(
                    Intent(activity, HnMyActivityCenterActivity::class.java)
            )
        }
    }
}
