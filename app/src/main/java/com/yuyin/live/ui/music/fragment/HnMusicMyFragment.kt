package com.yuyin.live.ui.music.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.dialog.CommDialog
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.pop.HorizontalPosition
import com.hn.library.pop.SmartPopupWindow
import com.hn.library.pop.VerticalPosition
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.writelog.HnWriteLogSDCard
import com.orhanobut.hawk.Hawk
import com.reslibrarytwo.bean.HnMediaFileInfo
import com.reslibrarytwo.model.HnMusicListUserModel
import com.tbruyelle.rxpermissions2.RxPermissions
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.yuyin.live.biz.HnMusicBiz
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.ui.music.HnMusicUploadManager
import com.yuyin.live.ui.music.adapter.HnMusicSheetMyAdapter
import com.yuyin.live.ui.music.dialog.HnMusicHomeDialog
import com.yuyin.live.ui.music.dialog.HnMusicReportDialog
import com.yuyin.live.room.TtRoomConstans
import com.yuyin.live.room.music.util.ZegoMusicPlayCallback
import com.yuyin.live.room.music.util.ZegoMusicPlayContans
import com.yuyin.live.room.music.util.ZegoMusicPlayer
import com.yuyin.live.room.music.util.ZegoResultCode
import io.reactivex.functions.Consumer
import java.io.File
import java.util.*
import kotlin.collections.HashMap

/**
 * @Author: weijun
 * @Date: 2021/11/15 16:45
 * @Description:
 */
class HnMusicMyFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {

    private val TAG = HnMusicMyFragment::class.java.simpleName

    private val mRootDownloadPath = HnUiUtils.getContext().getExternalFilesDir(null).toString() + "/download/"

    private lateinit var loadingLayout: HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var rv: RecyclerView
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnMusicSheetMyAdapter().apply {
//            loadMoreModule.apply {
//                loadMoreView = CustomLoadMoreView()
//                preLoadNumber = 6
//                setOnLoadMoreListener {
//                    mPage += 1
//                    getData()
//                }
//            }
            setOnMusicItemClickListener {
                onDownloadClickFun { pos, item ->
                    checkUserPermissions(pos, item)
                }
                onMoreClickFun { view, pos, item ->
                    if (mActivity == null || mActivity.isFinishing) {
                        return@onMoreClickFun
                    }
                    mCurrentItem = item
                    mCurrentPos = pos
                    rv.apply {
                        mMoreWindow?.apply {
                            if (layoutManager != null && layoutManager is LinearLayoutManager && ((layoutManager as LinearLayoutManager).findLastVisibleItemPosition() == pos || (layoutManager as LinearLayoutManager).findLastCompletelyVisibleItemPosition() == pos)) {
                                contentView?.findViewById<LinearLayout>(R.id.llRoot)?.background = mActivity.getResDrawable(R.drawable.icon_third_bg_reserve)
                                showAtAnchorView(view, VerticalPosition.ABOVE, HorizontalPosition.CENTER)
                            } else {
                                contentView?.findViewById<LinearLayout>(R.id.llRoot)?.background = mActivity.getResDrawable(R.drawable.icon_third_bg)
                                showAtAnchorView(view, VerticalPosition.BELOW, HorizontalPosition.CENTER)
                            }
                        }
                    }
                }
            }
            setOnItemClickListener { adapter, view, position ->
                if (position < 0 || position >= data.size) {
                    return@setOnItemClickListener
                }
                onMusicItemClick(position, data[position])
            }
        }
    }

    private var mClickTime: Long = 0

    private val mMusicBiz by lazy { HnMusicBiz(mActivity).apply { setListener(this@HnMusicMyFragment) } }
    private var mPage = 1

    private val mMusicPlayer by lazy {
        ZegoMusicPlayer.getInstance().apply {
            setOnPlayFinishListener(object : ZegoMusicPlayer.OnPlayFinishListener {
                override fun onPlayFinish(pos: Int, resId: String?) {
                    musicFinish(pos, resId)
                }

                override fun onPlayStart(pos: Int, resId: String?) {
                    musicStart(pos)
                }

                override fun onPlayPause(pos: Int, resId: String?) {
                    musicPause()
                }
            })
            addMusicPlayCallback(object : ZegoMusicPlayCallback {
                override fun onMusicPlayStateChange(var1: HnMediaFileInfo?, var2: Int, var3: ZegoResultCode?) {}
                override fun onMusicSeekTo(var1: Long) {}
                override fun onSoundEffectStart(var1: HnMediaFileInfo?) {}
                override fun onMusicPlayProgress(mPlayedIndex: Int, currentPosition: Long, duration: Long) {
//                    HnLogUtils.e(TAG, "$currentPosition,$duration")
                    if (parentFragment != null && parentFragment is HnMusicHomeDialog) {
                        (parentFragment as HnMusicHomeDialog).setMusicProgress((currentPosition / 1000).toInt(), (duration / 1000).toInt())
                    }
                }
            })
        }
    }

    private val MUSIC_PREFIX = "music_"
    private val mCacheMap by lazy(LazyThreadSafetyMode.NONE) {
        if (Hawk.contains(TtRoomConstans.MUSIC_NEW_DATA)) {
            Hawk.get(TtRoomConstans.MUSIC_NEW_DATA) as HashMap<String, String>
        } else {
            HashMap<String, String>()
        }
    }

    private var mCurrentItem: HnMusicListUserModel.DBean.ListBean? = null
    private var mCurrentPos: Int = -99
    private val mMoreWindow by lazy(LazyThreadSafetyMode.NONE) {
        SmartPopupWindow.Builder
                .build(mActivity, View.inflate(context, R.layout.pop_music_private, null)?.apply {
                    findViewById<TextView>(R.id.tvDelete)?.onClick {
                        mCurrentItem?.let {
                            showCommDeleteDialog(it, mCurrentPos)
                        }
                        dismissMoreWindow()
                    }
                    findViewById<TextView>(R.id.tvReport)?.onClick {
                        mCurrentItem?.let { HnMusicReportDialog.getInstance(it.music_source_id).show(childFragmentManager) }
                        dismissMoreWindow()
                    }
                })
                .setAlpha(1.0f)
                .setSize(HnDimenUtil.dp2px(HnUiUtils.getContext(), 96f), HnDimenUtil.dp2px(HnUiUtils.getContext(), 110f))
                .setOutsideTouchDismiss(true)
                .createPopupWindow()
    }

    private fun dismissMoreWindow() {
        mMoreWindow?.dismiss()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            loadingLayout = findViewById(R.id.loadingLayout)
            mRefresh = findViewById(R.id.mRefresh)
            rv = findViewById(R.id.rv)
        }
        initRefresh()
        initRv()
        initLocalMusic()
    }

    private fun musicPause() {
        try {
            mAdapter.musicPause()
            updatePlayStatus(false)
        } catch (e: Exception) {
            HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("mMusicPlayer onPlayPause：").append(e.message).toString())
        }
    }

    private fun musicStart(pos: Int) {
        try {
            mAdapter.playMusicByPosition(pos)
            updatePlayStatus(true)
            rv.scrollToPosition(pos)
        } catch (e: Exception) {
            HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("mMusicPlayer onPlayStart：").append(e.message).toString())
        }
    }

    private val mRandom by lazy(LazyThreadSafetyMode.NONE) { Random() }

    private fun musicFinish(pos: Int, resId: String?) {
        try {
            HnLogUtils.e(TAG, "播放完成，当前播放模式：${mMusicPlayer.playMode}")
            when (mMusicPlayer.playMode) {
                ZegoMusicPlayContans.RANDOM -> {
                    playRandom(pos)
                }
                ZegoMusicPlayContans.LOOP -> {
                    playNextMusicLoop(false)
                }
                ZegoMusicPlayContans.REPEAT -> {
                    if (mAdapter.currentPlayPos >= 0 && mAdapter.currentPlayPos < mAdapter.data.size) {
                        checkLocalFileExit(mAdapter.currentPlayPos, mAdapter.data[pos])
                    }
                }
                ZegoMusicPlayContans.LIST_LOOP -> {
                    playNextMusicLoop(true)
                }
            }
//            mAdapter.musicPause()
//            updatePlayStatus(false)
        } catch (e: Exception) {
            HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("mMusicPlayer onPlayFinish：").append(e.message).toString())
        }
    }

    private fun playMusicCheckExit(position: Int, listBean: HnMusicListUserModel.DBean.ListBean) {
        if (TextUtils.isEmpty(listBean.local_path)) {
            showDownloadConfirmDialog(position, listBean, "该歌曲还未下载，是否立即下载？")
        } else {
            checkLocalFileExit(position, listBean)
        }
    }

    private fun playNextMusicLoop(loop: Boolean) {
        mAdapter.apply {
            if (data.isNotEmpty() && currentPlayPos >= 0 && currentPlayPos < data.size) {
                try {
                    var pos = currentPlayPos
                    pos++
                    if (pos >= data.size) {
                        if (loop) {
                            pos = 0
                        } else {
                            mMusicPlayer.stop()
                            return@apply
                        }
                    }
                    if (TextUtils.isEmpty(data[pos].local_path)) {
                        mMusicPlayer.stop()
                    } else {
                        checkLocalFileExit(pos, data[pos])
                    }
//                    playMusicCheckExit(pos, data[pos])
                } catch (e: Exception) {
                    HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("playNextMusic：").append(e.message).toString())
                }
            }
        }
    }

    private fun playRandom(pos: Int) {
        with(mAdapter) {
            var index = mRandom.nextInt(data.size)
            if (index == currentPlayPos || index == pos) {
                index++
            }
            if (index < 0 || index >= data.size) {
                index = 0
            }
            if (TextUtils.isEmpty(data[index].local_path)) {
//                checkUserPermissions(index, data[index],true)
//                showDownloadConfirmDialog(pos, data[pos], "该歌曲还未下载，是否立即下载？")
                mMusicPlayer.stop()
            } else {
                checkLocalFileExit(index, data[index])
            }
        }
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
                        scanMusic()
                    } else {
                        "需要获取权限才能使用该功能哦~".toast()
                        if (parentFragment != null && parentFragment is HnMusicHomeDialog) {
                            (parentFragment as HnMusicHomeDialog).killMySelf()
                        }
                    }
                })
    }

    private fun scanMusic() {
        getData()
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
            setLoadViewState(HnLoadingLayout.Loading, it)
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

                            mMusicPlayer?.let { mp ->
                                if (mp.currentResId.isNullOrEmpty()) {
                                    it.playGifStatus = mAdapter.PLAY_STATUS_STOP
                                } else {
                                    if (it.music_source_id == mp.currentResId) {
                                        mAdapter.currentPlayPos = index
                                        mp.currentPos = index
                                        it.playGifStatus = mAdapter.PLAY_STATUS_PLAYING
                                    } else {
                                        it.playGifStatus = mAdapter.PLAY_STATUS_STOP
                                    }
                                }

                                if (mCacheMap.containsKey("$MUSIC_PREFIX${it.music_source_id}")) {
                                    it.local_path = mCacheMap["$MUSIC_PREFIX${it.music_source_id}"]
                                    mAdapter.apply {
                                        if (currentPlayPos == index) {
                                            when {
                                                mp.isPlaying -> {
                                                    //rv.scrollToPosition(index)
                                                    it.tag = mAdapter.STATUS_PLAYING
                                                }
                                                mp.isPaused -> {
                                                    it.tag = mAdapter.STATUS_PAUSE
                                                    it.playGifStatus = mAdapter.PLAY_STATUS_PAUSE
                                                }
                                                else -> {
                                                    it.tag = mAdapter.STATUS_PAUSE
                                                }
                                            }
                                        } else {
                                            it.tag = mAdapter.STATUS_DOWNLOAD_FINISH
                                        }
                                    }

                                } else {
                                    it.tag = ""
                                }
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
        } else if (mMusicBiz.MusicAdd == type) {
            try {
                response?.toInt()?.let { pos ->
                    mAdapter.apply {
                        if (pos >= 0 && pos < data.size) {
                            mCacheMap.remove("$MUSIC_PREFIX${data[pos].music_source_id}")
                            mMusicPlayer?.apply {
                                if (currentPlayPos != pos && currentPlayPos >= 0) {
                                    if (currentPlayPos > pos) {
                                        currentPlayPos--
                                    }
                                }
                            }

                            if (!data[pos].local_path.isNullOrEmpty()) {
                                File(data[pos].local_path).apply {
                                    if (exists()) {
                                        delete()
                                    }
                                }
                            }

                            removeAt(pos)
                            showEmptyView()

                            mMusicPlayer?.apply {
                                if (data.isEmpty()){
                                    stop()
                                    updatePlayStatus(false)
                                }
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("MusicDelete：").append(e.message).toString())
            }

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
        setNetwork(loadingLayout)
    }

    @Synchronized
    fun addMusicToTop(listBean: HnMusicListUserModel.DBean.ListBean) {
        mAdapter.addData(0, listBean.apply {
            if (mCacheMap.containsKey("$MUSIC_PREFIX${music_source_id}")) {
                local_path = mCacheMap["$MUSIC_PREFIX${music_source_id}"]
                tag = mAdapter.STATUS_PAUSE
            } else {
                tag = ""
            }
            playGifStatus = mAdapter.PLAY_STATUS_STOP
        })
        showEmptyView()
        mMusicPlayer?.apply {
            if (isPlaying || isPaused) {
                if (mAdapter.currentPlayPos >= 0) {
                    mAdapter.currentPlayPos++
                }
            }
        }
    }

    @SuppressLint("CheckResult")
    private fun checkUserPermissions(pos: Int, item: HnMusicListUserModel.DBean.ListBean, isPlay: Boolean = false) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (TextUtils.isEmpty(item.music_source_url) || !item.music_source_url.startsWith("http")) {
            return
        }
        if (!TextUtils.isEmpty(item.local_path) && File(item.local_path).exists()) {
            onMusicItemClick(pos, item)
            return
        }
        RxPermissions(this)
                .request(Permission.WRITE_EXTERNAL_STORAGE)
                .subscribe(Consumer() { granted ->
                    if (mActivity == null || mActivity.isFinishing) {
                        return@Consumer
                    }
                    if (granted) {
                        downLoadMusic(pos, item, isPlay)
                    } else {
                        "需要同意权限才能下载歌曲哦~".toast()
                    }
                })
    }

    private fun downLoadMusic(pos: Int, item: HnMusicListUserModel.DBean.ListBean, isPlay: Boolean = false) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (TextUtils.isEmpty(item.music_source_url) || !item.music_source_url.startsWith("http")) {
            return
        }
        HnMusicUploadManager.downloadMusic(item, {
            mAdapter.apply {
                if (pos >= 0 && pos < data.size) {
                    data[pos].tag = STATUS_DOWNLOADING
                    notifyItemChanged(pos)
                }
            }
        }, { msg ->
            mAdapter.apply {
                if (pos >= 0 && pos < data.size) {
                    data[pos].tag = ""
                    notifyItemChanged(pos)
                }
            }
            msg.toast()
        }, { path ->
            mAdapter.apply {
                if (pos >= 0 && pos < data.size) {
                    data[pos].tag = STATUS_DOWNLOAD_FINISH
                    data[pos].local_path = path
                    notifyItemChanged(pos)
                }
                if (isPlay) {
                    mMusicPlayer?.playMusicFromPath(pos, path, data[pos].music_source_id)
                }
            }
            mCacheMap["$MUSIC_PREFIX${item.music_source_id}"] = path
            "下载成功".toast()
        })
    }

    override fun onDestroy() {
        super.onDestroy()
        HnMusicUploadManager.stopDownload()
        Hawk.put(TtRoomConstans.MUSIC_NEW_DATA, mCacheMap)
    }

    private fun checkLocalFileExit(position: Int, listBean: HnMusicListUserModel.DBean.ListBean) {
        try {
            if (listBean.local_path.isNullOrEmpty()) {
                "资源不存在~".toast()
                return
            }
            File(listBean.local_path).apply {
                if (exists()) {
                    mAdapter.playMusicByPosition(position)
                    mMusicPlayer?.playMusicFromPath(position, listBean.local_path, listBean.music_source_id)
                } else {
                    mAdapter.apply {
                        if (position >= 0 && position < data.size) {
                            data[position].tag = ""
                            notifyItemChanged(position)
                        }
                    }
                    showDownloadConfirmDialog(position, listBean, "该歌曲已被删除，是否重新下载？")
                }
            }
        } catch (e: Exception) {
            HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("checkLocalFileExit：").append(e.message).toString())
        }
    }

    private fun showDownloadConfirmDialog(position: Int, listBean: HnMusicListUserModel.DBean.ListBean, content: String) {
        mActivity?.let {
            if (!it.isFinishing) {
                CommDialog.newInstance(it)
                        .setTitleHint("提示")
                        .setRightText("下载")
                        .setLeftText("取消")
                        .setContent(content)
                        .setClickTwoListener(object : CommDialog.TwoSelDialog {
                            override fun leftClick() {}
                            override fun rightClick() {
                                checkUserPermissions(position, listBean)
                            }
                        })
                        .showDialog()
            }
        }
    }

    private fun showCommDeleteDialog(obj: HnMusicListUserModel.DBean.ListBean?, pos: Int) {
        if (mActivity != null && !mActivity.isFinishing) {
            if (mAdapter.data.size != 1 && mAdapter.currentPlayPos == pos) {
                "该歌曲正在播放中不能删除哦~".toast()
                return
            }
            CommDialog.newInstance(mActivity)
                    .setTitleHint("提示")
                    .setRightText("删除")
                    .setLeftText("取消")
                    .setContent("确认删除？")
                    .setClickTwoListener(object : CommDialog.TwoSelDialog {
                        override fun leftClick() {}
                        override fun rightClick() {
                            if (mActivity != null && !mActivity.isFinishing
                                    && obj != null
                                    && pos >= 0 && pos < mAdapter.data.size) {
                                mMusicBiz.musicAddOrDelete(pos, obj.music_source_id, mMusicBiz.MUSIC_DEL)
                            }
                        }
                    })
                    .showDialog()
        }
    }

    private fun updatePlayStatus(status: Boolean) {
        if (parentFragment != null && parentFragment is HnMusicHomeDialog) {
            (parentFragment as HnMusicHomeDialog).updatePlayStatus(status)
        }
    }

    fun playNextMusic() {
        mAdapter.apply {
            if (data.isNotEmpty() && currentPlayPos >= 0 && currentPlayPos < data.size) {
                try {
                    var pos = currentPlayPos
                    pos++
                    if (pos >= data.size) {
                        pos = 0
                    }
                    playMusicCheckExit(pos, data[pos])
                } catch (e: Exception) {
                    HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("playNextMusic：").append(e.message).toString())
                }
            }
        }
    }

    fun playLastMusic() {
        mAdapter.apply {
            if (data.isNotEmpty() && currentPlayPos >= 0 && currentPlayPos < data.size) {
                try {
                    var pos = currentPlayPos
                    pos--
                    if (pos < 0) {
                        pos = data.size - 1
                    }
                    playMusicCheckExit(pos, data[pos])
                } catch (e: Exception) {
                    HnWriteLogSDCard.writeLog(TAG, StringBuilder().append("playLastMusic：").append(e.message).toString())
                }
            }
        }
    }

    fun playOrPause() {
        mMusicPlayer?.apply {
            if (isPlaying) {
                pause()
            } else if (isPaused) {
                resume()
            } else {
                if (mAdapter.data.isNotEmpty()) {
                    checkLocalFileExit(0, mAdapter.data[0])
                }
            }
        }
    }

    private fun showCanClickTouch(): Boolean =
            if (System.currentTimeMillis() - mClickTime < 1000) {
                false
            } else {
                mClickTime = System.currentTimeMillis()
                true
            }

    private fun onMusicItemClick(position: Int, listBean: HnMusicListUserModel.DBean.ListBean) {
        if (!showCanClickTouch()) {
            return
        }
        listBean.apply lb@{
            if (TextUtils.isEmpty(local_path)) {
                showDownloadConfirmDialog(position, this, "该歌曲还未下载，是否立即下载？")
            } else {
                mMusicPlayer?.let {
                    mAdapter.apply {
                        if (currentPlayPos == position) {
                            when {
                                it.isPlaying -> it.pause()
                                it.isPaused -> it.resume()
                                else -> checkLocalFileExit(position, this@lb)
                            }
                            return
                        }
                        if (currentPlayPos >= 0) {
                            checkLocalFileExit(position, this@lb)
                            return
                        }
                        checkLocalFileExit(position, this@lb)
                    }
                }
            }
        }
    }

    override fun getContentViewId(): Int = R.layout.fragment_music_my

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}