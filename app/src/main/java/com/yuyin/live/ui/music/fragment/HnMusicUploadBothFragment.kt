package com.yuyin.live.ui.music.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnMusicMd5CheckModel
import com.tbruyelle.rxpermissions2.RxPermissions
import com.videolibrary.util.HnGetAllVideoBiz
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.yuyin.live.biz.HnMusicBiz
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.yuyin.live.ui.music.HnMusicDataEventModel
import com.yuyin.live.ui.music.HnMusicStatus
import com.yuyin.live.ui.music.HnMusicUploadManager
import com.yuyin.live.ui.music.HnMusicUploadStatus
import com.yuyin.live.ui.music.adapter.HnMusicUploadAdapter
import com.yuyin.live.utils.ParamUtil
import io.reactivex.functions.Consumer
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import java.io.File

/**
 * @Author: weijun
 * @Date: 2021/11/15 16:45
 * @Description:
 */
class HnMusicUploadBothFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {

    private lateinit var mMusicInstance: HnGetAllVideoBiz

    private lateinit var tvUpload: TextView
    private lateinit var rv: RecyclerView
    private lateinit var tvEmpty: TextView

    val mAdapter by lazy {
        HnMusicUploadAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                if (position < 0 || position >= data.size) {
                    return@setOnItemClickListener
                }

            }
        }
    }

    private val mMusicBiz by lazy { HnMusicBiz(mActivity).apply { setListener(this@HnMusicUploadBothFragment) } }

    var uploading = false
    private val md5List by lazy { arrayListOf<String>() }
    private val md5ResultList by lazy { arrayListOf<String>() }
    private val mGson by lazy(LazyThreadSafetyMode.NONE) { Gson() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this)
        }
        view.apply {
            tvUpload = findViewById(R.id.tvUpload)
            rv = findViewById(R.id.rv)
            tvEmpty = findViewById(R.id.tvEmpty)
        }
        mMusicInstance = HnGetAllVideoBiz.getInstance(activity)
        checkUserPermission()
    }

    @SuppressLint("CheckResult")
    private fun checkUserPermission() {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        RxPermissions(this)
                .request(Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE)
                .subscribe(Consumer() { granted ->
                    if (mActivity == null || mActivity.isFinishing) {
                        return@Consumer
                    }
                    if (granted) {
                        initRv()
                    } else {
                        "需要同意权限才能获取您的歌曲哦~".toast()
                        mActivity.finish()
                    }
                })
    }

    private fun initRv() {
        rv.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mAdapter
        }
        tvUpload.onClick {
            if (uploading) {
                "正在上传中~".toast()
                return@onClick
            }
            if (mAdapter.data.isEmpty()) {
                mActivity.done()
                "请先添加歌曲再上传哦~".toast()
                return@onClick
            }
            uploadStart()
        }
    }

    private fun uploadStart() {
        if (mActivity != null && !mActivity.isFinishing) {
            mActivity.showDoing("", null)
        }
        uploading = true
        val md5s = StringBuilder()
        mAdapter.data.forEach {
            val fileMD5 = ParamUtil.getFileMD5(File(it.model.filePath))
            md5s.append(fileMD5).append(",")
        }
        var fileMd5 = md5s.toString()
        md5ResultList.addAll(fileMd5.split(","))
        fileMd5 = fileMd5.substring(0, fileMd5.length - 1)
        mMusicBiz.checkMusicMd5(0, fileMd5, object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                if (mActivity == null || mActivity.isFinishing || obj == null) {
                    return
                }
                mActivity.done()
                uploading = false
                val model = obj as HnMusicMd5CheckModel?
                if (model == null || model.d == null || model.d.list == null || model.d.list.isEmpty()) {
                    return
                }
                md5List.apply {
                    clear()
                    addAll(model.d.list)
                }
                try {
                    uploadMusic(0)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun requestFail(type: String?, code: Int, msg: String?) {
                if (mActivity == null || mActivity.isFinishing) {
                    return
                }
                mActivity.done()
                uploading = false
            }
        })
    }

    data class HnMusicSaveParam(
            val music_name: String,
            val music_author: String,
            val music_size: String,
            val music_url: String,
            val music_md5: String
    )

    private fun uploadMusic(pos: Int) {
        if (pos < 0 || pos >= mAdapter.data.size || pos >= md5List.size || pos >= md5ResultList.size) {
            if (mActivity != null && !mActivity.isFinishing) {
                mActivity.showDoing("", null)
            }
            val list = arrayListOf<HnMusicSaveParam>()
            mAdapter.data.forEachIndexed { index, it ->
                if (it.uploadStatus == HnMusicStatus.SUCCESS) {
                    if (md5List[index] == "0" || md5List[index] == "-1") {
                        list.add(HnMusicSaveParam(
                                it.model.fileName,
                                it.model.authorName,
                                "${it.model.fileSize}",
                                it.url,
                                md5ResultList[index]
                        ))
                    } else {
                        list.add(HnMusicSaveParam(
                                it.model.fileName,
                                it.model.authorName,
                                "${it.model.fileSize}",
                                md5List[index],
                                ""
                        ))
                    }
                }
            }
            mMusicBiz.saveUploadMusicInfo("public", mGson.toJson(list), object : BaseRequestStateListener {
                override fun requesting() {}
                override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                    if (mActivity == null || mActivity.isFinishing) {
                        return
                    }
                    mActivity.done()
                    "上传成功，请等待审核~".toast()
                    mActivity.finish()
                }

                override fun requestFail(type: String?, code: Int, msg: String?) {
                    if (mActivity == null || mActivity.isFinishing) {
                        return
                    }
                    mActivity.done()
                    msg?.toast()
                    mActivity.finish()
                }
            })
            return
        }
        mAdapter.data[pos].uploadProcess = 0
        mAdapter.data[pos].uploadStatus = HnMusicStatus.UPLOADING
        mAdapter.notifyItemChanged(pos)

        var currentPos = pos

        if (TextUtils.isEmpty(md5List[currentPos]) || "0" == md5List[currentPos]) {
            //上传
            HnMusicUploadManager.uploadMusic(mAdapter.data[currentPos]) { status, progress, msg ->
                if (mActivity != null && !mActivity.isFinishing && currentPos < mAdapter.data.size) {
                    mActivity.runOnUiThread {
                        uploading = status == 1
                        when (status) {
                            0 -> {
                                mAdapter.data[currentPos].uploadStatus = HnMusicStatus.SUCCESS
                                mAdapter.data[currentPos].url = msg
                            }
                            1 -> {
                                mAdapter.data[currentPos].uploadStatus = HnMusicStatus.UPLOADING
                                mAdapter.data[currentPos].uploadProcess = progress
                            }
                            2 -> {
                                mAdapter.data[currentPos].uploadStatus = HnMusicStatus.ERROR
                            }
                        }
                        mAdapter.notifyItemChanged(currentPos)

                        if (status != 1) {
                            currentPos++
                            uploadMusic(currentPos)
                        }
                    }
                }
            }
        } else if ("-1" == md5List[currentPos]) {
            mAdapter.data[currentPos].uploadStatus = HnMusicStatus.ERROR
            mAdapter.notifyItemChanged(currentPos)

            currentPos++
            uploadMusic(currentPos)
        } else {
            mAdapter.data[currentPos].uploadStatus = HnMusicStatus.SUCCESS
            mAdapter.notifyItemChanged(currentPos)

            currentPos++
            uploadMusic(currentPos)
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun doOnSubscribe(result: HnMusicDataEventModel?) {
        result?.list?.apply list@{
            if (isNotEmpty()) {
                ArrayList<HnMusicUploadStatus>().apply newList@{
                    this@list.forEach { mf ->
                        this@newList.add(HnMusicUploadStatus(mf, HnMusicStatus.NORMAL, 0, ""))
                    }
                    mAdapter.setList(this@newList)
                }
            }
        }
        showEmptyView()
    }

    private fun showEmptyView() {
        tvEmpty.visible(mAdapter.data.isEmpty())
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mMusicBiz.MusicMd5Check == type) {
            mActivity.done()

        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mMusicBiz.MusicMd5Check == type) {
            mActivity.done()

        } else {
            msg?.toast()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        EventBus.getDefault().unregister(this)
    }

    override fun getContentViewId(): Int = R.layout.fragment_music_both_upload

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}