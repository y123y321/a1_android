package com.yuyin.live.ui.music.dialog

import android.annotation.SuppressLint
import android.text.TextUtils
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.writelog.HnWriteLogSDCard
import com.orhanobut.hawk.Hawk
import com.reslibrarytwo.model.HnMusicListUserModel
import com.tbruyelle.rxpermissions2.RxPermissions
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.yuyin.live.biz.HnMusicBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.toast
import com.yuyin.live.ui.music.adapter.HnMusicSheetMyChooseAdapter
import com.yuyin.live.room.TtRoomConstans
import io.reactivex.functions.Consumer

/**
 * @Author: weijun
 * @Date: 2021/11/22 14:34
 * @Description:
 */
class HnMusicChooseFromMyDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val TAG = HnMusicChooseFromMyDialog::class.java.simpleName

    private lateinit var loadingLayout: HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var rv: RecyclerView

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnMusicSheetMyChooseAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                if (position < 0 || position >= data.size) {
                    return@setOnItemClickListener
                }
                data[position].apply {
                    if (TextUtils.isEmpty(local_path)) {
                        "当前歌曲还没有下载哦~".toast()
                    } else {
                        listener.onSelect(this, position)
                        dismissAllowingStateLoss()
                    }
                }
            }
        }
    }

    private val mMusicBiz by lazy { HnMusicBiz(mActivity).apply { setListener(this@HnMusicChooseFromMyDialog) } }
    private var mPage = 1
    private val MUSIC_PREFIX = "music_"
    private val mCacheMap by lazy(LazyThreadSafetyMode.NONE) {
        if (Hawk.contains(TtRoomConstans.MUSIC_NEW_DATA)) {
            Hawk.get(TtRoomConstans.MUSIC_NEW_DATA) as HashMap<String, String>
        } else {
            HashMap<String, String>()
        }
    }

    override fun initView(rootView: View?) {
        rootView?.apply {
            loadingLayout = findViewById(R.id.loadingLayout)
            mRefresh = findViewById(R.id.mRefresh)
            rv = findViewById(R.id.rv)
            initRefresh()
            initRv()
            initLocalMusic()
        }
    }

    override fun requesting() {

    }

    @SuppressLint("CheckResult")
    private fun initLocalMusic() {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        RxPermissions(this)
                .request(Permission.READ_EXTERNAL_STORAGE)
                .subscribe(Consumer() { granted ->
                    if (mActivity == null || mActivity.isFinishing) {
                        return@Consumer
                    }
                    if (granted) {
                        getData()
                    } else {
                        "需要获取权限才能使用该功能哦~".toast()
                        if (parentFragment != null && parentFragment is HnMusicHomeDialog) {
                            (parentFragment as HnMusicHomeDialog).killMySelf()
                        }
                    }
                })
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
        loadingLayout.let {
            it.setLoadViewState(HnLoadingLayout.Loading, it)
            it.setOnReloadListener {
                mPage = 1
                getData()
            }
            it
        }

    }

    private fun getData() {
        mMusicBiz.getMusicUserList(mPage)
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
        if (mMusicBiz.MusicListUser == type) {
            refreshFinish()
            (obj as HnMusicListUserModel?)?.apply {
                if (d == null || d.list == null || d.list.isEmpty()) {
                    showEmptyView()
                } else {
                    try {
                        d.list.forEachIndexed { index, it ->
                            it.playGifStatus = mAdapter.PLAY_STATUS_STOP

                            if (mCacheMap.containsKey("$MUSIC_PREFIX${it.music_source_id}")) {
                                it.local_path = mCacheMap["$MUSIC_PREFIX${it.music_source_id}"]
                                mAdapter.apply {
                                    if (currentPlayPos == index) {
                                        it.tag = mAdapter.STATUS_PAUSE
                                    } else {
                                        it.tag = mAdapter.STATUS_DOWNLOAD_FINISH
                                    }
                                }
                            } else {
                                it.tag = ""
                            }
                        }
                    } catch (e: Exception) {
                        HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("MusicListUser：").append(e.message).toString())
                    }
                    mAdapter.apply {
                        if (mPage == 1) {
                            setList(d.list)
                        } else {
                            addData(d.list)
                        }
                        showEmptyView()
                    }
                }
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mMusicBiz.MusicListUser == type) {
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
    }

    companion object {
        fun getInstance(): HnMusicChooseFromMyDialog =
                HnMusicChooseFromMyDialog(
                        DialogBuilder()
                                .setShowBottomEnable(true)
                                .setHeight(400)
                                .setResId(R.layout.dialog_music_choose_from_my)
                )
    }

    interface OnItemSelectListener {
        fun onSelect(model: HnMusicListUserModel.DBean.ListBean, pos: Int)
    }

    private lateinit var listener: OnItemSelectListener
    fun setListener(listener: Builder.() -> Unit): HnMusicChooseFromMyDialog {
        this.listener = Builder().apply { listener() }
        return this
    }

    inner class Builder : OnItemSelectListener {
        private lateinit var onSelectVal: (model: HnMusicListUserModel.DBean.ListBean, pos: Int) -> Unit
        override fun onSelect(model: HnMusicListUserModel.DBean.ListBean, pos: Int) {
            onSelectVal.invoke(model, pos)
        }

        fun onSelectFun(listener: (model: HnMusicListUserModel.DBean.ListBean, pos: Int) -> Unit) {
            onSelectVal = listener
        }
    }
}