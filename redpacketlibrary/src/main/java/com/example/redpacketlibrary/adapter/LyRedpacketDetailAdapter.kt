package com.example.redpacketlibrary.adapter

import android.text.TextUtils
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.example.redpacketlibrary.R
import com.example.redpacketlibrary.bean.LyRedpacketDetailModel
import com.hn.library.utils.DataTimeUtils
import com.hn.library.fresco.FrescoConfig
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnColorfulNicknameUtil

class LyRedpacketDetailAdapter : BaseQuickAdapter<LyRedpacketDetailModel.DBean.ListBean, BaseViewHolder> {
    constructor(data: MutableList<LyRedpacketDetailModel.DBean.ListBean>?) : super(R.layout.adapter_redpacket_detail,data)

    override fun convert(helper: BaseViewHolder, item: LyRedpacketDetailModel.DBean.ListBean) {
        helper?.getView<FrescoImageView>(R.id.mIvHead)?.setControllerDefUrl(item?.user_avatar)
        helper?.setText(
            R.id.mTvName,
            HnColorfulNicknameUtil.buildNickname(item?.user_nickname, item?.user_colorful_nickname)
        )
        //时间
        if (!TextUtils.isEmpty(item?.create_time)) {
            helper?.setText(R.id.mTvTime, DataTimeUtils.timecha(item?.create_time))
        } else {
            helper?.setText(R.id.mTvTime, DataTimeUtils.timecha((System.currentTimeMillis() / 1000).toString() + ""))
        }
        helper?.setText(R.id.mTvCoin,item?.money)
        helper?.setVisible(R.id.mTvType, "Y" == item?.luck_user_flg)
    }

}
