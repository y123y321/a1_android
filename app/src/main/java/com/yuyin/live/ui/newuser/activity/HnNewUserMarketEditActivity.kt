package com.yuyin.live.ui.newuser.activity

import android.app.Activity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.SimpleItemAnimator
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.ext.onClick
import com.hn.library.ext.viewId
import com.hn.library.ext.visible
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Min
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnToastUtils
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.BaseResponseModel
import com.reslibrarytwo.model.HnNewMarketInfoModel
import com.yuyin.live.R
import com.yuyin.live.ui.newuser.adapter.HnNewUserMarketEditAdapter
import com.yuyin.live.biz.HnNewMarketBiz
import com.yuyin.live.ui.newuser.dialog.HnEditVoiceDialog
import com.hn.library.ext.*
import com.yuyin.live.ui.web.HnWebActivity

class HnNewUserMarketEditActivity : BaseActivity(), BaseRequestStateListener {

    private val MAX_COUNT = 50

    private val tvCommit by viewId<TextView>(this, R.id.tvCommit)
    private val tvCloseMarket by viewId<TextView>(this, R.id.tvCloseMarket)
    private val tvSave by viewId<TextView>(this, R.id.tvSave)
    private val rvSkill by viewId<RecyclerView>(this, R.id.rvSkill)
    private val mLoadingLayout by viewId<HnLoadingLayout>(this, R.id.mLoadingLayout)
    private val llUpdateBtn by viewId<LinearLayout>(this, R.id.llUpdateBtn)

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnNewUserMarketEditAdapter().apply {
            setOnItemClickListener { _, _, position ->
                takeIf { position < 0 || position >= data.size }?.run { return@setOnItemClickListener }
                data[position].apply {
                    selected = if ("Y" == selected) "N" else "Y"
                }
                notifyItemChanged(position + headerLayoutCount)
            }
        }
    }
    private val mHeaderView by lazy(LazyThreadSafetyMode.NONE) { LayoutInflater.from(this).inflate(R.layout.header_new_user_market, null) }
    private lateinit var mEdSign: EditText
    private lateinit var mTvNum: TextView
    private lateinit var ivAddVoice: ImageView
    private lateinit var llRecord: LinearLayout
    private lateinit var rlVoice: RelativeLayout
    private lateinit var ivPlay: ImageView
    private lateinit var mIvAnim: FrescoImageView
    private lateinit var mTvLong: TextView
    private lateinit var ivDeleteVoice: ImageView

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnNewMarketBiz().apply { setListener(this@HnNewUserMarketEditActivity) } }

    private var mVoiceUrl = ""
    private var mDuration = ""

    override fun getContentViewId(): Int = R.layout.activity_hn_new_user_market_edit

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "萌新集市"
        setShowBack(true)

        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout)

        initHeaderView()
        initEditText()
        initRv()
        initListener()
    }

    private fun initListener() {
        ivAddVoice.onClick {
            takeIf { mVoiceUrl.isEmpty() }?.run {
                HnEditVoiceDialog
                        .getInstance(mVoiceUrl, mDuration) { url, duration ->
                            mVoiceUrl = url
                            mDuration = duration
                            updateVoiceStatus()
                        }
                    .show(supportFragmentManager)
            }
        }
        rlVoice.onClick {
            if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧")
                return@onClick
            }
            takeUnless { mVoiceUrl.isEmpty() }?.run {
                if (MediaManager.isPlaying()) {
                    setPlayingStop()
                } else {
                    ivPlay.setImageResource(R.drawable.icon_new_user_market_voice_pause)
                    mIvAnim.setControllerDefRes(R.drawable.icon_main_wave_gif_big, Width_Size_Min)
                    MediaManager.playSound(mVoiceUrl) { setPlayingStop() }
                }
            }
        }
        ivDeleteVoice.onClick {
            mVoiceUrl = ""
            mDuration = ""
            updateVoiceStatus()
        }
    }

    private fun setPlayingStop() {
        MediaManager.pause()
        MediaManager.release()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        mIvAnim.setControllerDefRes(R.drawable.icon_main_wave_gif_big_1)
        ivPlay.setImageResource(R.drawable.icon_new_user_market_voice_play)
    }

    private fun initHeaderView() {
        mEdSign = mHeaderView.findViewById(R.id.mEdSign)
        mTvNum = mHeaderView.findViewById(R.id.mTvNum)
        ivAddVoice = mHeaderView.findViewById(R.id.ivAddVoice)
        llRecord = mHeaderView.findViewById(R.id.llRecord)
        rlVoice = mHeaderView.findViewById(R.id.rlVoice)
        ivDeleteVoice = mHeaderView.findViewById(R.id.ivDeleteVoice)
        mTvLong = mHeaderView.findViewById(R.id.mTvLong)
        ivPlay = mHeaderView.findViewById(R.id.ivPlay)
        mIvAnim = mHeaderView.findViewById(R.id.mIvAnim)
    }

    private fun initRv() {
        rvSkill.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnNewUserMarketEditActivity)
            itemAnimator?.let { it ->
                it.changeDuration = 0
                takeIf { it is SimpleItemAnimator }?.run { (it as? SimpleItemAnimator)?.supportsChangeAnimations = false }
            }
            adapter = mAdapter.run {
                addHeaderView(mHeaderView)
                this
            }
        }
    }

    private fun initEditText() {
        mTvNum.text = "${mEdSign.text.toString().length}/$MAX_COUNT"
        mEdSign.addTextChangedListener(object : TextWatcher {
            private var temp: CharSequence? = null
            private var editStart = 0
            private var editEnd = 0
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                temp = s
            }

            override fun afterTextChanged(s: Editable) {
                editStart = mEdSign.selectionStart
                editEnd = mEdSign.selectionEnd
                temp?.let {
                    if (it.length <= MAX_COUNT) {
                        mTvNum.text = "${it.length}/$MAX_COUNT"
                    }
                    if (it.length > MAX_COUNT) {
                        try {
                            s.delete(editStart - 1, editEnd)
                            val tempSelection = editStart
                            mEdSign.text = s
                            mEdSign.setSelection(tempSelection)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
        })
    }

    override fun getInitData() {
        mBiz.getNewMarketInfo()
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }
        done()
        when (type) {
            mBiz.newMarketInfoModel -> {
                val model = obj as? HnNewMarketInfoModel
                if (model == null || model.d == null || model.d.list == null || model.d.list.isEmpty()) {
                    mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout)
                    return
                }
                model.d.apply {
                    initSubTitle(rule_url)
                    initOpenStatus(new_market_user_status, new_market_user_desc)
                    initContentAndVoiceInfo(new_market_user_desc)
                    mVoiceUrl = new_market_user_voice_url
                    mDuration = new_market_user_duration
                    updateVoiceStatus()
                    mAdapter.setList(list)
                }
                mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout)
            }
            mBiz.closeMarketInfoModel -> finish()
            mBiz.updateMarketInfoModel -> {
                (obj as? BaseResponseModel)?.m?.let { if (it.isNotEmpty()) it.toast() }
                finish()
            }
            else -> {
            }
        }

    }

    private fun initContentAndVoiceInfo(newMarketUserDesc: String?) {
        mEdSign.setText(if (newMarketUserDesc.isNullOrEmpty()) {
            mTvNum.text = "0/$MAX_COUNT"
            ""
        } else {
            mTvNum.text = "${newMarketUserDesc.length}/$MAX_COUNT"
            newMarketUserDesc
        })
    }

    private fun updateVoiceStatus() {
        if (mVoiceUrl.isEmpty()) {
            llRecord.visible(true)
            rlVoice.visible(false)
            ivDeleteVoice.visible(false)
        } else {
            llRecord.visible(false)
            rlVoice.visible(true)
            ivDeleteVoice.visible(true)
        }
        mTvLong.text = "$mDuration''"
        setPlayingStop()
    }

    private fun commitNewMarketInfo() {
        if (mEdSign.text == null || mEdSign.text.toString().isEmpty()) {
            "请填写5~50字的营业宣言哦~".toast()
            return
        }
        if (mEdSign.text.toString().length < 5 || mEdSign.text.toString().length > 50) {
            "请填写5~50字的营业宣言哦~".toast()
            return
        }
        val sbIds = StringBuilder()
        mAdapter.data.forEach { model ->
            if ("Y" == model.selected) {
                sbIds.append(model.skill_id).append(",")
            }
        }
        if (sbIds.toString().isEmpty()) {
            "至少要勾选一个技能哦~".toast()
            return
        }
        showDoing("", null)
        mBiz.updateMarketInfo(mEdSign.text.toString(), mVoiceUrl, mDuration, sbIds.toString().removeEnd())
    }

    private fun initOpenStatus(newMarketUserStatus: String?, new_market_user_desc: String?) {
        when (newMarketUserStatus) {
            "open" -> {
                tvCommit.visible(false)
                llUpdateBtn.visible(true)
                tvSave.onClick { commitNewMarketInfo() }
                tvCloseMarket.onClick { mBiz.closeMarketInfo(new_market_user_desc) }
            }
            "close" -> {
                tvCommit.apply {
                    visible(true)
                    onClick { commitNewMarketInfo() }
                }
                llUpdateBtn.visible(false)
            }
            "disable" -> {
                tvCommit.apply {
                    visible(true)
                    onClick { "暂时无法开启萌新集市，如有疑问请联系客服".toast() }
                }
                llUpdateBtn.visible(false)
            }
            else -> {
                tvCommit.visible(false)
                llUpdateBtn.visible(false)
            }
        }
    }

    private fun initSubTitle(rule_url: String?) {
        mSubtitle?.apply {
            text = ""
            onClick { rule_url?.let { url -> HnWebActivity.luncher(this@HnNewUserMarketEditActivity, "", url, HnWebActivity.Banner) } }
        }
        setShowSubTitle(true)
        setSubLeftDrawable(R.drawable.icon_question_black)
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }
        done()
        if (mBiz.newMarketInfoModel == type) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout)
        } else {
            msg?.toast()
        }
    }

    companion object {

        fun actionStart(activity: Activity) {
            activity.startActivity<HnNewUserMarketEditActivity>()
        }
    }
}
