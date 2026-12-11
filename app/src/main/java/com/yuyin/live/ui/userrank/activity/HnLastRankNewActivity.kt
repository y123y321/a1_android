package com.yuyin.live.ui.userrank.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.base.BaseActivity
import com.yuyin.live.R
import com.hn.library.ext.onClick
import com.hn.library.ext.visible
import com.yuyin.live.ui.userrank.partyorlive.HnRankPartyHourLastFragment

class HnLastRankNewActivity : BaseActivity() {

    private lateinit var tvLastTime:TextView

    override fun getContentViewId(): Int = R.layout.activity_previousperiod_rank_new

    override fun onCreateNew(savedInstanceState: Bundle?) {
        tvLastTime = findViewById(R.id.tvLastTime)

        setMainColorTitleBar()
        setShowTitleBar(false)
        setImmersionStatue()

        supportFragmentManager
                .beginTransaction()
                .replace(R.id.frame, HnRankPartyHourLastFragment.newInstance())
                .commitAllowingStateLoss()

        findViewById<ImageView>(R.id.ivBack).onClick { finish() }

    }

    fun updateLastTime(time:String){
        if (!isFinishing){
            tvLastTime.visible(!TextUtils.isEmpty(time))
            tvLastTime.text = time
        }
    }

    override fun getInitData() {

    }

    companion object{

        fun actionStart(activity:Activity){
            activity.startActivity(Intent(activity, HnLastRankNewActivity::class.java))
        }
    }
}
