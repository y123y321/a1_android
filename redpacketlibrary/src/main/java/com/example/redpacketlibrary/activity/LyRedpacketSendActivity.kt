package com.example.redpacketlibrary.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentPagerAdapter
import android.text.TextUtils
import com.example.redpacketlibrary.R
import com.example.redpacketlibrary.dialog.LyRedpackRuleDialog
import com.example.redpacketlibrary.dialog.LyRedpacketOpenDialog
import com.example.redpacketlibrary.fragment.LyRedpackSendFragment
import com.hn.library.base.BaseActivity
import com.hn.library.config.HnUrl
import com.reslibrarytwo.bean.HnTabCateBean
import kotlinx.android.synthetic.main.activity_red_packet.*
import java.util.*

class LyRedpacketSendActivity : BaseActivity() {


    private val mTitles: MutableList<HnTabCateBean> = ArrayList()
    companion object{
        fun luncher(mActivity: Activity, roomid: String,roomNum:String ) {
            if (TextUtils.isEmpty(roomid) || "0" == roomid) {
                return
            }
            mActivity.startActivity(Intent(mActivity, LyRedpacketSendActivity::class.java)
                    .putExtra("roomId", roomid)
                    .putExtra("roomNum", roomNum)
            )
        }
    }


    override fun getContentViewId(): Int {
       return R.layout.activity_red_packet
    }
    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(false)
        setColorStatue(R.color.comm_text_color_black_ff161823, false)
        mTitles.clear()
        mTitles.add(HnTabCateBean("0", "本房红包"))
        mTitles.add(HnTabCateBean("1", "全服红包"))

        val roomId = intent?.getStringExtra("roomId") ?:let { "" }
        val roomNum = intent?.getStringExtra("roomNum") ?:let { "" }

        mViewPager.offscreenPageLimit==2
        mViewPager.adapter=(object : FragmentPagerAdapter(supportFragmentManager) {
          override fun getItem(p0: Int): Fragment {
              return if(p0==0){
                  LyRedpackSendFragment.newInstance(roomId,roomNum,false)!!
              }else{
                  LyRedpackSendFragment.newInstance(roomId,roomNum,true)!!
              }
          }

          override fun getCount(): Int {
             return 2;
          }

          override fun getPageTitle(position: Int): CharSequence? {
              return if (mTitles != null || mTitles.size > 0) mTitles[position].name else super.getPageTitle(position)
          }

      })
        mSlidTab.setViewPager(mViewPager)
        mViewPager.currentItem=0
        mSlidTab.currentTab=0

        mIvBack.setOnClickListener { finish() }
        mIvQuestion.setOnClickListener {
            LyRedpackRuleDialog.newInstance( HnUrl.RULE_REDPACKET)?.show(supportFragmentManager,"")
        }
    }
    override fun getInitData() {
    }
}