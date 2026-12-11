package com.yuyin.live.room.game.turntable

import android.view.View
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomNoTextLoadMoreView
import com.yuyin.live.R
import com.yuyin.live.biz.HnTurntableBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.adapter.HnTurntableRewardRecordAdapter
import com.yuyin.live.room.game.turntable.model.HnTurntableRewardRecordModel

/**
 * @Author: weijun
 * @Date: 2021/9/3 17:37
 * @Description:我的获奖记录
 */
class HnTurntableRecordLogDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableRecordLogDialog) } }
    private var mPage = 1

    private lateinit var mRefresh: PtrClassicFrameLayout

    private val mAdapter by lazy {
        HnTurntableRewardRecordAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomNoTextLoadMoreView()
                preLoadNumber = 0
                setOnLoadMoreListener {
                    mPage += 1
                    getRecordData()
                }
            }
        }
    }

    override fun initView(rootView: View?) {
        rootView?.apply {
            mRefresh = findViewById(R.id.mRefresh)
            findViewById<ImageView>(R.id.ivTitle).onClick { dismissAllowingStateLoss() }
            findViewById<RecyclerView>(R.id.rvRecord).apply {
                layoutManager =
                    HnLinearLayoutManager(mActivity)
                adapter = mAdapter
            }
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
        }

        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getRecordData()
                }
            })
        }

        getRecordData()
    }

    private fun getRecordData(){
        mBiz.turntableRewardRecord(mPage)
    }

    companion object{
        fun getInstance():HnTurntableRecordLogDialog =
                HnTurntableRecordLogDialog(
                        DialogBuilder()
                                .setHeight(448)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_turntable_reward_record)

                )
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.TurntableRewardRecord == type){
            refreshComplete()
            (obj as HnTurntableRewardRecordModel?)?.d?.apply {
                list?.let{
                    if (it.isNotEmpty()){
                        if (mPage == 1){
                            mAdapter.setList(it)
                        }else{
                            mAdapter.addData(it)
                        }
                    }
                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
            }
        }
    }

    private fun loadMoreFinish(b: Boolean) {
        if (b) {
            mAdapter.loadMoreModule.loadMoreComplete()
        } else {
            mAdapter.loadMoreModule.loadMoreEnd(true)
        }
    }

    private fun refreshComplete() {
        mRefresh.refreshComplete()
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.TurntableRewardRecord == type){
            refreshComplete()
            loadMoreFinish(true)
        }
        msg?.toast()
    }
}