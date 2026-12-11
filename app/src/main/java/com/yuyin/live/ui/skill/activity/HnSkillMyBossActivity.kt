package com.yuyin.live.ui.skill.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.bean.HnChatFriendMsgBean
import com.reslibrarytwo.model.HnSkillMyBossModel
import com.yuyin.live.R
import com.yuyin.live.ui.chat.activity.HnChatActivity
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.ui.skill.adapter.HnSkillMyBossAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.hn.library.ext.toast
import kotlinx.android.synthetic.main.activity_hn_skill_my_boss.*

class HnSkillMyBossActivity : BaseActivity(),BaseRequestStateListener {

    private val mAdapter by lazy {
        HnSkillMyBossAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getInitData()
                }
            }
            setOnItemChildClickListener { adapter, view, position ->
                if (position < 0 || position >= adapter.data.size) return@setOnItemChildClickListener
                (adapter.data[position] as HnSkillMyBossModel.DBean.ListBean?)?.apply {
                    when(view.id){
                        R.id.mIvImg -> HnUserHomeActivity.luncher(this@HnSkillMyBossActivity,user_id)
                        R.id.tvChat -> HnChatActivity.luncher(this@HnSkillMyBossActivity, HnChatFriendMsgBean(user_id, user_avatar, user_nickname), false)
                    }
                }
            }
        }
    }
    private val mBiz by lazy { HnSkillBiz(this).apply { setListener(this@HnSkillMyBossActivity) } }
    private var mPage = 1
    private lateinit var mEmptyLayout: View

    override fun getContentViewId(): Int = R.layout.activity_hn_skill_my_boss

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowBack(true)
        title = "我的老板"

        initEmptyView()
        initRefresh()
        initRv()
    }

    private fun initEmptyView() {
        /**空数据 */
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, mRecycler.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout = mEmptyLayout.findViewById(R.id.mLoading)
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data))
        mLoadLayout.status = HnLoadingLayout.Empty
    }

    private fun initRv() {
        mRecycler?.apply {
            setHasFixedSize(true)
            layoutManager =
                HnLinearLayoutManager(this@HnSkillMyBossActivity)
            adapter = mAdapter
        }
    }

    private fun initRefresh() {
        mRefresh?.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getInitData()
                }
            }
        }
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        mLoadLayout?.apply {
            setOnReloadListener { v: View? ->
                mPage = 1
                getInitData()
            }
        }
    }

    override fun getInitData() {
        mBiz.getMyBossList(mPage)
    }

    companion object{

        fun actionStart(activity: Activity){
            activity.startActivity(Intent(activity, HnSkillMyBossActivity::class.java))
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        if (mBiz.SkillOrderBossList == type){
            (obj as HnSkillMyBossModel?)?.d?.apply {
                if (list.isNotEmpty()){
                    if (mPage == 1){
                        mAdapter.setList(list)
                    }else{
                        mAdapter.addData(list)
                    }
                    mAdapter.loadMoreModule.loadMoreComplete()
                }else{
                    mAdapter.loadMoreModule.loadMoreEnd(false)
                }
                mLoadLayout?.let { HnUiUtils.showEmptyView(it, mAdapter.data.size, mAdapter, mEmptyLayout) }
                showEmptyView()
            } ?.apply { showEmptyView() }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        if (mBiz.SkillOrderBossList == type){
            mAdapter.loadMoreModule.loadMoreComplete()
            refreshFinish()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }
        msg?.toast()
    }

    @Synchronized
    fun showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        if (mAdapter.data.size < 1) {
            (mEmptyLayout.parent as ViewGroup?)?.removeView(mEmptyLayout)
            mAdapter.setEmptyView(mEmptyLayout)
        }
        setNetwork(mLoadLayout)
    }


    private fun refreshFinish() {
        mRefresh?.refreshComplete()
    }
}
