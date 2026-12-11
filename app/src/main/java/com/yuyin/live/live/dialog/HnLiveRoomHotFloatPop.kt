package com.yuyin.live.live.dialog

import android.app.Activity
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.TextView
import com.yuyin.live.R
import com.hn.library.ext.onClick
import razerdp.basepopup.BasePopupWindow

/**
 * @Author: weijun
 * @Date: 2021/6/29 14:08
 * @Description:
 */
class HnLiveRoomHotFloatPop(activity: Activity?) : BasePopupWindow(activity){

    override fun onCreateContentView(): View = createPopupById(R.layout.pop_live_room_hot_float)

    fun init(){
        setBackgroundColor(Color.TRANSPARENT)
        setAlignBackground(true)
        setAlignBackgroundGravity(Gravity.TOP or Gravity.CENTER_VERTICAL)
        setOutSideDismiss(true)
    }

    inline fun show(view: View, mNowRank: Boolean = true,crossinline itemClick:(now:Boolean) -> Unit){
        showPopupWindow(view)
        contentView?.apply {
            if (mNowRank){
                findViewById<TextView>(R.id.mTvNow).isSelected = true
                findViewById<TextView>(R.id.mTvUp).isSelected = false
            }else{
                findViewById<TextView>(R.id.mTvNow).isSelected = false
                findViewById<TextView>(R.id.mTvUp).isSelected = true
            }
            findViewById<TextView>(R.id.mTvNow).onClick {
                dismiss()
                itemClick(true)
            }
            findViewById<TextView>(R.id.mTvUp).onClick {
                dismiss()
                itemClick(false)
            }
        }
    }
}