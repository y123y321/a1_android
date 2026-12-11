package com.yuyin.live.room.game.alchemical.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomNoTextLoadMoreView
import com.yuyin.live.R
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnAlchemicalBiz
import com.hn.library.ext.invisible
import com.hn.library.ext.toast
import com.yuyin.live.room.game.alchemical.adapter.HnAlchemicalRecordAdapter
import com.yuyin.live.room.game.alchemical.model.HnAlchemicalRecordModel

/**
 * @Author: weijun
 * @Date: 2021/8/10 14:24
 * @Description:
 */
class HnAlchemicalRecordFragment: BaseScollFragment(),BaseRequestStateListener{

    private val mBiz by lazy { HnAlchemicalBiz().apply { setListener(this@HnAlchemicalRecordFragment) } }
    private val mRoomId by lazy { arguments?.getString("id", "") ?: "" }
    private var mPage = 1

    private lateinit var tvEmptyLayout:TextView
    private lateinit var rvAlchemicalRecord:RecyclerView
    private lateinit var mRefresh: PtrClassicFrameLayout
    private var mEmptyLayout: View? = null
    private var mLoadLayout: HnLoadingLayout? = null

    private val mAdapter by lazy {
        HnAlchemicalRecordAdapter().apply {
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

    override fun getContentViewId(): Int = R.layout.fragment_alchemical_record


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        rvAlchemicalRecord = view.findViewById(R.id.rvAlchemicalRecord)
        mRefresh = view.findViewById(R.id.mRefresh)
        tvEmptyLayout = view.findViewById(R.id.tvEmptyLayout)
        mRefresh.header?.hideLogo()
        initEmptyView()
        initRefresh()
        initRecordRv()
        getRecordData()
    }

    private fun initEmptyView() {
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, rvAlchemicalRecord.parent as ViewGroup, false)
        mEmptyLayout?.let {
            mLoadLayout = it.findViewById(R.id.mLoading)
            mLoadLayout?.setEmptyText("暂时没有记录~")
            mLoadLayout?.setStatus(HnLoadingLayout.Empty)
        }
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getRecordData()
                }
            })
        }
    }

    private fun getRecordData(){
        mBiz.getAlchemicalRecord(mRoomId, mPage)
    }

    private fun loadMoreFinish(b: Boolean) {
        if (b) {
            mAdapter.loadMoreModule.loadMoreComplete()
        } else {
            mAdapter.loadMoreModule.loadMoreEnd(true)
        }
    }

    private fun initRecordRv() {
        rvAlchemicalRecord.apply {
            setHasFixedSize(true)
            layoutManager = HnLinearLayoutManager(
                context,
                LinearLayoutManager.VERTICAL,
                false
            )
            adapter = mAdapter
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.AlchemicalRecord == type){
            refreshComplete()
            (obj as HnAlchemicalRecordModel?)?.d?.apply {

                if (mPage == 1){
                    mAdapter.setList(record)
                }else{
                    mAdapter.addData(record)
                }

                showEmptyView()

                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
            } ?: apply { showEmptyView() }
        }
    }

    private fun showEmptyView(){
        tvEmptyLayout.invisible(mAdapter.data.isEmpty())
        mRefresh.invisible(mAdapter.data.isNotEmpty())
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.AlchemicalRecord == type){
            refreshComplete()
            loadMoreFinish(true)

        }
        msg?.toast()
    }

    companion object{

        fun getInstance(): HnAlchemicalRecordFragment = HnAlchemicalRecordFragment()
    }

    override fun getScrollableView(): View = rvAlchemicalRecord

    override fun pullToRefresh() {

    }

    override fun refreshComplete() {
        mRefresh.refreshComplete()
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}