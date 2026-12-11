package com.yuyin.live.ui.music

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseActivity
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.bean.HnMediaFileInfo
import com.tbruyelle.rxpermissions2.RxPermissions
import com.videolibrary.util.HnGetAllVideoBiz
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.hn.library.ext.*
import com.yuyin.live.ui.music.adapter.HnMusicChooseNewAdapter
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.functions.Consumer
import io.reactivex.schedulers.Schedulers
import org.greenrobot.eventbus.EventBus
import kotlin.collections.ArrayList

class HnMusicLocalListActivity : BaseActivity() {

    private val loadingLayout by viewId<HnLoadingLayout>(this, R.id.loadingLayout)
    private val rv by viewId<RecyclerView>(this, R.id.rv)
    private val tvAdd by viewId<TextView>(this, R.id.tvAdd)

    private val mMusicInstance by lazy { HnGetAllVideoBiz.getInstance(this) }

    private val mIds by intent<ArrayList<Int>>("list") { arrayListOf() }

    private val mAdapter by lazy {
        HnMusicChooseNewAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                if (position < 0 || position >= data.size) {
                    return@setOnItemClickListener
                }
                data[position].isSelected = !data[position].isSelected
                notifyItemChanged(position)
            }
        }
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_music_local_list

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "添加歌曲"
        setShowBack(true)
        setSwipeBackEnable(false)

        tvAdd.isEnabled = true
        loadingLayout.setLoadViewState(HnLoadingLayout.Loading, loadingLayout)
        loadingLayout.setEmptyText("沒有查找到本地音乐哦~")
        checkUserPermission()
    }

    @SuppressLint("CheckResult")
    private fun checkUserPermission() {
        if (isFinishing) {
            return
        }
        RxPermissions(this)
                .request(Permission.READ_EXTERNAL_STORAGE)
                .subscribe(Consumer() { granted ->
                    if (isFinishing) {
                        return@Consumer
                    }
                    if (granted) {
                        scanMusic()
                    } else {
                        "需要同意权限才能获取您的歌曲哦~".toast()
                        finish()
                    }
                })
    }

    @SuppressLint("CheckResult")
    private fun scanMusic() {
        Observable.create<ArrayList<HnMediaFileInfo>> { e ->
            e.onNext(mMusicInstance.allMusic)
            e.onComplete()
        }
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe { result: ArrayList<HnMediaFileInfo>? ->
                    if (result == null || result.isEmpty()) {
                        loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                        return@subscribe
                    }
                    initRv(result)
                }
    }

    private fun initRv(result: ArrayList<HnMediaFileInfo>) {
        rv.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnMusicLocalListActivity)
            adapter = mAdapter
        }
        if (result.isNotEmpty()) {
            if (mIds.isNotEmpty()) {
                result.forEach {
                    it.isSelected = mIds.contains(it.fileId)
                }
            }
            mAdapter.setList(result)
            loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
        } else {
            loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
        }

        tvAdd.onClick {
            if (mAdapter.data.isEmpty()) {
                return@onClick
            }
            tvAdd.isEnabled = false
            val list = arrayListOf<HnMediaFileInfo>()
            mAdapter.data.forEach {
                if (it.isSelected) {
                    list.add(it)
                }
            }
            if (list.isEmpty()) {
                tvAdd.isEnabled = true
                "请先勾选要上传的歌曲~".toast()
                return@onClick
            }
            EventBus.getDefault().post(HnMusicDataEventModel(list))
//            LiveDataBus.with<ArrayList<HnMediaFileInfo>>(BusConstant.Setting.MUSIC_ADD_UPLOAD_LIST).postStickData(list)
            finish()
        }
    }

    override fun getInitData() {

    }

}
