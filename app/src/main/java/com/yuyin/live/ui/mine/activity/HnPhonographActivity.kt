package com.yuyin.live.ui.mine.activity;
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.app.Activity
import android.media.MediaPlayer
import android.os.Bundle
import android.os.CountDownTimer
import android.text.TextUtils
import android.view.KeyEvent
import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator

import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.dialog.HnTipDialog
import com.hn.library.ext.*
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.permission.HnCheckPermissionUtil
import com.hn.library.statusbar.HnStatusBarCompat
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.orhanobut.hawk.Hawk
import com.rance.chatui.HnUpLoadControl
import com.rance.chatui.enity.MessageInfo
import com.rance.chatui.util.AudioRecoderUtils
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.HnUserPhonographModel
import com.tbruyelle.rxpermissions2.RxPermissions
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.yuyin.live.biz.HnPhonographBiz
import com.yuyin.live.ui.user.dialog.PhonographDialog
import com.hn.library.ext.startActivity
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.utils.Selector
import io.reactivex.disposables.Disposable
import io.reactivex.functions.Consumer
import kotlinx.android.synthetic.main.activity_phonograph.*

/**
 * 留声机
 */
class PhonographActivity : BaseActivity(), BaseRequestStateListener, HnLoadingLayout.OnReloadListener {
    //本地录音
    private var mVoiceUrl: String? = null

    //录音时长
    private var mDuration = ""

    private var mRecordStatus = false
    private var mDeleteStatus = false //是否点击删除

    private var mDisposable: Disposable? = null
    private var userPhonographData: HnUserPhonographModel? = null

    private val mPhonographBiz by lazy(LazyThreadSafetyMode.NONE) {
        HnPhonographBiz(this).apply {
            setListener(this@PhonographActivity)
        }
    }

    //留声机数据审核状态
    private var phonographIsPass = false

    //左音符
    private val noteLeftAnim by lazy(LazyThreadSafetyMode.NONE) {
        val translationX = setDefAnimSetting(
                ObjectAnimator.ofFloat(
                        noteLeft,
                        "translationX",
                        0f,
                        -(((recordIv.width - hearIcon.width) / 2) - 20.toFloat())
                )
        )

        val translationY = setDefAnimSetting(
                ObjectAnimator.ofFloat(
                        noteLeft,
                        "translationY",
                        0f,
                        -(((recordIv.width - hearIcon.width) / 2) - 20.toFloat())
                )
        )

        val alpha = setDefAnimSetting(ObjectAnimator.ofFloat(noteLeft, "alpha", 1f, 0.5f, 0f))

        AnimatorSet().apply {
            playTogether(translationX, translationY, alpha)
            interpolator = LinearInterpolator()
            startDelay = 1000
        }
    }

    //右音符
    private val noteRightAnim by lazy(LazyThreadSafetyMode.NONE) {
        val translationX = setDefAnimSetting(
                ObjectAnimator.ofFloat(noteRightOne, "translationX", 0f, (((recordIv.width - hearIcon.width) / 2) - 20.toFloat()))
        )
        translationX.startDelay = 500
        val translationY = setDefAnimSetting(
                ObjectAnimator.ofFloat(noteRightOne, "translationY", 0f, -(((recordIv.width - hearIcon.width) / 2) - 20.toFloat()))
        )
        translationY.startDelay = 500

        val alpha = setDefAnimSetting(ObjectAnimator.ofFloat(noteRightOne, "alpha", 1f, 0.5f, 0f))
        alpha.startDelay = 500

        AnimatorSet().apply {
            playTogether(translationX, translationY, alpha)
            interpolator = LinearInterpolator()
            startDelay = 1000
        }
    }

    //头像
    private val hearIconAnim by lazy(LazyThreadSafetyMode.NONE) {
        val anim = ObjectAnimator.ofFloat(hearIcon, "rotation", 0f, 360f).apply {
            duration = 4000
            repeatCount = Animation.INFINITE
            startDelay = 1000
        }
        anim
    }

    //指针
    private val pointerIvAnim by lazy(LazyThreadSafetyMode.NONE) {
        pointerIv.pivotX = 90f
        pointerIv.pivotY = 90f
        val anim = ObjectAnimator.ofFloat(pointerIv, "rotation", 0f, 30f).apply {
            duration = 1000
        }
        anim
    }

    private val delayedResume by lazy {
        object : CountDownTimer(1000, 1000) {
            override fun onTick(millisUntilFinished: Long) {}

            override fun onFinish() {
                hearIconAnim.resume()
                noteLeftAnim.resume()
                noteRightAnim.resume()
            }
        }
    }

    private val animPlayOrPause = Selector({
        if (hearIconAnim.isPaused) {
            if (pointerIvAnim.isRunning) {
                pointerIvAnim.reverse()
                hearIconAnim.resume()
                noteLeftAnim.resume()
                noteRightAnim.resume()
            } else {
                pointerIvAnim.start()
                delayedResume.start()
            }
        } else {
            pointerIvAnim.start()
            hearIconAnim.start()
            noteLeftAnim.start()
            noteRightAnim.start()
        }

    }, {
        pointerIvAnim.reverse()
        hearIconAnim.pause()
        noteLeftAnim.pause()
        noteRightAnim.pause()
    })

    private val mAudioRecordUtils by lazy(LazyThreadSafetyMode.NONE) {
        AudioRecoderUtils().apply {
            setOnAudioStatusUpdateListener(object : AudioRecoderUtils.OnAudioStatusUpdateListener {
                override fun onUpdate(db: Double, time: Long) {//录音中....db为声音分贝，time为录音时长
                    if (isFinishing) {
                        return
                    }
                    "onUpdate:db=$db，time=$time".logE("PhonographActivity")

                    durationTv.visible(true)
                    durationTv.text = "点击结束录制(${time / 1000}s)"
                    fl.visible(true)
                    ivRecord.apply {
                        visible(true)
                        setImageResource(R.drawable.icon_voice_record_dialog_recording)
                    }
                    prv.apply {
                        visible(true)
                        pressing = true
                        progress = (time.toFloat() / 1000f) * 12 * 2
                    }

                    if (time > 15 * 1000) {
                        stopRecord()
                    }
                }

                override fun onStop(time: Long, filePath: String?) {//录音结束，filePath为保存路径
                    if (isFinishing) {
                        return
                    }
                    mVoiceUrl = filePath
                    mDuration = "${time / 1000}"
                    "onStop:filePath=$filePath，time=$time".logE("PhonographActivity")
                    mRecordStatus = false
                    mDeleteStatus = false
                    if (time > 6 * 1000) {
                        recordStop()
                    } else {
                        //controlAnim(AnimState.STOP)
                        animPlayOrPause.currentState = false
                        HnUiUtils.getString(R.string.record_user_hint_tim2e)?.toast()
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

    override fun getContentViewId() = R.layout.activity_phonograph

    private fun setDefAnimSetting(anim: ValueAnimator, time: Long = 1500) = anim.apply {
        duration = time
        repeatCount = Animation.INFINITE
    }

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setImmersionStatue()
        HnStatusBarCompat.changeToLightStatusBar(this)
        setShowTitleBar(false)
        setSwipeBackEnable(false)
        this.addRelateStatusBar(viewStatus)
        loading.apply {
            setEmptyText(HnUiUtils.getString(R.string.now_phonograph_info))
            setLoadViewState(HnLoadingLayout.Loading, loading)
            setOnReloadListener(this@PhonographActivity)
        }
        initUserInfo()


        //获取用户留声机数据
        mPhonographBiz.userPhonograph()
        updatePrvProgress()
        initUploadListener()
        initListener()
    }

    private fun initUserInfo() {
        hearIcon.setControllerDefUrlNoPlace(HnUserControl.getInstance().userAvatar)
        if (1 == HnUserControl.getInstance().userSex) { //男
            rootView.background = resources.getDrawable(R.drawable.icon_boy_bg)
            pointerIv.setImageResource(R.drawable.icon_pointer_boy)
            noteLeft.setImageResource(R.drawable.icon_boy_yf_left)
            noteRightOne.setImageResource(R.drawable.icon_boy_yf_right)
            recordIv.setImageResource(R.drawable.icon_turntable_boy)
        } else {
            rootView.background = resources.getDrawable(R.drawable.icon_girl_bg)
            pointerIv.setImageResource(R.drawable.icon_pointer_girl)
            noteLeft.setImageResource(R.drawable.icon_girl_yf_left)
            noteRightOne.setImageResource(R.drawable.icon_girl_yf_right)
            recordIv.setImageResource(R.drawable.icon_turntable_girl)
        }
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
                    mPhonographBiz.updatePhonograph(fadeInTextView.text.toString(), key, mDuration)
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
                HnToastUtils.showCenterToast(  msg)
            }
        })
    }

    private fun initListener() {
        backIv.setOnClickListener { finish() }

        //录音
        rlProgres.onClick {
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


        //播放 或者 暂停
        tvPlay.onClick {
            try {
                if (MediaManager.isPlaying()) {
                    stopPlayVoice()
                } else {
                    tvPlay.apply {
                        setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_voice_record_pause2), null, null)
                        text = "暂停播放"
                    }
                    takeIf { !TextUtils.isEmpty(mVoiceUrl) }?.run {
                        MediaManager.playSound(mVoiceUrl, {
                            tvPlay.apply {
                                setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_record_voice_play2), null, null)
                                text = "点击试听"
                            }
                            animPlayOrPause.currentState = false
                            updatePrvProgress()
                        }, MediaPlayer.OnPreparedListener {
                            animPlayOrPause.currentState = true
/*                            takeUnless { mDuration.isEmpty() }?.run {}*/
                        })
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        //重新录制
        ivRerecord.onClick { iv ->
            takeIf { isFinishing || iv.visibility != View.VISIBLE }?.run { return@onClick }
            if (MediaManager.isPlaying())
                animPlayOrPause.currentState = false

            mDuration = "0"
            mRecordStatus = false
            updatePrvProgress()
            haveNoVoice()
            MediaManager.pause()
            MediaManager.release()
            HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        }

        tvFinish.onClick {
            if (isFinishing) {
                return@onClick
            }
            stopPlayVoice()
            if (mDeleteStatus) {
                CommDialog.newInstance(this@PhonographActivity)
                        .setTitleShow(false)
                        .setContent("确定要删除录音吗？")
                        .setClickTwoListener(object : CommDialog.TwoSelDialog {
                            override fun leftClick() {}
                            override fun rightClick() {
                                mPhonographBiz.deletePhonograph()
                            }
                        })
                        .showDialog()
                return@onClick
            }
            if (mVoiceUrl.isNullOrEmpty()) {
                setTipDialog(HnUiUtils.getString(R.string.record_user_hint_tim2e), HnTipDialog.Builder.ICON_TYPE_FAIL) {
                    mAudioRecordUtils.stopRecord()
                    haveNoVoice()
                }
            } else if (fadeInTextView.text.toString().isEmpty()) {
                setTipDialog("留声机标签文本不能为空~", HnTipDialog.Builder.ICON_TYPE_FAIL)
            } else {
                showDoing("", null)
                HnUpLoadControl.getTenSign(mVoiceUrl, HnUpLoadControl.UploadVoice, null)
            }
        }
    }

    private fun stopPlayVoice() {
        //停止音符动画和头像动画
        if (MediaManager.isPlaying())
            animPlayOrPause.currentState = false
        tvPlay.apply {
            setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_record_voice_play2),
                    null, null)
            text = "点击试听"
        }
        MediaManager.pause()
        MediaManager.release()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
    }


    /***
     * 开始录音
     */
    private fun startRecord() {
        animPlayOrPause.currentState = true
        //controlAnim(AnimState.START)
        mDisposable?.dispose()
        mDisposable = RxPermissions(this)
                .request(Permission.RECORD_AUDIO, Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE)
                .subscribe(Consumer { granted ->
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
    private fun haveVoice(data: HnUserPhonographModel.DBean) {
        bottomBtnGroup.visible(true)

        ivRerecord.invisible(false)

        rlProgres.visible(false)
        durationTv.visible(false)
        prv.visible(false)
        fl.visible(false)
        ivRecord.visible(false)


        fadeInTextView.setOnEditorActionListener { _, _, event -> event.keyCode == KeyEvent.KEYCODE_ENTER }
        tvPlay.text = "点击试听"

        with(data) {
            fadeInTextView.setTextString(phonograph_text)
                    .startFadeInAnimation()
                    .setTextAnimationListener {}

            mVoiceUrl = phonograph_voice_url
            mDeleteStatus = true
            when (phonograph_status) {
                "pass" -> {
                    phonographIsPass = true
                    checkState.visibility = View.INVISIBLE
                    tvFinish.visible(true)
                    tvFinish.text = ""
                    tvFinish.setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_clear_sound),
                            null, null)
                    fadeInTextView.isEnabled = true
                }
                "wait" -> {
                    phonographIsPass = false
                    checkState.visibility = View.VISIBLE
                    checkState.text = "审核中"
                    tvFinish.invisible(false)
                    fadeInTextView.isEnabled = false
                }
                else -> {
                    phonographIsPass = false
                    checkState.visibility = View.VISIBLE
                    checkState.text = "审核不通过"
                    tvFinish.visible(true)
                    tvFinish.text = ""
                    tvFinish.setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_clear_sound),
                            null, null)
                    fadeInTextView.isEnabled = false
                }
            }
        }
    }


    //没有语音
    private fun haveNoVoice() {

        bottomBtnGroup.visible(false)
        rlProgres.visible(true)

        ivRecord.apply {
            visible(true)
            setImageResource(R.drawable.icon_voice_record_dialog_pause)
        }

        durationTv.apply {
            visible(true)
            durationTv.text = "添加6s-15s的语音"
        }
        prv.visible(false)
        fl.visible(false)
    }

    //开始录音
    private fun recordStart() {
        takeIf { isFinishing }?.run { return }
        mRecordStatus = true
        mAudioRecordUtils.startRecord(this)
        bottomBtnGroup.visible(false)
    }

    //停止录音
    private fun recordStop() {
        //controlAnim(AnimState.STOP)
        animPlayOrPause.currentState = false
        ivRecord.visible(false)
        prv.visible(false)
        fl.visible(false)
        durationTv.visible(false)

        bottomBtnGroup.visible(true)
        tvPlay.apply {
            setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_voice_record_dialog_play_play),
                    null, null)
            text = "点击试听"
        }

        tvFinish.apply {
            visible(true)
            setCompoundDrawablesWithIntrinsicBounds(null, resources.getDrawable(R.drawable.icon_record_voice_finish2),
                    null, null)
            text = "完成"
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

        fun actionStart(activity: Activity) {
            activity.startActivity<PhonographActivity>()
        }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }
        done()
        if (HnPhonographBiz.UPDATE_PHONOGRAPH == type) {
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
        } else if (HnPhonographBiz.DELETE_PHONOGRAPH_DATA == type) {
            fadeInTextView.isEnabled = true
            mDeleteStatus = false
            mDuration = "0"
            phonographIsPass = false
            checkState.visibility = View.INVISIBLE
            haveNoVoice()
            ivRerecord.invisible(true)
        } else if (HnPhonographBiz.USER_PHONOGRAPH == type) {
            if (obj is HnUserPhonographModel) {
                this.userPhonographData = obj
                loading.setLoadViewState(HnLoadingLayout.Success, loading)
                if (obj.d.phonograph_voice_url.isEmpty()) {
                    haveNoVoice()
                } else {
                    haveVoice(obj.d)
                }
                if (obj.d.sample_user_voice_url.isNullOrEmpty()) {
                    viewExamplesTv.visible(false)
                } else {
                    viewExamplesTv.visible(true)
                    viewExamplesTv.setOnClickListener {
                        userPhonographData?.let {
                            PhonographDialog.getInstance(
                                    obj.d.sample_user_nickname,
                                    obj.d.sample_user_number,
                                    false,
                                    obj.d.sample_user_text,
                                    obj.d.sample_user_voice_url,
                                    "", obj.d.sample_user_avatar).show(supportFragmentManager)
                        }
                    }
                }
            } else {
                loading.setLoadViewState(HnLoadingLayout.Empty, loading)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }
        done()
        if (HnPhonographBiz.UPDATE_PHONOGRAPH == type) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL)
        } else if (HnPhonographBiz.USER_PHONOGRAPH == type) {
            loading.setLoadViewState(HnLoadingLayout.Error, loading)
        }
    }

    override fun onReload(v: View?) {
        mPhonographBiz.userPhonograph()
    }

    override fun onDestroy() {
        super.onDestroy()
        pointerIvAnim.cancel()
        noteLeftAnim.cancel()
        noteRightAnim.cancel()
        hearIconAnim.cancel()
        delayedResume.cancel()

        MediaManager.release()
    }
}

data class VoiceSignUpdateModel(
        val voice_url: String,
        val duration: String
)
