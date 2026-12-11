package com.example.redpacketlibrary.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.core.content.ContextCompat
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.widget.TextView
import com.alibaba.android.arouter.launcher.ARouter
import com.example.redpacketlibrary.R
import com.hn.library.base.BaseActivity
import com.hn.library.config.LyRedpacketContents.*
import com.hn.library.config.HnUrl
import com.hn.library.config.LyRedpacketContents
import com.hn.library.config.NetConstant
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.ext.onClick
import com.hn.library.ext.onClicks
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.livedatabus.LiveDataBus.with
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnServiceErrorUtil
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.utils.HnUtils
import com.lzy.okgo.OkGo
import com.rance.chatui.enity.IMMessageImpl
import com.rance.chatui.enity.MessageBuilder
import com.rance.chatui.enity.MessageInfo
import com.rance.chatui.enity.MessageType
import com.rance.chatui.imsdk.ChatSendMessageUtil
import com.rance.chatui.util.ChatUiUtils
import com.reslibrarytwo.event.EventBusBean
import com.reslibrarytwo.model.BaseResponseModel
import com.tencent.imsdk.v2.V2TIMMessage
import kotlinx.android.synthetic.main.activity_red_packet.*
import kotlinx.android.synthetic.main.fragment_send_redpack.*

class LyRedpackSendPriActivity : BaseActivity() {

    var mMaxCoin: Int = 500000;
    var mMinCoin: Int = 100;
    var mOtherUserId: String? = null
    var mOtherUserName: String? = null
    var mOtherUserAvatar: String? = null

    companion object {
        fun luncher(
            activity: Activity,
            otherUserId: String,
            otherUserName: String,
            otherUserAvatar: String
        ) {
            activity.startActivity(
                Intent(activity, LyRedpackSendPriActivity::class.java)
                    .putExtra("otherUserId", otherUserId)
                    .putExtra("otherUserName", otherUserName)
                    .putExtra("otherUserAvatar", otherUserAvatar)
            )
        }
    }


    override fun getContentViewId(): Int {
        return R.layout.activity_send_pri_redpack;
    }

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(true)
        setTitle(R.string.send_redpacket)
        setShowBack(true)
        setToolbarColor(R.color.comm_text_color_order_price)
        mBack.setImageResource(R.drawable.icon_white_back)
        setColorStatue(R.color.comm_text_color_order_price, false)
        mTitle.setTextColor(ContextCompat.getColor(this,R.color.white))
        mOtherUserId = intent.getStringExtra("otherUserId");
        mOtherUserName = intent.getStringExtra("otherUserName");
        mOtherUserAvatar = intent.getStringExtra("otherUserAvatar");

    }


    override fun onResume() {
        super.onResume()
        if (mTvHaveCoin != null) {
            mTvHaveCoin!!.text =
                HnAppConfigUtil.getCoinName() + "余额" + HnUserControl.getInstance().userCoin
        }
    }

    override fun getInitData() {


        mEtCoin.hint = "${mMinCoin}-${mMaxCoin}"
        setServeCoin(0)
        mTvTopHint.visibility = View.INVISIBLE
        mTvCoinName1.text = HnAppConfigUtil.getCoinName() + "金额"
        mTvCoinName2.text = HnAppConfigUtil.getCoinName()
        mTvCoinName3.text = HnAppConfigUtil.getCoinName()

        mTvRecharge.setOnClickListener {
            ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app").navigation()
        }
        mLlClick.setOnClickListener {
            HnUtils.hideSoftInputFrom(this, mEtCoin, mEtRemark)
        }
        mEtCoin.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                setTopHint(s.toString())
                if (TextUtils.isEmpty(s)) {

                    setServeCoin(0)
                } else {

                    setServeCoin(s.toString().toInt())
                }

            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }

        })

        mTvSend.onClick {
            if (HnUserControl.getInstance().isTouristUser) {
                ARouter.getInstance().build("/main/HnBindPhoneHintActivity", "app").navigation()
                return@onClick
            }
            if (TextUtils.isEmpty(mEtCoin.text.toString()) || Integer.parseInt(mEtCoin.text.toString()) < mMinCoin) {
                HnToastUtils.showToastShort("钻石金额最小为${mMinCoin}")
                return@onClick
            }
            if (Integer.parseInt(mEtCoin.text.toString()) > mMaxCoin) {
                HnToastUtils.showToastShort("钻石金额最大为${mMaxCoin}")
                return@onClick
            }
            if (!HnUserControl.getInstance().userCoinEnough(mEtCoin.text.toString())) {
                CommDialog.newInstance(this)
                    .setClickTwoListener(object : CommDialog.TwoSelDialog {
                        override fun leftClick() {}
                        override fun rightClick() {
                            ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app")
                                .navigation()
                        }
                    }).setContent(HnUiUtils.getString(R.string.user_coin_not_enough)).showDialog()
                return@onClick
            }
            mTvSend.isEnabled=false

            send(mEtCoin.text.toString(), mEtRemark.text.toString())

        }
        ChatUiUtils.saveKeyboardHeight(this)
    }

    fun setServeCoin(coin: Int) {
        var serve = (coin * HnAppConfigUtil.getPrivateRedpacketRate() / 100);
        mTvNeedServe.text =
            String.format(
                getString(R.string.redpacker_serve_num),
                serve.toString(),
                HnAppConfigUtil.getCoinName()
            )
        mTvNeedCoin.text = (serve + coin).toString()
    }

    fun send(coin: String?, content: String?) {
        showDoing("",null)
        val map = HnHashMap()
        //content： "", money: "", to_user_id: ""
        if (TextUtils.isEmpty(content)) {
            map["content"] = "恭喜发财,大吉大利"
        } else {
            map["content"] = content
        }
        map["money"] = coin
        map["to_user_id"] =mOtherUserId
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.LIVE_SEND_REDPACKET))
            .params(map)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                    map["content"]
                        ?.let {
                            sendRedpacketMessage(it, coin.toString(), LyRedpacketContents.Open_Have)
                        }
                    if (isFinishing) return
//                    mTvSend.isEnabled=true;
                    done()
                    HnToastUtils.showCenterToast("发送成功")
                    finish()
                }

                override fun onRequestFailure(errCode: Int, msg: String) {
                    if (isFinishing) return
                    done()
                    mTvSend.isEnabled=true;
                    if (HnServiceErrorUtil.NEED_REAL_NAME == errCode) {
                        CommDialog.newInstance(this@LyRedpackSendPriActivity)
                            .setClickTwoListener(object : CommDialog.TwoSelDialog {
                                override fun leftClick() {}
                                override fun rightClick() {
                                    if ("R" == HnUserControl.getInstance().userInfo.user_certification_flg || "C" == HnUserControl.getInstance().userInfo.user_certification_flg) {
                                        ARouter.getInstance()
                                            .build("/main/HnRealNameStateActivity", "app")
                                            .navigation()
                                    } else {
                                        ARouter.getInstance()
                                            .build("/main/HnRealNameActivity", "app").navigation()
                                    }
                                }
                            }).setContent("发送红包需要实名认证哦~")
                            .setRightText(HnUiUtils.getString(R.string.to_realname)).showDialog()
                    } else {
                        HnToastUtils.showCenterToast(msg)
                    }
                }
            })
    }


    fun setTopHint(coin: String) {
        try {
            if (TextUtils.isEmpty(coin)) {
                mTvTopHint.visibility = View.INVISIBLE
                mTvSend.solid = ContextCompat.getColor(this, R.color.comm_bg_ddd)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(coin) < mMinCoin) {
                mTvTopHint.text = "钻石金额最小为${mMinCoin}"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(this, R.color.comm_bg_ddd)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(coin) > mMaxCoin) {
                mTvTopHint.text = "钻石金额最大为${mMaxCoin}"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(this, R.color.comm_bg_ddd)
                mTvSend.isEnabled = false
            } else if (!HnUserControl.getInstance().userCoinEnough(coin)) {
                mTvTopHint.setText(R.string.user_coin_not_enough)
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(this, R.color.comm_bg_ddd)
                mTvSend.isEnabled = false
            } else if (!TextUtils.isEmpty(coin)) {
                mTvTopHint.visibility = View.INVISIBLE
                mTvSend.isEnabled = true
                mTvSend.solid = ContextCompat.getColor(this, R.color.comm_color_follow)
            }
        } catch (e: Exception) {
            mTvSend.solid = ContextCompat.getColor(this, R.color.comm_bg_ddd)
            mTvSend.isEnabled = false
        }

    }

    private fun sendRedpacketMessage(content: String, coin: String, state: String) {
        val redpacketMessage = MessageBuilder.createRedpacketMessage(
            mOtherUserId,
            MessageType.P2P,
            content
        )
        redpacketMessage.repacket_coin = coin
        redpacketMessage.repacket_state = state
        redpacketMessage.repacket_content = content
        setMessageUserAndDestory(redpacketMessage, false)
        val messageInfo = MessageInfo(redpacketMessage)

        ChatSendMessageUtil.getInstence().sendP2PMessage(
            mOtherUserId,
            messageInfo,
            true,
            object : ChatSendMessageUtil.OnMessageSendListener {
                override fun onSuccess(
                    messageInfo: MessageInfo?,
                    msg: V2TIMMessage?,
                    isStranger: String?
                ) {

                    with<Any>(BusConstant.Setting.PRIVATE_SEND_REDPACKET).postStickData(
                        EventBusBean(
                            0,
                            isStranger,
                            messageInfo,
                            msg
                        )
                    )
                }

                override fun onFailure(
                    code: Int,
                    desc: String?,
                    msg: V2TIMMessage?,
                    messageInfo: MessageInfo?,
                    forbid: Boolean
                ) {
                    with<Any>(BusConstant.Setting.PRIVATE_SEND_REDPACKET)
                        .postStickData(
                            EventBusBean(
                                code,
                                desc,
                                messageInfo,
                                if (forbid) "Y" else "N"
                            )
                        )
                    if (isFinishing) return
                    HnToastUtils.showCenterToast(desc)
                }
            })
    }

    private fun setMessageUserAndDestory(message: IMMessageImpl, destory: Boolean) {
        message.readType = if (destory) MessageType.READ_ONCE else MessageType.READ_NORAML
        message.toUser = IMMessageImpl.UserBean(
            mOtherUserAvatar, mOtherUserId, mOtherUserName
        )
        message.fromUser = IMMessageImpl.UserBean(
            HnUserControl.getInstance().userAvatar,
            HnUserControl.getInstance().userId,
            HnUserControl.getInstance().userName
        )
    }

    override fun onDestroy() {
        super.onDestroy()
        mEtCoin?.addTextChangedListener(null)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        return if (keyCode == KeyEvent.KEYCODE_BACK) {
            false
        } else {
            super.onKeyDown(keyCode, event)
        }
    }

}