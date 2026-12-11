package com.yuyin.live.ui.level.dialog

import android.content.Context
import android.view.View
import android.widget.TextView
import com.yuyin.live.R
import razerdp.basepopup.BasePopupWindow

/**
 * @ClassName: HnSkillFilterPop
 * @Author: TTKJ-A
 * @Date: 2021/1/27 10:39
 * @Description:
 */
class HnSkillLevelPop constructor(context: Context) : BasePopupWindow(context) {


    override fun onCreateContentView(): View = createPopupById(R.layout.pop_skill_level)

    fun showPopupWindow(anchorView: View,totalExp:Float) {
        contentView?.apply {
            findViewById<TextView>(R.id.tvContent).text = "${totalExp.toInt()}分达到此等级"
        }
        showPopupWindow(anchorView)
    }

}