package com.example.redpacketlibrary.activity

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.core.content.ContextCompat
import android.text.TextUtils
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.launcher.ARouter
import com.example.redpacketlibrary.LyRedpacketBiz
import com.example.redpacketlibrary.R
import com.example.redpacketlibrary.adapter.LyRedpacketDetailAdapter
import com.example.redpacketlibrary.bean.LyRedpacketDetailModel
import com.hn.library.config.LyRedpacketContents

import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.statusbar.HnStatusBarCompat
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.utils.HnToastUtils
import kotlinx.android.synthetic.main.activity_redpacket_detail.*
import java.util.*

class LyRedpacketDetailActivity :BaseActivity(), BaseRequestStateListener {
    private lateinit var mAdapter:LyRedpacketDetailAdapter
    private val mData: MutableList<LyRedpacketDetailModel.DBean.ListBean> = ArrayList()
    private lateinit var mRedpacketBiz:LyRedpacketBiz

    companion object{
        fun luncher(mActivity: Activity, redpacketId: String ,avatar:String="" ,name :String="",content:String="") {
            if (TextUtils.isEmpty(redpacketId) || "0" == redpacketId) {
                return
            }
            mActivity.startActivity(Intent(mActivity, LyRedpacketDetailActivity::class.java)
                    .putExtra("redpacketId", redpacketId)
                    .putExtra("avatar", avatar)
                    .putExtra("name", name)
                    .putExtra("content", content)
            )
        }
    }

    override fun getContentViewId(): Int {
       return R.layout.activity_redpacket_detail
    }
    override fun onCreateNew(savedInstanceState: Bundle?) {
        mRedpacketBiz= LyRedpacketBiz(this);
        mRedpacketBiz?.setListener(this)

        val color = Color.rgb(0xff, 0x37, 0x37)
//        setColorStatue(R.color.comm_text_color_order_price, false)
        HnStatusBarCompat.setStatusBarColor(this, color)
        setShowBack(true)
        setToolLineVisibility(false)
        mToolbar?.setBackgroundColor(color)
        mBack.setImageResource(R.drawable.ic_back_white)
        setShowSubTitle(true)
        mSubtitle.setText(R.string.my_bill)
        mSubtitle.setTextColor(ContextCompat.getColor(this,R.color.comm_text_color_white))

        mLoadingLayout?.setEmptyText("暂无人领取")

        mSubtitle.setOnClickListener{
            var bundle=Bundle()
            bundle.putBoolean("isCoin",true)
            ARouter.getInstance().build("/main/HnCoinBillActivity", "app").with(bundle).navigation()
        }
        mTvCoinName2.setOnClickListener{
            ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app").navigation()
        }
    }

    override fun getInitData() {
        mAdapter=LyRedpacketDetailAdapter(mData)
        mRecycler.layoutManager= HnLinearLayoutManager(
            this,
            LinearLayoutManager.VERTICAL,
            false
        )
        mRecycler.setHasFixedSize(true)
        mRecycler.adapter=mAdapter

        mIvHead.setControllerDefUrl(intent.getStringExtra("avatar"))
        mTvName?.text="${intent.getStringExtra("name")}的红包"
        mTvContent?.text=if(TextUtils.isEmpty(intent.getStringExtra("content"))){"大吉大利，财源滚滚！"}else{intent.getStringExtra("content")}

        intent.getStringExtra("redpacketId")?.let { mRedpacketBiz?.getRedpacketDetail(it) }

    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mRedpacketBiz == null || isFinishing) return
        if (mRedpacketBiz.RedpacketDetail == type) {

            HnToastUtils.showCenterToast( msg)
            setLoadViewState(HnLoadingLayout.Empty,mLoadingLayout)
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mRedpacketBiz == null || isFinishing) return
        if (mRedpacketBiz.RedpacketDetail == type) {
            setLoadViewState(HnLoadingLayout.Success,mLoadingLayout)
            val model = obj as LyRedpacketDetailModel?
            if (model == null || model.d == null || model.d.list == null) {
            } else {
               mData.clear()
                mData.addAll(model.d.list)
                mAdapter!!.notifyDataSetChanged()
            }
//            FrescoExtKt.setControllerDefUrl(mIvHead,model?.d?.user_avatar)
            val nickname = model?.d?.user_nickname.orEmpty()
            mTvName?.text = HnColorfulNicknameUtil.buildNicknameInText(
                "${nickname}的红包",
                nickname,
                model?.d?.user_colorful_nickname
            )
//            mTvContent?.text=if(TextUtils.isEmpty(model?.d?.content)){"大吉大利，财源滚滚！"}else{model?.d?.content}
            mTvHaveCoin?.text=model?.d?.my_get_money
            if(LyRedpacketContents.Open_Sack == model?.d?.state){
                mTvResidueNum?.visibility= View.GONE
                mTvGetNum?.text="已被领完"
                var longTime= model?.d?.over_time!! - model?.d?.start_time!!;
                mTvAllNum?.text="花费${getHour(longTime)}"
            }else{
                mTvResidueNum?.visibility= View.VISIBLE
                mTvGetNum?.text="已领取${mData.size}/${(Integer.parseInt(model?.d?.list_count)+mData.size)}个红包"
                mTvAllNum?.text="共${(Integer.parseInt(model?.d?.money)-Integer.parseInt(model?.d?.surplus_money))}/${model?.d?.money}"
                mTvResidueNum?.text="剩余${model?.d?.surplus_money}钻石"
            }
            if(TextUtils.isEmpty(model?.d?.my_get_money)||"0".equals(model?.d?.my_get_money)){
                mLlGetCoin?.visibility=View.INVISIBLE
                mTvCoinName2?.visibility=View.INVISIBLE
            }else{
                mLlGetCoin?.visibility=View.VISIBLE
                mTvCoinName2?.visibility=View.VISIBLE
            }
        }

    }
    fun getHour(seconds: Long): String? {
        if (seconds == 0L) return "0秒"

        val hour = seconds / 60 / 60
        val minute = (seconds - hour * 60 * 60) / 60
        val sec = seconds - hour * 60 * 60 - minute * 60
        if(hour == 0L && minute == 0L){
            return "${sec}秒"
        }else if(hour == 0L ){
            return "${minute}分${sec}秒"
        }else{
            return "${hour}小时${minute}分${sec}秒"
        }

    }
    override fun requesting() {
    }

}
