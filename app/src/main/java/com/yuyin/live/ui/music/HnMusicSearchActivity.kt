package com.yuyin.live.ui.music

import android.app.Activity
import android.os.Bundle
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.view.CustomLoadMoreView
import com.hn.library.view.edit.HnEditText
import com.yuyin.live.R
import com.yuyin.live.biz.HnMusicBiz
import com.hn.library.ext.getValue
import com.hn.library.ext.intent
import com.hn.library.ext.startActivity
import com.hn.library.ext.viewId
import com.yuyin.live.ui.music.adapter.HnMusicSheetBothAdapter
import com.yuyin.live.ui.music.dialog.HnMusicReportDialog

/**
 * @Author: weijun
 * @Date: 2021/11/19 18:03
 * @Description:
 */
class HnMusicSearchActivity : AppCompatActivity(), BaseRequestStateListener {

    private val rlPkDialogTop by viewId<RelativeLayout>(this, R.id.rlPkDialogTop)
    private val ivBack by viewId<ImageView>(this, R.id.ivBack)
    private val mEtSearch by viewId<HnEditText>(this, R.id.mEtSearch)
    private val loading by viewId<HnLoadingLayout>(this, R.id.loading)
    private val ptr_refresh by viewId<PtrClassicFrameLayout>(this, R.id.ptr_refresh)
    private val recyclerview by viewId<RecyclerView>(this, R.id.recyclerview)

    private val topHeight by intent("topHeight") { 0 }

    private val mMusicBiz by lazy(LazyThreadSafetyMode.NONE) { HnMusicBiz(this).apply { setListener(this@HnMusicSearchActivity) } }
    private var mPage = 1
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnMusicSheetBothAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
//                    getData()
                }
            }
            setOnChildClickListener {
                onAddClickFun { pos, item ->
                    mMusicBiz.musicAddOrDelete(pos, item.music_source_id, mMusicBiz.MUSIC_ADD)
                }
                onReportClickFun { pos, item ->
                    if (isFinishing) {
                        return@onReportClickFun
                    }
                    HnMusicReportDialog.getInstance(item.music_source_id).show(supportFragmentManager)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_music_search)


    }

    companion object {

        fun actionStart(activity: Activity, topHeight: Int) {
            activity.startActivity<HnMusicSearchActivity>("topHeight" to topHeight)
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }

    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }

    }
}