package com.yuyin.live.activity.user

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.app.Activity
import android.media.MediaPlayer
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.dialog.CommDialog
import com.hn.library.dialog.HnTipDialog
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.permission.HnCheckPermissionUtil
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.orhanobut.hawk.Hawk
import com.rance.chatui.HnUpLoadControl
import com.rance.chatui.enity.MessageInfo
import com.rance.chatui.util.AudioRecoderUtils
import com.rance.chatui.util.MediaManager
import com.tbruyelle.rxpermissions2.RxPermissions
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.yuyin.live.biz.HnEditBiz
import com.hn.library.ext.*
import com.yuyin.live.widget.voice.ProgressRecordView
import com.yuyin.live.widget.voice.VchatAudioStateView
import io.reactivex.disposables.Disposable
import io.reactivex.functions.Consumer

class HnEditVoiceActivity : BaseActivity(), BaseRequestStateListener {

    private val tvDuration by viewId<TextView>(this, R.id.tvDuration)
    private val tvVoiceHint by viewId<TextView>(this, R.id.tvVoiceHint)
    private val tvBtnHint by viewId<TextView>(this, R.id.tvBtnHint)
    private val ivRerecord by viewId<ImageView>(this, R.id.ivRerecord)
    private val ivPlay by viewId<ImageView>(this, R.id.ivPlay)
    private val ivFinish by viewId<ImageView>(this, R.id.ivFinish)
    private val ivBack by viewId<ImageView>(this, R.id.ivBack)
    private val ivRecord by viewId<ImageView>(this, R.id.ivRecord)
    private val llBottomBtnGroup by viewId<LinearLayout>(this, R.id.llBottomBtnGroup)
    private val ivMicPhone by viewId<ImageView>(this, R.id.ivMicPhone)
    private val prv by viewId<ProgressRecordView>(this, R.id.prv)

    private val _voiceUrl by intent(PARAM_URL) { "" }
    private var mVoiceUrl: String? = null
    private val _duration by intent(PARAM_DURATION) { "" }
    private var mDuration = ""

    private var mRecordStatus = false //is recording?

    private val mAudioRecordUtils by lazy(LazyThreadSafetyMode.NONE) {
        AudioRecoderUtils().apply {
            setOnAudioStatusUpdateListener(object : AudioRecoderUtils.OnAudioStatusUpdateListener {
                override fun onUpdate(db: Double, time: Long) {//录音中....db为声音分贝，time为录音时长
                    if (isFinishing) {
                        return
                    }
                    "onUpdate:db=$db，time=$time".logE("HnEditVoiceActivity")
                    ivMicPhone.drawable?.level = (3000 + 6000 * db / 100).toInt()
                    tvDuration.text = "${time / 1000}″"
                    prv.apply {
                        pressing = true
                        progress = (time.toFloat() / 1000f) * 12
                    }
                    if (time > 30 * 1000) {
                        stopRecord()
                    }
                }

                override fun onStop(time: Long, filePath: String?) {//录音结束，filePath为保存路径
                    if (isFinishing) {
                        return
                    }
                    mVoiceUrl = filePath
                    mDuration = "${time / 1000}"
                    "onStop:filePath=$filePath，time=$time".logE("HnEditVoiceActivity")
                    mRecordStatus = false
                    mDeleteStatus = false
                    if (time > 6 * 1000) {
                        recordStop()
                    } else {
                        HnUiUtils.getString(R.string.record_user_hint_time)?.toast()
                        haveNoVoice()
                    }
                }

                override fun onError() {
                    mRecordStatus = false
                    "出错啦，请稍后再试~".toast()
                    finish()
                }
            })
        }
    }
    private var mDisposable: Disposable? = null
    private val mEditBiz by lazy(LazyThreadSafetyMode.NONE) { HnEditBiz(this).apply { setListener(this@HnEditVoiceActivity) } }
    private var mDeleteStatus = false //是否点击删除

    override fun getContentViewId(): Int = R.layout.activity_hn_edit_voice

    override fun onCreateNew(savedInstanceState: Bundle?) {
        mVoiceUrl = _voiceUrl
        mDuration = _duration

        setMainColorTitleBar()
        setImmersionStatue()
        setShowTitleBar(false)
        mDeleteStatus = if (mVoiceUrl.isNullOrEmpty()) {
            haveNoVoice()
            false
        } else {
            haveVoice()
            true
        }
        updatePrvProgress()
        initUploadListener()
        initListener()
    }

    private fun updatePrvProgress(status: Boolean = false, pro: Float = 0f) {
        prv.apply {
            pressing = status
            progress = pro
        }
    }

    private fun initUploadListener() {
        HnUpLoadControl.setUpStutaListener(object : HnUpLoadControl.UpStutaListener {
            override fun uploadSuccess(key: String?, messageInfo: MessageInfo?, type: Int) {
                if (isFinishing) {
                    return
                }
                try {
                    mEditBiz.editUserVoice(key, mDuration)
                } catch (e: Exception) {
                }
            }

            override fun uploadProgress(progress: Int) {

            }

            override fun uploadError(code: Int, msg: String?, messageInfo: MessageInfo?) {
                if (isFinishing) {
                    return
                }
                done()
                HnToastUtils.showCenterToast( msg)
            }
        })
    }

    private fun initListener() {
        ivBack.onClick { finish() }
        ivPlay.onClick { iv ->
            try {
                if (MediaManager.isPlaying()) {
                    stopPlayVoice()
                } else {
                    (iv.tag as? ValueAnimator?)?.cancel()
                    ivPlay.setImageResource(R.drawable.icon_voice_record_pause)
                    takeIf { !TextUtils.isEmpty(mVoiceUrl) }?.run {
                        MediaManager.playSound(mVoiceUrl, {
                            ivPlay.setImageResource(R.drawable.icon_record_voice_play)
                            updatePrvProgress()
                            iv.tag = null
                        }, object : MediaPlayer.OnPreparedListener {
                            override fun onPrepared(mp: MediaPlayer?) {
                                takeUnless { mDuration.isEmpty() }?.run {
                                    iv.tag = ObjectAnimator.ofInt(0, 360).apply {
                                        repeatCount = 0
                                        duration = mDuration.toLong() * 1000
                                        interpolator = LinearInterpolator()
                                        addUpdateListener { animation ->
                                            "${animation.animatedValue}".logE(HnEditVoiceActivity::class.java.simpleName)
                                            updatePrvProgress(true, (animation.animatedValue as Int).toFloat())
                                        }
                                        addListener(object : AnimatorListenerAdapter() {
                                            override fun onAnimationEnd(animation: Animator) {
                                                updatePrvProgress()
                                                iv.tag = null
                                            }
                                        })
                                        start()
                                    }
                                }
                            }
                        })
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        ivRecord.onClick {
            if (isFinishing) {
                return@onClick
            }
            if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.exit_room_can_change_sound_sign))
                return@onClick
            }
            if (mRecordStatus) {
                mAudioRecordUtils.stopRecord()
            } else {
                startRecord()
            }
        }
        ivRerecord.onClick { iv ->
            takeIf { isFinishing || iv.visibility != View.VISIBLE }?.run { return@onClick }
            mDuration = "0"
            mRecordStatus = false
            updatePrvProgress()
            haveNoVoice()
            MediaManager.pause()
            MediaManager.release()
            HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        }
        ivFinish.onClick {
            if (isFinishing) {
                return@onClick
            }
            stopPlayVoice()
            if (mDeleteStatus) {
                CommDialog.newInstance(this@HnEditVoiceActivity)
                        .setTitleShow(false)
                        .setContent("确定要删除录音吗？")
                        .setClickTwoListener(object : CommDialog.TwoSelDialog {
                            override fun leftClick() {}
                            override fun rightClick() {
                                mEditBiz.deleteUserVoiceSign()
                            }
                        })
                        .showDialog()
                return@onClick
            }
            if (mVoiceUrl.isNullOrEmpty()) {
                setTipDialog(HnUiUtils.getString(R.string.record_user_hint_time), HnTipDialog.Builder.ICON_TYPE_FAIL) {
                    mAudioRecordUtils.stopRecord()
                    haveNoVoice()
                }
            } else {
                showDoing("", null)
                HnUpLoadControl.getTenSign(mVoiceUrl, HnUpLoadControl.UploadVoice, null)
            }
        }
    }

    private fun stopPlayVoice() {
        ivMicPhone.drawable?.level = 0
        ivPlay.setImageResource(R.drawable.icon_record_voice_play)
        (ivPlay.tag as? ValueAnimator?)?.cancel()
        MediaManager.pause()
        MediaManager.release()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
    }

    private fun startRecord() {
        mDisposable?.dispose()
        mDisposable = RxPermissions(this)
                .request(Permission.RECORD_AUDIO, Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE)
                .subscribe(Consumer() { granted ->
                    if (isFinishing) {
                        return@Consumer
                    }
                    if (granted) {
                        recordStart()
                    } else {
                        val permissionNames: List<String> = Permission.transformText(this, arrayListOf(Permission.RECORD_AUDIO, Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE))
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(this, getString(R.string.message_permission_rationale, TextUtils.join("\n", permissionNames)))
                    }
                })
    }

    //已有语音
    private fun haveVoice() {
        llBottomBtnGroup.visible(true)
        ivRecord.visible(false)
        ivFinish.apply {
            visible(true)
            setImageResource(R.drawable.icon_record_voice_delete)
        }
        tvBtnHint.text = "点击试听"
        tvVoiceHint.invisible(false)
        tvDuration.text = "${mDuration}s"
        ivRerecord.invisible(false)
    }

    //没有语音
    private fun haveNoVoice() {

        ivMicPhone.drawable?.level = 0
        llBottomBtnGroup.visible(false)
        ivRecord.apply {
            visible(true)
            setImageResource(R.drawable.icon_record_voice_pause)
        }
        tvBtnHint.text = "点击录制"
        tvVoiceHint.invisible(true)
        tvDuration.text = "${mDuration}s"
    }

    //开始录音
    private fun recordStart() {
        takeIf { isFinishing }?.run { return }

        mRecordStatus = true
        mAudioRecordUtils.startRecord(this)

        llBottomBtnGroup.visible(false)
        ivRecord.apply {
            visible(true)
            setImageResource(R.drawable.icon_record_voice_pause)
        }
        tvBtnHint.text = "点击停止"
        tvDuration.invisible(true)
        tvVoiceHint.invisible(true)
    }

    //停止录音
    private fun recordStop() {
        llBottomBtnGroup.visible(true)
        ivRecord.visible(false)
        tvBtnHint.text = "点击试听"
        tvDuration.invisible(true)
        tvVoiceHint.invisible(true)
        ivFinish.apply {
            visible(true)
            setImageResource(R.drawable.icon_record_voice_finish)
        }
    }

    override fun onPause() {
        super.onPause()
        MediaManager.pause()
        takeIf { isFinishing }?.run { mDisposable?.let { if (!it.isDisposed) it.dispose() } }
    }

    override fun onStop() {
        super.onStop()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        MediaManager.release()
        mAudioRecordUtils.stopRecord()
    }

    override fun getInitData() {

    }

    companion object {

        private const val PARAM_URL = "PARAM_URL"
        private const val PARAM_DURATION = "PARAM_DURATION"

        fun actionStart(activity: Activity, voice_url: String, duration: String) {
            activity.startActivity<HnEditVoiceActivity>(PARAM_URL to voice_url, PARAM_DURATION to duration)
        }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }
        done()
        if (mEditBiz.EditVoice == type) {
            setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, object : OnTipDismissListener {
                override fun onTipDisMiss() {
                    if (isFinishing) {
                        return
                    }
                    mVoiceUrl?.let {
                        LiveDataBus.with<VoiceSignUpdateModel>(BusConstant.Setting.UPDATE_VOICE_SIGN).postStickData(VoiceSignUpdateModel(it, mDuration))
                    }
                    finish()
                }
            })
        } else if (mEditBiz.DeleteUserVoiceSign == type) {
            mDeleteStatus = false
            mDuration = "0"
            haveNoVoice()
            ivRerecord.invisible(true)
            LiveDataBus.with<VoiceSignUpdateModel>(BusConstant.Setting.UPDATE_VOICE_SIGN).postStickData(VoiceSignUpdateModel("", "0"))
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }
        done()
        if (mEditBiz.EditVoice == type) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL)
        }
    }

}

data class VoiceSignUpdateModel(
        val voice_url: String,
        val duration: String
)