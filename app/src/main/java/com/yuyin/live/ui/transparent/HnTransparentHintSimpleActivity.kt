package com.yuyin.live.ui.transparent

import android.content.Intent
import android.os.Bundle
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hn.library.base.BaseActivity
import com.hn.library.control.HnUserControl
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.hn.library.ext.viewId
import com.hn.library.ext.visible
import com.yuyin.live.R
import com.hn.library.ext.*
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.web.HnWebServiceActivity

fun startTransparentSimpleActivity(activity: BaseActivity,
                                   content: String,
                                   btnText: String = "知道了",
                                   type: Int = 100,
                                   showTitle: Boolean = true) {
    activity.startActivity(
            Intent(activity, HnTransparentHintSimpleActivity::class.java)
                    .putExtras(
                            PARAM_TRA_CONTENT to content,
                            PARAM_TRA_RIGHT_TEXT to btnText,
                            PARAM_TRA_CONFIRM_TYPE to type
                    )
    )
}

class HnTransparentHintSimpleActivity : AppCompatActivity() {

    private lateinit var mTvHintContent: TextView
    private lateinit var mTvRight: TextView
    private val tvTitle by viewId<TextView>(this, R.id.tvTitle)
    private val rlRootView by viewId<RelativeLayout>(this, R.id.rlRootView)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hn_transparent_hint_simple)

        mTvHintContent = findViewById(R.id.mTvHintContent)
        mTvRight = findViewById(R.id.mTvRight)
        rlRootView.onClick { killMySelf() }
        intent?.let {
            tvTitle.visible(it.getBooleanExtra(PARAM_TRA_TITLE_SHOW, true))
            mTvHintContent.text = "${it.getStringExtra(PARAM_TRA_CONTENT)}"
            mTvRight.text = "${it.getStringExtra(PARAM_TRA_RIGHT_TEXT)}"
            mTvRight.onClick { _ ->
                when (it.getIntExtra(PARAM_TRA_CONFIRM_TYPE, 0)) {
                    100 -> killMySelf() //自尽
                    101 -> { //跳转客服地址
                        try {

                            HnWebServiceActivity.luncher(this, "常见问题", HnUserControl.getInstance().customerServiceUrl, HnWebActivity.Help)
                        } catch (e: Exception) {
                        } finally {
                            killMySelf()
                        }
                    }
                }
            }
        }
    }

    private fun killMySelf() {
        finish()
    }
}
