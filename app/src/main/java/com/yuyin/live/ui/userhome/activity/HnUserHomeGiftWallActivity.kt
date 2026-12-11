package com.yuyin.live.ui.userhome.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.reslibrarytwo.model.HnUserMessageDetailModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnUserBiz
import com.yuyin.live.ui.userhome.fragment.HnUserHomeGiftFragment
import com.hn.library.ext.putExtras
import kotlin.properties.Delegates

class HnUserHomeGiftWallActivity : BaseActivity(),BaseRequestStateListener {

    private val mUserBiz by lazy { HnUserBiz(this).apply { setListener(this@HnUserHomeGiftWallActivity) } }
    private val mUserId by lazy { intent.getStringExtra("userId") }
    private val fragment by lazy { HnUserHomeGiftFragment.newInstance(mUserId) }
    private var mUserBean by Delegates.observable(HnUserMessageDetailModel.DBean()) { _, _, new ->  }

    override fun getContentViewId(): Int = R.layout.activity_hn_user_home_gift_wall
    override fun getInitData() = mUserBiz.getUserMessageDetail(mUserId, null)

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setColorStatue(R.color.main_color, true)
        setToolbarColor(R.color.main_color)
        setContentLayoutColor(R.color.main_color)
        title = "礼物墙"
        setShowBack(true)
        setSwipeBackEnable(true)
        supportFragmentManager.beginTransaction()
                .replace(R.id.flGiftWall, fragment)
                .commitAllowingStateLoss()
    }

    companion object{
        fun actionStart(activity: Activity, userId: String){
            activity.startActivity(
                    Intent(activity, HnUserHomeGiftWallActivity::class.java)
                            .putExtras("userId" to userId)
            )
        }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (obj as HnUserMessageDetailModel).apply model@{ mUserBean = d }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {

    }
}
