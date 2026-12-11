package com.example.redpacketlibrary.fragment

import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.alibaba.android.arouter.launcher.ARouter
import com.example.redpacketlibrary.R
import com.example.redpacketlibrary.bean.ConditionModel
import com.example.redpacketlibrary.bean.CountDownTimeModel
import com.example.redpacketlibrary.dialog.RedpacketConditionDialog
import com.example.redpacketlibrary.dialog.RedpacketCountDownTimeDialog
import com.hn.library.base.BaseFragment
import com.hn.library.config.HnUrl
import com.hn.library.config.LyRedpacketContents.*
import com.hn.library.config.NetConstant
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.ext.onClick
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnServiceErrorUtil
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.utils.HnUtils
import com.lzy.okgo.OkGo
import com.rance.chatui.util.ChatUiUtils
import com.reslibrarytwo.model.BaseResponseModel
import kotlinx.android.synthetic.main.fragment_send_redpack.*


class LyRedpackSendFragment : BaseFragment() {

    var mMaxCoin: Int = 500000;
    var mMinCoin: Int = 100;
    var mMaxNum: Int = 200;
    var mMinNum: Int = 1;
    var mIsAll: Boolean = false
    var mRoomId: String? = null
    var mSelectTimeModel: CountDownTimeModel = RedpacketCountDownTimeDialog.mDataList[RedpacketCountDownTimeDialog.mDataList.size-1]
    var mSelectConditionModel: ConditionModel = RedpacketConditionDialog.mDataList[RedpacketConditionDialog.mDataList.size-1]

    companion object {
        fun newInstance(roomId: String, roomNum: String, isAll: Boolean): Fragment? {
            val bundle = Bundle()
            val fragment = LyRedpackSendFragment()
            bundle.putString("roomId", roomId)
            bundle.putString("roomNum", roomNum)
            bundle.putBoolean("isAll", isAll)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun getContentViewId(): Int {
        return R.layout.fragment_send_redpack;
    }

    override fun initView(
        inflater: LayoutInflater?,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) {
        mIsAll = arguments?.getBoolean("isAll", false)?:false
        mRoomId = arguments?.getString("roomId")?:"0"

    }

    override fun onResume() {
        super.onResume()
        if (mTvHaveCoin != null) {
            mTvHaveCoin!!.text =
                HnAppConfigUtil.getCoinName() + "余额" + HnUserControl.getInstance().userCoin
        }
    }

    override fun initData() {

        if (mIsAll) {
            mMinCoin = 20000
            mMaxNum = 500
            mTvSendTime.visibility = View.GONE
//            mCbSelectMic.visibility = View.GONE
        } else {
            mTvSendTime.visibility = View.GONE
//            mCbSelectMic.visibility = View.VISIBLE
        }
        mEtCoin.hint = "${mMinCoin}-${mMaxCoin}"
        mEtNum.hint = "${mMinNum}-${mMaxNum}"
        setServeCoin(0)
        mTvTopHint.visibility = View.INVISIBLE
        mTvCoinName1.text = HnAppConfigUtil.getCoinName() + "金额"
        mTvCoinName2.text = HnAppConfigUtil.getCoinName()
        mTvCoinName3.text = HnAppConfigUtil.getCoinName()

        mTvUserNum.text = "当前聊天室${arguments?.getString("roomNum")}人"
        mTvRecharge.setOnClickListener {
            ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app").navigation()
        }
        mLlClick.setOnClickListener {
            HnUtils.hideSoftInputFrom(mActivity, mEtCoin, mEtNum, mEtRemark)
        }

        mTvMinAmout.text = "*钻石金额最小为【${mMinCoin}】"
        mTvMinNum.text = "*红包个数最小为【${mMinNum}】"
        mEtCoin.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                setTopHint(s.toString(), mEtNum.text.toString())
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

        mEtCoin.setOnFocusChangeListener { v, hasFocus ->
            setInputBackground(mLlCoins, hasFocus)
        }

        mEtNum.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                setTopHint(mEtCoin.text.toString(), s.toString())
                if(s.toString().trim().isNullOrBlank()){
                    mTvUnit.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_gray_888A95))
                }else{
                    mTvUnit.setTextColor(ContextCompat.getColor(mActivity, R.color.white))
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }


        })


        mEtNum.setOnFocusChangeListener { v, hasFocus ->
            setInputBackground(mLlRedPacketNum, hasFocus)
        }

        mEtRemark.setOnFocusChangeListener { v, hasFocus ->
            setInputBackground(mEtRemark, hasFocus)
        }

        mEtCountDownTime.setOnFocusChangeListener { v,hasFocus ->
            setInputBackground(mLlCountDownTime, hasFocus)
            if (hasFocus){
                showCountDownTimeDialog()
            }
        }

        mEtCondition.setOnFocusChangeListener { v,hasFocus ->
            setInputBackground(mLlCondition, hasFocus)
            if (hasFocus){
                showConditionDialog()
            }
        }

        ///领取倒计时
        mEtCountDownTime.onClick {
            showCountDownTimeDialog()
            mEtCountDownTime.requestFocus();
        }

        mLlCountDownTime.onClick {
//            showCountDownTimeDialog()
            mEtCountDownTime.requestFocus()
        }
        mEtCountDownTime.setText(mSelectTimeModel.displayTime);

        ///领取条件
        mLlCondition.onClick {
//            showConditionDialog()
            mEtCondition.requestFocus()
        }

        mEtCondition.onClick {
            showConditionDialog()
            mEtCondition.requestFocus()
        }
        mEtCondition.setText(mSelectConditionModel.display);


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
                CommDialog.newInstance(mActivity)
                    .setClickTwoListener(object : CommDialog.TwoSelDialog {
                        override fun leftClick() {}
                        override fun rightClick() {
                            ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app")
                                .navigation()
                        }
                    }).setContent(HnUiUtils.getString(R.string.user_coin_not_enough)).showDialog()
                return@onClick
            }
            if (TextUtils.isEmpty(mEtNum.text.toString()) || Integer.parseInt(mEtNum.text.toString()) < mMinNum) {
                HnToastUtils.showToastShort("红包个数不得小于${mMinNum}")
                return@onClick
            }
            if (Integer.parseInt(mEtNum.text.toString()) > mMaxNum) {
                HnToastUtils.showToastShort("红包个数最大为${mMaxNum}")
                return@onClick
            }
            send(mEtCoin.text.toString(), mEtNum.text.toString(), mEtRemark.text.toString())

        }
        ChatUiUtils.saveKeyboardHeight(mActivity)
    }

    private fun setInputBackground(view: View, hasFocus: Boolean) {
        view.setBackgroundResource(
            if (hasFocus) {
                R.drawable.shape_redpacket_input_bg_focus
            } else {
                R.drawable.shape_redpacket_input_bg
            }
        )
    }

    private fun showCountDownTimeDialog(){
        fragmentManager?.let { fm ->
            RedpacketCountDownTimeDialog.newInstance().setOnSelectItemListener(
                RedpacketCountDownTimeDialog.OnSelectItemListener {
                    mSelectTimeModel = it
                    mEtCountDownTime.setText(it.displayTime)
                })
                .setSelectedModel(mSelectTimeModel)
                .show(fm,"");
        }
    }

    private fun showConditionDialog(){
        fragmentManager?.let { fm ->
            RedpacketConditionDialog.newInstance().setOnSelectItemListener(
                RedpacketConditionDialog.OnSelectItemListener {
                    mSelectConditionModel = it
                    mEtCondition.setText(it.display)
                })
                .setSelectedModel(mSelectConditionModel)
                .show(fm,"");
        }
    }
    fun setServeCoin(coin :Int){
       var serve= (coin*HnAppConfigUtil.getRedpacketRate()/100);
        mTvNeedServe.text =
            String.format(getString(R.string.redpacker_serve_num),serve.toString(),HnAppConfigUtil.getCoinName())
        mTvNeedCoin.text = (serve+coin).toString()
    }
    fun send(coin: String?, num: String?, content: String?) {
        val map = HnHashMap()
        if (TextUtils.isEmpty(content)) {
            map["content"] = "恭喜发财，大吉大利"
        } else {
            map["content"] = content
        }

        map["money"] = coin
        map["room_id"] = mRoomId
        //'all(全服),seat(麦上用户),room(房间)'
        var checked = mSelectConditionModel.value == 1
        when {
            mIsAll -> {
                map["get_type"] = Redpacket_Type_All
            }
            checked -> {
                map["get_type"] = Redpacket_Type_Seat
            }
            else -> {
                map["get_type"] = Redpacket_Type_Room
            }
        }
        map["list_count"] = num
        map["start_time"] = mSelectTimeModel.time.toString();
        ///这里后台添加了一个字段用来区分，全服红包并且是麦上用户的情况
        if(mIsAll && checked){
            map["on_seat"] = "Y"
        }else{
            map["on_seat"] = "N"
        }

        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SEND_REDPACKET))
            .params(map)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                    if (mActivity == null) return
                    HnToastUtils.showToastShort("发送成功")
                    mActivity.finish()
                }

                override fun onRequestFailure(errCode: Int, msg: String) {
                    if (mActivity == null) return
                    if (HnServiceErrorUtil.NEED_REAL_NAME == errCode) {
//                            CommDialog.newInstance(mActivity).setClickTwoListener(object : CommDialog.TwoSelDialog {
//                                override fun leftClick() {}
//                                override fun rightClick() {
//                                    if ("R" == HnUserControl.getInstance().userInfo.user_certification_flg || "C" == HnUserControl.getInstance().userInfo.user_certification_flg) {
//                                        ARouter.getInstance().build("/main/HnRealNameStateActivity", "app").navigation()
//                                    } else {
//                                        ARouter.getInstance().build("/main/HnRealNameActivity", "app").navigation()
//                                    }
//                                }
//                            }).setContent("发送红包需要实名认证哦~").setRightText(HnUiUtils.getString(R.string.to_realname)).showDialog()
                        HnToastUtils.showToastShort(msg)
                        return
                    } else {
                        HnToastUtils.showToastShort(msg)
                    }
                }
            })
    }


    fun setTopHint(coin: String, num: String) {
        try {
            if (TextUtils.isEmpty(coin)) {
                if (!TextUtils.isEmpty(num)) {
                    if (Integer.parseInt(num) < mMinNum) {
                        mTvTopHint.text = "红包个数不得小于${mMinNum}"
                        mTvTopHint.visibility = View.VISIBLE
                    } else if (Integer.parseInt(num) > mMaxNum) {
                        mTvTopHint.text = "红包个数最大为${mMaxNum}"
                        mTvTopHint.visibility = View.VISIBLE
                    }
                } else {
                    mTvTopHint.visibility = View.INVISIBLE
                }
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(coin) < mMinCoin) {
                mTvTopHint.text = "钻石金额最小为${mMinCoin}"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(coin) > mMaxCoin) {
                mTvTopHint.text = "钻石金额最大为${mMaxCoin}"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (!HnUserControl.getInstance().userCoinEnough(coin)) {
                mTvTopHint.setText(R.string.user_coin_not_enough)
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (TextUtils.isEmpty(num)) {
                mTvTopHint.visibility = View.INVISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(num) < mMinNum) {
                mTvTopHint.text = "红包个数不得小于${mMinNum}"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(num) > mMaxNum) {
                mTvTopHint.text = "红包个数最大为${mMaxNum}"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (Integer.parseInt(coin) / Integer.parseInt(num) < 1) {
                mTvTopHint.text = "单个红包钻石金额不得小于1"
                mTvTopHint.visibility = View.VISIBLE
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
                mTvSend.isEnabled = false
            } else if (!TextUtils.isEmpty(coin) && !TextUtils.isEmpty(num)) {
                mTvTopHint.visibility = View.INVISIBLE
                mTvSend.isEnabled = true
                mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_text_color_red_FFFE2B54)
                mTvSend.setTextColor(ContextCompat.getColor(mActivity, R.color.white))
            }
        } catch (e: Exception) {
            mTvSend.solid = ContextCompat.getColor(mActivity, R.color.comm_bg_2D2D3B)
            mTvSend.isEnabled = false
        }

    }


    override fun onDestroy() {
        super.onDestroy()
        mEtNum?.addTextChangedListener(null)
        mEtCoin?.addTextChangedListener(null)
    }
}
