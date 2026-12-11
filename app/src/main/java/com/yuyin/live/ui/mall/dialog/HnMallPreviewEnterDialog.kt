package com.yuyin.live.ui.mall.dialog

import android.content.DialogInterface
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.FrameLayout
import com.hn.library.control.HnUserControl
import com.reslibrarytwo.bean.FuserBean
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.yuyin.live.room.manager.TtEnterRoomManager

/**
 * @Author: weijun
 * @Date: 2021/9/8 10:13
 * @Description:
 */
class HnMallPreviewEnterDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var mEnterRoomManager: TtEnterRoomManager? = null
    private val mUrl by lazy { arguments?.getString(PARAM_URL, "") ?: "" }
    private val mId by lazy { arguments?.getString(PARAM_ID, "") ?: "" }
    private val mIsNeedCache by lazy { arguments?.getBoolean(PARAM_IS_NEED_CACHE, false) ?: false }
    private var mDecrypt = ""

    override fun initView(rootView: View?) {
        if (TextUtils.isEmpty(mUrl) || TextUtils.isEmpty(mId)){
            dismissAllowingStateLoss()
            return
        }
        mDecrypt = ""
        rootView?.apply {
            findViewById<FrameLayout>(R.id.mRlRoot)?.onClick { dismissAllowingStateLoss() }
            val mFlEnterRoom = findViewById<FrameLayout>(R.id.mFlEnterRoom)
            if (mEnterRoomManager == null) {
                mEnterRoomManager = TtEnterRoomManager(mFlEnterRoom, mActivity)
            }
            mEnterRoomManager?.setLoop()
            mFlEnterRoom.visibility=View.INVISIBLE
            var bean= FuserBean();
            bean.user_avatar=HnUserControl.getInstance().userAvatar;
            bean.user_nickname=HnUserControl.getInstance().userName;
            bean.user_rich_level=HnUserControl.getInstance().userInfo.user_rich_level;
            bean.user_charm_level=HnUserControl.getInstance().userInfo.user_charm_level;
            bean.user_nobility_source=HnUserControl.getInstance().userInfo.user_nobility_source;
            bean.user_title_source=HnUserControl.getInstance().userInfo.user_title_source;
            bean.user_entrance_effects_source=mUrl;
            mEnterRoomManager?.addEnterUser(bean)
            }
    }

    companion object{

        private const val PARAM_URL = "PARAM_URL"
        private const val PARAM_ID = "PARAM_ID"
        private const val PARAM_IS_NEED_CACHE = "PARAM_IS_NEED_CACHE" // true：需要缓存

        fun getInstance(giftId: String, url: String, isNeedCache: Boolean):HnMallPreviewEnterDialog =
                HnMallPreviewEnterDialog(
                        DialogBuilder()
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_mall_preview_enter)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_URL, url)
                        putString(PARAM_ID, giftId)
                        putBoolean(PARAM_IS_NEED_CACHE, isNeedCache)
                    }
                }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        if (mEnterRoomManager != null) {
            mEnterRoomManager!!.clearAllData()
            mEnterRoomManager = null
        }
    }
}
