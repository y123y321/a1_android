package com.yuyin.live.ui.skill.activity

import android.app.Activity
import android.os.Bundle
import com.hn.library.base.BaseActivity
import com.yuyin.live.R
import com.hn.library.ext.startActivity
import com.yuyin.live.ui.home.fragment.HnHomePlayWithFragment

/**
 * @Author: weijun
 * @Date: 2022/1/25 14:40
 * @Description:
 */
class HnBossHomeActivity : BaseActivity() {

    override fun getContentViewId(): Int = R.layout.activity_home_boss

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowBack(true)
        title = "发现老板"
        supportFragmentManager
                .beginTransaction()
                .add(R.id.frameLayout, HnHomePlayWithFragment.newInstance())
                .commitAllowingStateLoss()
    }

    override fun getInitData() {

    }

    companion object {
        fun start(context: Activity) {
            context.startActivity<HnBossHomeActivity>()
        }
    }

}