package com.yuyin.live.ui.transparent

import com.hn.library.ext.onClick
import com.hn.library.ext.visible
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.reslibrarytwo.model.BaseResponseModel
import com.yuyin.live.R
import com.hn.library.ext.*
import com.yuyin.live.ui.permission.TxMessagePermissionSettingActivity
import com.yuyin.live.ui.permission.TxWhiteListAndBatterySetting

class HnTransparentNotInRoomActivity : AppCompatActivity() {

    private val extra_msg by intent(PARAM_MSG) { "" }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hn_transparent_not_in_room)
        findViewById<RelativeLayout>(R.id.rlRoot).onClick { finish() }
        if (TextUtils.isEmpty(extra_msg)){
            //掉出房间
            findViewById<TextView>(R.id.tvSet).onClick {
                startActivity(Intent(this, TxMessagePermissionSettingActivity::class.java))
                finish()
            }
            if (!TxWhiteListAndBatterySetting.haveIgnoreBatteryOptimization(this)) {
                findViewById<TextView>(R.id.tvHint).visible(true)
                findViewById<TextView>(R.id.tvSet).visible(true)
            }else{
                findViewById<TextView>(R.id.tvHint).visible(false)
                findViewById<TextView>(R.id.tvSet).visible(false)
            }
        }else{
            //被PC挤掉
            findViewById<ImageView>(R.id.ivAaa).setImageResource(R.drawable.icon_def_empty)
            findViewById<TextView>(R.id.tvHintText).text = extra_msg
        }
    }

    companion object{
        private const val PARAM_MSG = "PARAM_MSG"

        fun actionStart(activity: Activity, obj: Any?){
            obj?.let {
                if (it is BaseResponseModel){
                    activity.startActivity<HnTransparentNotInRoomActivity>(
                            PARAM_MSG to it.extra_msg
                    )
                }else{
                    activity.startActivity<HnTransparentNotInRoomActivity>()
                }
            } ?:let {
                activity.startActivity<HnTransparentNotInRoomActivity>()
            }
        }
    }
}
