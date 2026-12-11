package com.yuyin.live.ui.newuser.dialog

import android.content.DialogInterface
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView

import com.hn.library.config.HnConstants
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
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.logE
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.yuyin.live.widget.voice.ProgressRecordView
import io.reactivex.disposables.Disposable
import io.reactivex.functions.Consumer

/**
 * @Author: weijun
 * @Date: 2021/12/13 10:02
 * @Description:
 */
class HnEditVoiceDialog : BaseDialogFragment {

    constructor() : super()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private lateinit var prv: ProgressRecordView
    private lateinit var llRootNoVoice: LinearLayout
    private lateinit var llRootHaveVoice: LinearLayout
    private lateinit var tvDuration: TextView
    private lateinit var ivRecord: ImageView
    private lateinit var tvRecordHint: TextView
    private lateinit var tvPlay: TextView

    private var mVoiceUrl = ""
    private var mDuration = ""

    private var mRecordStatus = false //is recording?
    private var mDisposable: Disposable? = null

    override fun initView(rootView: View?) {
        arguments?.apply {
            mVoiceUrl = getString(PARAM_VOICE_URL, "")
            mDuration = getString(PARAM_VOICE_DURATION, "")
        }
        rootView?.apply {
            findViewById<ImageView>(R.id.ivCancel).onClick { dismissAllowingStateLoss() }
            prv = findViewById(R.id.prv)
            llRootNoVoice = findViewById(R.id.llRootNoVoice)
            llRootHaveVoice = findViewById(R.id.llRootHaveVoice)
            tvDuration = findViewById(R.id.tvDuration)
            ivRecord = findViewById(R.id.ivRecord)
            tvRecordHint = findViewById(R.id.tvRecordHint)
            tvPlay = findViewById(R.id.tvPlay)

            initUploadListener()
            findViewById<RelativeLayout>(R.id.rlRecord).onClick {
                if (mActivity == null || mActivity.isFinishing) {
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

            findViewById<TextView>(R.id.tvRecordAgain)?.onClick {
                takeIf { mActivity == null || mActivity.isFinishing }?.run { return@onClick }
                mDuration = "0"
                mRecordStatus = false
                updatePrvProgress()
                haveNoVoice()
                MediaManager.pause()
                MediaManager.release()
                HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
            }

            findViewById<TextView>(R.id.tvSure).onClick {
                takeIf { mActivity == null || mActivity.isFinishing }?.run { return@onClick }
                stopPlayVoice()
                if (mVoiceUrl.isEmpty()) {
                    HnUiUtils.getString(R.string.record_user_hint_time).toast()
                    mAudioRecordUtils.stopRecord()
                    haveNoVoice()
                } else {
                    showDoing("", null)
                    HnUpLoadControl.getTenSign(mVoiceUrl, HnUpLoadControl.UploadVoice, null)
                }
            }

            if (mVoiceUrl.isEmpty()) {
                haveNoVoice()
            } else {
                haveVoice()
            }

            initListener()
        }
    }

    private fun initUploadListener() {
        HnUpLoadControl.setUpStutaListener(object : HnUpLoadControl.UpStutaListener {
            override fun uploadSuccess(key: String?, messageInfo: MessageInfo?, type: Int) {
                if (mActivity == null || mActivity.isFinishing) {
                    return
                }
                try {
                    done()
                    dismissAllowingStateLoss()
                    key?.let { mRecordCompleteListener.invoke(it, mDuration) }
                } catch (e: Exception) {
                }
            }

            override fun uploadProgress(progress: Int) {

            }

            override fun uploadError(code: Int, msg: String?, messageInfo: MessageInfo?) {
                if (mActivity == null || mActivity.isFinishing) {
                    return
                }
                done()
                mActivity?.let { act ->  HnToastUtils.showCenterToast(  msg) }
            }
        })
    }

    private fun stopPlayVoice() {
        tvPlay.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_voice_record_dialog_play_play, 0, 0)
        MediaManager.pause()
        MediaManager.release()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
    }

    private fun initListener() {
        tvPlay.onClick {
            if (mVoiceUrl.isEmpty()) {
                return@onClick
            }
            if (MediaManager.isPlaying()) {
                setPlayingStop()
            } else {
                tvPlay.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_voice_record_dialog_play_pause, 0, 0)
                MediaManager.playSound(mVoiceUrl) { setPlayingStop() }
            }
        }
    }

    private fun setPlayingStop() {
        MediaManager.pause()
        MediaManager.release()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        tvPlay.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_voice_record_dialog_play_play, 0, 0)
    }

    private fun haveVoice() {
        llRootNoVoice.visible(false)
        llRootNoVoice.visible(true)
        tvDuration.text = "${mDuration}s"
    }

    private fun haveNoVoice() {
        llRootNoVoice.visible(true)
        llRootHaveVoice.visible(false)
        tvDuration.text = "0s"

    }

    private fun updatePrvProgress(status: Boolean = false, pro: Float = 0f) {
        prv.apply {
            pressing = status
            progress = pro
        }
    }

    private val mAudioRecordUtils by lazy(LazyThreadSafetyMode.NONE) {
        AudioRecoderUtils().apply {
            setOnAudioStatusUpdateListener(object : AudioRecoderUtils.OnAudioStatusUpdateListener {
                override fun onUpdate(db: Double, time: Long) {//录音中....db为声音分贝，time为录音时长
                    if (mActivity == null || mActivity.isFinishing) {
                        return
                    }
                    "onUpdate:db=$db，time=$time".logE("HnEditVoiceDialog")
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
                    if (mActivity == null || mActivity.isFinishing) {
                        return
                    }
                    var s = ""
                    filePath?.let { s = it }
                    mVoiceUrl = s
                    mDuration = "${time / 1000}"
                    "onStop:filePath=$filePath，time=$time".logE("HnEditVoiceDialog")
                    mRecordStatus = false
                    recordStop()
                    if (time > 6 * 1000) {

                    } else {
                        HnUiUtils.getString(R.string.record_user_hint_time)?.toast()
                        haveNoVoice()
                    }
                    updatePrvProgress()
                }

                override fun onError() {
                    mRecordStatus = false
                    "出错啦，请稍后再试~".toast()
                    dismissAllowingStateLoss()
                }
            })
        }
    }

    private fun startRecord() {
        mDisposable?.dispose()
        mActivity?.let { act ->
            mDisposable = RxPermissions(this)
                    .request(Permission.RECORD_AUDIO, Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE)
                    .subscribe(Consumer() { granted ->
                        if (act.isFinishing) {
                            return@Consumer
                        }
                        if (granted) {
                            recordStart()
                        } else {
                            val permissionNames: List<String> = Permission.transformText(act, arrayListOf(Permission.RECORD_AUDIO, Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE))
                            HnCheckPermissionUtil.getInstance().showToSettingDialog(act, getString(R.string.message_permission_rationale, TextUtils.join("\n", permissionNames)))
                        }
                    })
        }
    }

    private fun recordStart() {
        takeIf { mActivity == null || mActivity.isFinishing }?.run { return }

        mActivity?.let { act ->
            llRootHaveVoice.visible(false)

            mRecordStatus = true
            mAudioRecordUtils.startRecord(act)
            ivRecord.setImageResource(R.drawable.icon_voice_record_dialog_recording)
            tvRecordHint.text = "点击结束录制"
        }

    }

    private fun recordStop() {
        llRootNoVoice.visible(false)
        llRootHaveVoice.visible(true)
        tvDuration.text = "${mDuration}s"
        tvRecordHint.text = "点击录制"
        ivRecord.setImageResource(R.drawable.icon_voice_record_dialog_pause)
        tvPlay.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.icon_voice_record_dialog_play_play, 0, 0)
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        mDisposable?.dispose()
        mAudioRecordUtils.cancelRecord()
        setPlayingStop()
    }

    lateinit var mRecordCompleteListener: (url: String, duration: String) -> Unit

    companion object {

        private const val PARAM_VOICE_URL = "PARAM_VOICE_URL"
        private const val PARAM_VOICE_DURATION = "PARAM_VOICE_DURATION"

        fun getInstance(voice_url: String, duration: String, block: (url: String, duration: String) -> Unit): HnEditVoiceDialog =
                HnEditVoiceDialog(
                        DialogBuilder()
                                .setShowBottomEnable(true)
                                .setHeight(278)
                                .setOutCancel(false)
                                .setResId(R.layout.dialog_voice_edit)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_VOICE_URL, voice_url)
                        putString(PARAM_VOICE_DURATION, duration)
                    }
                    mRecordCompleteListener = block
                }
    }
}