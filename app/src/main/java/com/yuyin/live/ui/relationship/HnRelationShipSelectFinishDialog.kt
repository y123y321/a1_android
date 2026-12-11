package com.yuyin.live.ui.relationship

import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnServiceErrorUtil
import com.hn.library.writelog.HnWriteLogSDCard
import com.reslibrarytwo.bean.HnChatFriendMsgBean
import com.yuyin.live.R
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity
import com.yuyin.live.ui.chat.activity.HnChatActivity
import com.yuyin.live.biz.HnRelationShipBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.setBitmapSample
import com.hn.library.ext.toast
import com.hn.library.fresco.Width_Size_Max
import com.yuyin.live.ui.relationship.model.HnRelationShipApplyBuildModel
import com.yuyin.live.ui.relationship.model.HnRelationShipTypeModel
import com.yuyin.live.ui.relationship.util.HnRelationShipUtil

/**
 * @Author: weijun
 * @Date: 2021/10/18 10:00
 * @Description:
 */
class HnRelationShipSelectFinishDialog : BaseDialogFragment,BaseRequestStateListener{

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val TAG = HnRelationShipSelectFinishDialog::class.simpleName

    private val MAX_COUNT = 12
    private val userHeaderUrl by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_HEADER,"") ?: "" }
    private val mUserId by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_USER_ID,"") ?: "" }
    private val username by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_USER_NAME,"") ?: "" }
    private var tvUserHaveCoin:TextView ?= null

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnRelationShipBiz().apply { setListener(this@HnRelationShipSelectFinishDialog) } }

    override fun initView(rootView: View?) {
        val model: HnRelationShipTypeModel.DBean.ListBean? = arguments?.getParcelable(PARAM_MODEL)
        if (model == null){
            dismissAllowingStateLoss()
            return
        }
        rootView?.apply {
            findViewById<ImageView>(R.id.ivBack)?.onClick { dismissAllowingStateLoss() }

            val mEdSign:EditText = findViewById(R.id.mEdSign)
            val mTvNum:TextView = findViewById(R.id.mTvNum)
            mTvNum.text = "${mEdSign.text.toString().length}/$MAX_COUNT"
            initEditListener(mEdSign, mTvNum)

            model.apply {
                //发起人
                HnRelationShipUtil.setUserRelationHeader(
                        intimacy_category_id,intimacy_category_num,HnUserControl.getInstance().userAvatar,
                        findViewById(R.id.fivHeaderLeft),findViewById(R.id.ivRelationBordeLeft),findViewById(R.id.tvRelationLvLeft)
                )
                setHeartImg(findViewById(R.id.ivHeartLeft),intimacy_category_id)
                findViewById<FrescoImageView>(R.id.fivGiftLogo)?.setControllerDefUrl(intimacy_category_icon_2,
                    Width_Size_Max)
                setHeartImg(findViewById(R.id.ivHeartRight),intimacy_category_id)
                //接收人
                HnRelationShipUtil.setUserRelationHeader(
                        intimacy_category_id,intimacy_category_num,userHeaderUrl,
                        findViewById(R.id.fivHeaderRight),findViewById(R.id.ivRelationBorderRight),findViewById(R.id.tvRelationLvRight)
                )
                findViewById<TextView>(R.id.tvTtCoin)?.text = intimacy_category_price

                findViewById<TextView>(R.id.tvRelationLvLeft).text =intimacy_category_name //HnRelationShipUtil.getRelationShipType(intimacy_category_id)
                findViewById<TextView>(R.id.tvRelationLvRight).text = intimacy_category_name//HnRelationShipUtil.getRelationShipType(intimacy_category_id)

                if (!TextUtils.isEmpty(intimacy_category_declaration)){
                    mEdSign.setText(intimacy_category_declaration)
                }
                findViewById<TextView>(R.id.tvSure)?.onClick {
                    try {
                        val msg = mEdSign.text.toString().trim()
                        if (TextUtils.isEmpty(msg)) {
                            "请填写你们的关系宣言~".toast()
                            return@onClick
                        }
                        try {
                            if (intimacy_category_price.toInt() > HnUserControl.getInstance().userCoin.toInt()) {
                                showCommDialog()
                            }
                        } catch (e: Exception) {
                            HnWriteLogSDCard.writeLog(TAG, e.message)
                        }
                        showDoing("", null)
                        mBiz.applyBuildRelationShip(mUserId, intimacy_category_id, msg)
                    } catch (e: Exception) {
                        dismissAllowingStateLoss()
                    }
                }
            }
            tvUserHaveCoin = findViewById(R.id.tvUserHaveCoin)
            tvUserHaveCoin?.text = "${HnUserControl.getInstance().userCoin}${HnAppConfigUtil.getCoinName()}"
            findViewById<TextView>(R.id.tvRecharge)?.onClick { mActivity?.let { act -> HnRechargeCoinActivity.luncher(act) } }
        }
    }

    override fun onResume() {
        super.onResume()
        tvUserHaveCoin?.text = "${HnUserControl.getInstance().userCoin}${HnAppConfigUtil.getCoinName()}"
    }

    private fun setHeartImg(iv:ImageView?,relationId:String){
        iv?.setBitmapSample(
                when (relationId) {
                    "5" -> R.drawable.icon_relationship_heart_lovers
                    "3" -> R.drawable.icon_relationship_heart_confidante
                    "2" -> R.drawable.icon_relationship_heart_brother
                    "1" -> R.drawable.icon_relationship_heart_attendant
                    else -> R.drawable.icon_relationship_heart_friend
                },1
        )
    }

    companion object{

        private const val PARAM_MODEL = "PARAM_MODEL"
        private const val PARAM_HEADER = "PARAM_HEADER"
        private const val PARAM_USER_ID = "PARAM_USER_ID"
        private const val PARAM_USER_NAME = "PARAM_USER_NAME"

        fun getInstance(listBean: HnRelationShipTypeModel.DBean.ListBean, userHeaderUrl: String, mUserId: String, username: String?):HnRelationShipSelectFinishDialog =
                HnRelationShipSelectFinishDialog(
                        DialogBuilder()
                                .setHeight(430)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_relationship_select_finish)
                ).apply { arguments = Bundle().apply {
                    putParcelable(PARAM_MODEL,listBean)
                    putString(PARAM_HEADER,userHeaderUrl)
                    putString(PARAM_USER_ID,mUserId)
                    putString(PARAM_USER_NAME,username)
                } }
    }

    private fun initEditListener(mEdSign: EditText?, mTvNum: TextView?) {
        if (mEdSign == null || mTvNum == null) return
        mEdSign.addTextChangedListener(object : TextWatcher {
            private var temp: CharSequence? = null
            private var editStart = 0
            private var editEnd = 0
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) { temp = s }
            override fun afterTextChanged(s: Editable) {
                editStart = mEdSign.selectionStart
                editEnd = mEdSign.selectionEnd
                temp?.let { sequence ->
                    if (sequence.length <= MAX_COUNT) {
                        mTvNum.text = "${sequence.length}/$MAX_COUNT"
                    }
                    if (sequence.length > MAX_COUNT) {
                        try {
                            s.delete(editStart - 1, editEnd)
                            mEdSign.setText(s)
                            mEdSign.setSelection(editStart)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
        })
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.RelationShipApplyBuild == type){
            (obj as HnRelationShipApplyBuildModel?)?.d?.apply {
                dismissAllowingStateLoss()
                if (!TextUtils.isEmpty(user_coin)){
                    HnUserControl.getInstance().userCoin = user_coin
                }
                mActivity?.let { act -> HnChatActivity.luncher(act, HnChatFriendMsgBean(mUserId, userHeaderUrl, username), false) }
                listener?.success()
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code){
            showCommDialog(msg)
        }else{
            msg?.toast()
        }
    }

    private fun showCommDialog(msg: String? = null){
        mActivity?.let {
            CommDialog
                    .newInstance(it)
                    .setTitleHint("余额不足")
                    .setContent(
                        HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                            HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                            msg,
                            "钻石不足，是否前往充值？"
                        )
                    )
                    .setRightText("去充值")
                    .setLeftText("取消")
                    .setClickTwoListener(object : CommDialog.TwoSelDialog{
                        override fun leftClick() {}
                        override fun rightClick() {
                            HnRechargeCoinActivity.luncher(it)
                        }
                    })
                    .show()
        }
    }

    private var listener:OnSuccessListener ?= null
    fun setListener(listener:OnSuccessListener):HnRelationShipSelectFinishDialog{
        this.listener = listener
        return this
    }
    interface OnSuccessListener{
        fun success()
    }
}
