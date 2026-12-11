package com.yuyin.live.room.game.nugget

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.biz.HnNuggetBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.setResBackground
import com.hn.library.ext.toast
import com.yuyin.live.room.game.nugget.adapter.HnNuggetRuleAdapter
import com.yuyin.live.room.game.nugget.model.HnNuggetRuleConfigModel

/**
 * @Author: weijun
 * @Date: 2021/8/16 10:54
 * @Description:
 */
class HnNuggetRuleDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mBiz by lazy { HnNuggetBiz().apply { setListener(this@HnNuggetRuleDialog) } }
    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_IS_LUCK,false) ?: false }
    private val mLuckAdapter by lazy { HnNuggetRuleAdapter(mIsLuck) }
    private val mDreamAdapter by lazy { HnNuggetRuleAdapter(mIsLuck) }

    private lateinit var tvContent: TextView
    private lateinit var loadingLayout: HnLoadingLayout

    override fun initView(rootView: View?) {
        rootView?.apply {
            tvContent = findViewById(R.id.tvContent)
            loadingLayout = findViewById(R.id.loadingLayout)
            loadingLayout.apply {
                setLoadingImg(R.drawable.icon_gif_loading_nugget)
                setLoadViewState(HnLoadingLayout.Loading,loadingLayout)
            }
            if (mIsLuck){
//                findViewById<LinearLayout>(R.id.loadingLayout).setResBackground(R.drawable.icon_nugget_reward_bg)
//                findViewById<ImageView>(R.id.ivBack).setImageResource(R.drawable.icon_nugget_reward_luck_back)
//                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_rule_title_luck2)
//                tvContent.setTextColor(Color.parseColor("#F5D7AF"))
//                findViewById<ImageView>(R.id.ivLuckTitle).setImageResource(R.drawable.icon_nugget_rule_title_luck)
//                findViewById<ImageView>(R.id.ivDreamTitle).setImageResource(R.drawable.icon_nugget_rule_title_dream)
//
//                findViewById<TextView>(R.id.tvGiftName1).setTextColor(Color.parseColor("#F5D7AF"))
//                findViewById<TextView>(R.id.tvGiftRate1).setTextColor(Color.parseColor("#F5D7AF"))
//                findViewById<TextView>(R.id.tvGiftName2).setTextColor(Color.parseColor("#F5D7AF"))
//                findViewById<TextView>(R.id.tvGiftRate2).setTextColor(Color.parseColor("#F5D7AF"))
                findViewById<LinearLayout>(R.id.loadingLayout).setResBackground(R.drawable.icon_dream_reward_bg)
                findViewById<ImageView>(R.id.ivBack).setImageResource(R.drawable.icon_nugget_reward_dream_back)
                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_rule_title_dream2)
                tvContent.setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<ImageView>(R.id.ivLuckTitle).setImageResource(R.drawable.icon_nugget_rule_title_dream3)
                findViewById<ImageView>(R.id.ivDreamTitle).setImageResource(R.drawable.icon_nugget_rule_title_luck3)

                findViewById<TextView>(R.id.tvGiftName1).setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<TextView>(R.id.tvGiftRate1).setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<TextView>(R.id.tvGiftName2).setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<TextView>(R.id.tvGiftRate2).setTextColor(Color.parseColor("#AFDAF5"))

            }else{
                findViewById<LinearLayout>(R.id.loadingLayout).setResBackground(R.drawable.icon_dream_reward_bg)
                findViewById<ImageView>(R.id.ivBack).setImageResource(R.drawable.icon_nugget_reward_dream_back)
                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_rule_title_dream2)
                tvContent.setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<ImageView>(R.id.ivLuckTitle).setImageResource(R.drawable.icon_nugget_rule_title_dream3)
                findViewById<ImageView>(R.id.ivDreamTitle).setImageResource(R.drawable.icon_nugget_rule_title_luck3)

                findViewById<TextView>(R.id.tvGiftName1).setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<TextView>(R.id.tvGiftRate1).setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<TextView>(R.id.tvGiftName2).setTextColor(Color.parseColor("#AFDAF5"))
                findViewById<TextView>(R.id.tvGiftRate2).setTextColor(Color.parseColor("#AFDAF5"))
            }
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
            findViewById<RecyclerView>(R.id.rvLuckReward).apply {
                layoutManager = object :
                    HnLinearLayoutManager(context){
                    override fun canScrollHorizontally(): Boolean = false
                    override fun canScrollVertically(): Boolean = false
                }
                adapter = mLuckAdapter
            }

            findViewById<RecyclerView>(R.id.rvDreamReward).apply {
                layoutManager = object :
                    HnLinearLayoutManager(context){
                    override fun canScrollHorizontally(): Boolean = false
                    override fun canScrollVertically(): Boolean = false
                }
                adapter = mDreamAdapter
            }
            mBiz.getNuggetRuleConfig()
        }
    }

    companion object{

        private const val PARAM_IS_LUCK = "PARAM_IS_LUCK"

        fun getInstance(dialogHeight:Int,isLuck:Boolean):HnNuggetRuleDialog =
                HnNuggetRuleDialog(
                        DialogBuilder()
                                .setHeight(dialogHeight)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_nugget_rule)
                ).apply {
                    arguments = Bundle().apply { putBoolean(PARAM_IS_LUCK,isLuck) }
                }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.NuggetRuleConfig == type){
            (obj as HnNuggetRuleConfigModel?)?.d?.apply {
                loadingLayout.setLoadViewState(HnLoadingLayout.Success,loadingLayout)
                tvContent.text = mining_rule_content
                mining_lucky_rate?.apply {
                    mLuckAdapter.setList(this)
                }
                mining_dream_rate?.apply {
                    mDreamAdapter.setList(this)
                }
            } ?: apply {
                loadingLayout.setLoadViewState(HnLoadingLayout.Empty,loadingLayout)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        loadingLayout.setLoadViewState(HnLoadingLayout.Empty,loadingLayout)
        msg?.toast()
    }
}