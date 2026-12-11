package com.yuyin.live.room.fragment.micseat

import android.view.View
import android.widget.TextView
import com.yuyin.live.R

/**拍卖厅相关按钮控制*/
class BidingViewBinding(view: View) {
    private val bidingStartBtn: TextView = view.findViewById(R.id.bidingStartBtn)
    private val bidingRelationBtn: View = view.findViewById(R.id.bidingRelationBtn)
    private val countdownRl: View = view.findViewById(R.id.countdownRl)
    private val countdownTv: CountDownTextView = view.findViewById(R.id.countdownTv)
    private val btnRl: View = view.findViewById(R.id.btnRl)
    private val bidingTimeBtn: View = view.findViewById(R.id.bidingTimeBtn)
    private val bidingEndBtn: View = view.findViewById(R.id.bidingEndBtn)
    private var lastClickTime = 0L

    init {
        bidingRelationBtn.setOnClickListener {
            //弹窗设置关系
            val now = System.currentTimeMillis()
            if (now - lastClickTime < 1000) {
                return@setOnClickListener
            }
            lastClickTime = now
            listener?.onClickRelation()
        }
        bidingTimeBtn.setOnClickListener {
            //增加时间
            val now = System.currentTimeMillis()
            if (now - lastClickTime < 1000) {
                return@setOnClickListener
            }
            lastClickTime = now
            listener?.onClickTime()
        }
        bidingEndBtn.setOnClickListener {
            //结束拍卖
            val now = System.currentTimeMillis()
            if (now - lastClickTime < 1000) {
                return@setOnClickListener
            }
            lastClickTime = now
            listener?.onClickEnd()
        }
    }

    fun setData(position: Int, step: String?, time: String?) {
        val role = when (position) {
            0 -> 2
            7 -> 1
            else -> 0
        }

        //role: 0普通用户 1拍卖人 2主持
        //step: 0等待开启 1设置关系中 2进行阶段
        when (step) {
            "1" -> {
                //拍卖人显示设置关系，其他人显示设置关系中...
                if (role == 1) {
                    bidingRelationBtn.visibility = View.VISIBLE
                    bidingStartBtn.visibility = View.GONE
                } else {
                    bidingRelationBtn.visibility = View.GONE
                    bidingStartBtn.visibility = View.VISIBLE
                    bidingStartBtn.text = "设置关系中..."
                }
                countdownRl.visibility = View.GONE
                btnRl.visibility = View.GONE
                countdownTv.setData(0, true)
            }

            "2" -> {
                bidingRelationBtn.visibility = View.GONE
                bidingStartBtn.visibility = View.GONE
                countdownRl.visibility = View.VISIBLE
                if (role == 2) {
                    btnRl.visibility = View.VISIBLE
                } else {
                    btnRl.visibility = View.GONE
                }
                if (time != null) {
                    countdownTv.setData(
                        System.currentTimeMillis() + (time.toIntOrNull() ?: 0) * 1000L,
                        true
                    )
                }
            }

            else -> {
                //拍卖人显示设置关系，其他人显示等待开启
                if (role == 1) {
                    bidingRelationBtn.visibility = View.VISIBLE
                    bidingStartBtn.visibility = View.GONE
                } else {
                    bidingRelationBtn.visibility = View.GONE
                    bidingStartBtn.visibility = View.VISIBLE
                    bidingStartBtn.text = "等待开启"
                }
                countdownRl.visibility = View.GONE
                btnRl.visibility = View.GONE
                countdownTv.setData(0, true)
            }
        }
    }

    var listener: BidingViewClickListener? = null
}

interface BidingViewClickListener {
    fun onClickRelation()
    fun onClickTime()
    fun onClickEnd()
}
