package com.yuyin.live.ui.music.fragment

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
import com.reslibrarytwo.model.HnMusicListUserModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnMusicBiz
import com.hn.library.ext.toast
import com.yuyin.live.ui.music.adapter.HnMusicSheetBothAdapter
import com.yuyin.live.ui.music.dialog.HnMusicHomeDialog
import com.yuyin.live.ui.music.dialog.HnMusicReportDialog

/**
 * @Author: weijun
 * @Date: 2021/11/15 16:45
 * @Description:
 */
class HnMusicBothFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {

    private lateinit var loadingLayout: HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var rv: RecyclerView
    private val mAdapter by lazy {
        HnMusicSheetBothAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    loadMoreData()
                }
            }
            setOnChildClickListener {
                onAddClickFun { pos, item ->
                    mMusicBiz.musicAddOrDelete(pos, item.music_source_id, mMusicBiz.MUSIC_ADD)
                }
                onReportClickFun { pos, item ->
                    if (mActivity == null || mActivity.isFinishing) {
                        return@onReportClickFun
                    }
                    HnMusicReportDialog.getInstance(item.music_source_id).show(childFragmentManager)
                }
            }
        }
    }

    private val mMusicBiz by lazy { HnMusicBiz(mActivity).apply { setListener(this@HnMusicBothFragment) } }
    private var mPage = 1
    private var mKeyword = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            loadingLayout = findViewById(R.id.loadingLayout)
            mRefresh = findViewById(R.id.mRefresh)
            rv = findViewById(R.id.rv)
        }
        initRefresh()
        initRv()
        getData()
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    if (parentFragment != null && parentFragment is HnMusicHomeDialog) {
                        (parentFragment as HnMusicHomeDialog).clearSearchText()
                    }
                    getData("")
                }
            })
        }
        loadingLayout.let {
            setLoadViewState(HnLoadingLayout.Loading, it)
            it.setOnReloadListener {
                getData("")
            }
            it
        }

    }

    fun getData(keyword: String = "") {
        mKeyword = keyword
        mPage = 1
        mMusicBiz.getMusicCommonList(mPage, mKeyword)
    }

    private fun loadMoreData() {
        mMusicBiz.getMusicCommonList(mPage, mKeyword)
    }

    private fun initRv() {
        rv.apply {
            layoutManager =
                HnLinearLayoutManager(context)
            adapter = mAdapter
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mMusicBiz.MusicListCommon == type) {
            refreshFinish()
            (obj as HnMusicListUserModel?)?.apply {
                val list = d?.list ?: emptyList()
                if (mPage == 1) {
                    mAdapter.setList(list)
                } else if (list.isNotEmpty()) {
                    mAdapter.addData(list)
                }
                showEmptyView()
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        } else if (mMusicBiz.MusicAdd == type) {
            response?.toInt()?.let {
                mAdapter.apply {
                    if (it >= 0 && it < data.size) {
                        data[it].added = "Y"
                        notifyItemChanged(it)

                        if (parentFragment != null && parentFragment is HnMusicHomeDialog) {
                            (parentFragment as HnMusicHomeDialog).musicAddToMySheet(data[it])
                        }
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mMusicBiz.MusicListCommon == type) {
            refreshFinish()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        } else {
            msg?.toast()
        }
    }

    private fun refreshFinish() {
        mRefresh.refreshComplete()
    }

    @Synchronized
    fun showEmptyView() {
        if (mAdapter.data.isEmpty()) {
            loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
        } else {
            loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
        }
        setNetwork(loadingLayout)
    }

    override fun getContentViewId(): Int = R.layout.fragment_music_my

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}
