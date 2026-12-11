package com.yuyin.live.ui.music

import android.app.Activity
import android.os.Bundle
import android.view.KeyEvent
import androidx.fragment.app.Fragment
import com.hn.library.base.BaseActivity
import com.hn.library.dialog.CommDialog
import com.yuyin.live.R
import com.hn.library.ext.intent
import com.hn.library.ext.onClick
import com.hn.library.ext.startActivity
import com.hn.library.ext.toast
import com.yuyin.live.ui.music.fragment.HnMusicUploadBothFragment
import com.yuyin.live.ui.music.fragment.HnMusicUploadMySecretFragment

class HnMusicContainerActivity : BaseActivity() {

    private val mTitleHint by intent(PARAM_TITLE) { "" }
    private val mType by intent(PARAM_TYPE) { "" }

    private lateinit var mFragment: Fragment

    override fun getContentViewId(): Int = R.layout.activity_hn_container

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowBack(true)
        setShowSubTitle(true)
        setSwipeBackEnable(false)
        mSubtitle?.apply {
            text = "添加音乐"
            onClick {
                val ids = arrayListOf<Int>()
                if (mFragment is HnMusicUploadBothFragment) {
                    if (mFragment is HnMusicUploadBothFragment && (mFragment as HnMusicUploadBothFragment).uploading) {
                        "您当前正在上传中~".toast()
                        return@onClick
                    }
                    (mFragment as HnMusicUploadBothFragment).mAdapter.data.forEach {
                        ids.add(it.model.fileId)
                    }
                    startActivity<HnMusicLocalListActivity>("list" to ids)
                    return@onClick
                }
                if (mFragment is HnMusicUploadMySecretFragment) {
                    if (mFragment is HnMusicUploadMySecretFragment && (mFragment as HnMusicUploadMySecretFragment).uploading) {
                        "您当前正在上传中~".toast()
                        return@onClick
                    }
                    (mFragment as HnMusicUploadMySecretFragment).mAdapter.data.forEach {
                        ids.add(it.model.fileId)
                    }
                    startActivity<HnMusicLocalListActivity>("list" to ids)
                }
            }
        }
        title = "$mTitleHint"
        mFragment = when (mType) {
            TYPE_MUSIC_UPLOAD -> HnMusicUploadBothFragment()
            TYPE_MUSIC_MY -> HnMusicUploadMySecretFragment()
            else -> {
                finish()
                HnEmptyFragment()
            }
        }
        supportFragmentManager
                .beginTransaction()
                .replace(R.id.mContainer, mFragment)
                .commitAllowingStateLoss()
    }

    override fun getInitData() {}

    companion object {

        private const val PARAM_TITLE = "PARAM_TITLE"
        private const val PARAM_TYPE = "PARAM_TYPE"

        fun actionStart(activity: Activity, title: String, type: String) {
            activity.startActivity<HnMusicContainerActivity>(
                    PARAM_TITLE to title,
                    PARAM_TYPE to type
            )
        }

        const val TYPE_MUSIC_UPLOAD = "TYPE_MUSIC_UPLOAD"//上传歌曲
        const val TYPE_MUSIC_MY = "TYPE_MUSIC_MY" //私人歌单
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (event != null && event.keyCode == KeyEvent.KEYCODE_BACK) {
            if (mFragment is HnMusicUploadBothFragment && (mFragment as HnMusicUploadBothFragment).uploading) {
                showCommDialog()
            } else if (mFragment is HnMusicUploadMySecretFragment && (mFragment as HnMusicUploadMySecretFragment).uploading) {
                showCommDialog()
            }
            return false
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onBackPressed() {
        if (mFragment is HnMusicUploadBothFragment && (mFragment as HnMusicUploadBothFragment).uploading) {
            showCommDialog()
        } else if (mFragment is HnMusicUploadMySecretFragment && (mFragment as HnMusicUploadMySecretFragment).uploading) {
            showCommDialog()
        } else {
            super.onBackPressed()
        }
    }

    private fun showCommDialog() {
        CommDialog.newInstance(this)
                .setTitleHint("温馨提示")
                .setContent("退出会终止上传，确认退出？")
                .setLeftText("取消")
                .setRightText("确认")
                .setClickTwoListener(object : CommDialog.TwoSelDialog {
                    override fun leftClick() {}
                    override fun rightClick() {
                        HnMusicUploadManager.stopUpload()
                        finish()
                    }
                })
                .showDialog()
    }
}

class HnEmptyFragment : Fragment()