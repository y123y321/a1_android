package com.yuyin.live.room.fragment

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import com.hn.library.base.BaseFragment
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.fresco.FrescoImageView
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.utils.HnLogUtils
import com.reslibrarytwo.model.HnBroadCastCurrentModel
import com.reslibrarytwo.model.HnBroadCastModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnBroadCastBiz
import com.hn.library.ext.*
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.room.activity.HnRoomEnterActivity
import java.lang.ref.WeakReference

/**
 * @Author: weijun
 * @Date: 2021/6/24 16:06
 * @Description:
 */
class HnRoomBroadCastFragment : BaseFragment(),BaseRequestStateListener {

    private lateinit var ivHeader:FrescoImageView
    private lateinit var tvCoin:TextView
    private lateinit var tvName:TextView
    private lateinit var tvContent:TextView
    private lateinit var clRoot:ConstraintLayout
    private lateinit var ivHeaderBg: ImageView
    private lateinit var ivHeaderBg2: ImageView
    private lateinit var ivHeaderBg3: ImageView
    private lateinit var ivSuperRichCoin: ImageView
    var mCurrentRoomId = ""
    private val mHandler by lazy { MyHandler(this) }
    private var model : HnBroadCastModel ?= null
    private var t:Long = 0
    var isLiveHost = false

    private val mBiz by lazy { HnBroadCastBiz(mActivity).apply { setListener(this@HnRoomBroadCastFragment) } }

    override fun getContentViewId(): Int = R.layout.fragment_room_broadcast

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ivHeader = view.findViewById(R.id.ivHeader)
        tvCoin = view.findViewById(R.id.tvCoin)
        tvName = view.findViewById(R.id.tvName)
        tvContent = view.findViewById(R.id.tvContent)
        clRoot = view.findViewById(R.id.clRoot)
        ivHeaderBg = view.findViewById(R.id.ivHeaderBg)
        ivHeaderBg2 = view.findViewById(R.id.ivHeaderBg2)
        ivHeaderBg3 = view.findViewById(R.id.ivHeaderBg3)
        ivSuperRichCoin = view.findViewById(R.id.ivSuperRichCoin)

        model = arguments?.getParcelable(PARAM_MODEL)
        t = arguments?.getLong(PARAM_T,0L) ?: 0
        mActivity?.let { tvCoin.typeface = Typeface.createFromAsset(it.assets, "fonts/DIN_Alternate_Bold.ttf") }
        model?.let { updateData(it,t) }
        clRoot.onClick click@{
            if (!isLiveHost) {
                mActivity?.showDoing("hrbcf", null)
                mBiz.getCurrentBroadCast()
            }
//            listener?.click(model)
//            if (!TextUtils.isEmpty(mCurrentRoomId)){
//                model?.apply {
//                    if ("0" != room_id && mCurrentRoomId != room_id){
//                        mActivity?.let { HnRoomEnterActivity.luncher(it, room_id, false, "", "") }
//                    }else{
//                        mActivity?.let { HnUserHomeActivity.luncher(it, user_id) }
//                    }
//                }
//            }
        }
    }

    fun updateData(model: HnBroadCastModel,t:Long){
        mHandler.removeCallbacksAndMessages(null)
        model.apply {
            if ("Y" == is_last_month_super_user) {
                clRoot.apply {
                    background = mActivity?.getResDrawable(R.drawable.icon_room_broadcast_bg)
                    layoutParams = (layoutParams as RelativeLayout.LayoutParams).apply {
                        rightMargin = mActivity.dp2px(8f).toInt()
                        topMargin = mActivity.dp2px(12f).toInt()
                    }
                }
                ivSuperRichCoin.visible(true)
                ivHeaderBg3.apply {
                    setImageResource(R.drawable.icon_room_broadcast_super_rich_header_bg)
                    clearAnimation()
                    startAnimation(getRotateAnimation(time = 4000))
                }
                ivHeaderBg.visible(false)
                ivHeaderBg2.apply {
                    visible(true)
                    clearAnimation()
                    startAnimation(getRotateAnimation(time = 2000))
                }
                tvCoin.apply {
                    mActivity?.let { act ->
                        background = mActivity?.getResDrawable(R.drawable.icon_room_broadcast_super_rich_coin_bg)
                        setPadding(act.dp2px(3f).toInt(), act.dp2px(3f).toInt(), act.dp2px(3f).toInt(), act.dp2px(3f).toInt())
                    }
                }
                mActivity?.let { act -> tvContent.setTextColor(act.getResColor(R.color.super_rich_in_room)) }

            } else {
                clRoot.apply {
                    background = mActivity?.getResDrawable(R.drawable.shape_bg_room_broadcast)
                    layoutParams = (layoutParams as RelativeLayout.LayoutParams).apply {
                        rightMargin = 0
                        topMargin = 0
                    }
                }
                ivSuperRichCoin.visible(false)
                ivHeaderBg3.apply {
                    visible(false)
                    clearAnimation()
                }
                ivHeaderBg.visible(true)
                ivHeaderBg2.apply {
                    visible(false)
                    clearAnimation()
                }
                tvCoin.apply {
                    mActivity?.let { act ->
                        background = mActivity?.getResDrawable(R.drawable.shape_bg_broad_cast_coin)
                        setPadding(act.dp2px(1f).toInt(), act.dp2px(1f).toInt(), act.dp2px(3f).toInt(), act.dp2px(1f).toInt())
                    }
                }

                mActivity?.let { act -> tvContent.setTextColor(act.getResColor(R.color.comm_room_text_blue)) }

            }
            ivHeader.setControllerDefUrlNoPlace(user_avatar)
            tvCoin.text = coin
            tvName.text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
            tvContent.text = content
            this@HnRoomBroadCastFragment.model = model
            HnLogUtils.e("","房间全服广播：${(remove_time.toLong() - t)}s")
            mHandler.sendEmptyMessageDelayed(BROADCAST_FINISH, (remove_time.toLong() - t) * 1000)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mHandler.removeCallbacksAndMessages(null)
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun initData() {}

    private inner class MyHandler(fragment: Fragment) : Handler(){

        private var weakReference:WeakReference<Fragment> = WeakReference(fragment)
        override fun handleMessage(msg: Message) {
            super.handleMessage(msg)
            msg?.let {
                if (msg.what == BROADCAST_FINISH){
                    weakReference.get()?.apply {
                        LiveDataBus.with<String>(BusConstant.Setting.ROOM_BROADCAST_FINISH).postStickData("0")
                    }
                }
            }

        }
    }

    companion object{
        const val BROADCAST_FINISH = 0x1
        const val PARAM_MODEL = "PARAM_MODEL"
        const val PARAM_T = "PARAM_T"

        fun newInstance(model: HnBroadCastModel,t:Long) : HnRoomBroadCastFragment =
            HnRoomBroadCastFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(PARAM_MODEL, model)
                    putLong(PARAM_T,t)
                }
            }
    }

//    var listener:OnAllBroadCastClickListener ?= null
//    interface OnAllBroadCastClickListener{
//        fun click(model: HnBroadCastModel?)
//    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity?.done()
        if (mBiz.BroadCastCurrent == type){
            (obj as HnBroadCastCurrentModel?)?.d?.row?.apply {
                if (!TextUtils.isEmpty(room_id)
                        && !TextUtils.isEmpty(mCurrentRoomId)
                        && "0" != room_id
                        && mCurrentRoomId != room_id) {
                    HnRoomEnterActivity.luncher(mActivity, room_id, false, "", "-1")
                } else {
                    if (!TextUtils.isEmpty(user_id)) {
                        HnUserHomeActivity.luncher(mActivity, user_id)
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }
}