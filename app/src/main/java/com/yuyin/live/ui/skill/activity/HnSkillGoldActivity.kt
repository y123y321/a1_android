package com.yuyin.live.ui.skill.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.hn.library.base.BaseActivity
import com.yuyin.live.R
import com.hn.library.ext.putExtras
import com.yuyin.live.ui.skill.fragment.HnSkillGoldChildFragment

class HnSkillGoldActivity : BaseActivity() {

    private val pos by lazy { intent?.getIntExtra(POS,0)  ?: 0 }
    override fun getContentViewId(): Int = R.layout.activity_hn_skill_gold

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setSwipeBackEnable(true)
        setShowBack(true)
        title = when(pos) {
            0 -> "我的金主"
            1 -> "活跃金主"
            else -> "新客"
        }
        supportFragmentManager
                .beginTransaction()
                .replace(R.id.mFrame, HnSkillGoldChildFragment.newInstance(pos))
                .commit()
    }

    override fun getInitData() {

    }

    companion object{
        const val POS = "pos" //0:我的金主  1:活跃金主  2:新客
        fun actionStart(activity:Activity,pos:Int){
            activity.startActivity(
                    Intent(activity, HnSkillGoldActivity::class.java)
                            .putExtras(POS to pos)
            )
        }
    }
}
