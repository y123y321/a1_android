package com.example.redpacketlibrary

import com.example.redpacketlibrary.bean.LyRedpacketDetailModel
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.HnRoomFriendModel

class LyRedpacketBiz {
    val RedpacketDetail = "RedpacketDetail" //红包详情

    private var context: BaseActivity? = null
    private var listener: BaseRequestStateListener? = null

    constructor(context: BaseActivity?) {
        this.context = context
    }


    fun setListener(listener: BaseRequestStateListener?) {
        this.listener = listener
    }

    /**
     * 获取好友列表
     */
    fun getRedpacketDetail(id:String) {
        OkGo.post<LyRedpacketDetailModel>(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_REDPACKET_DETAIL))
                .params("t_id",id)
                .execute(object : JsonCallback<LyRedpacketDetailModel?>() {
                    override fun onRequestSuccess(model: LyRedpacketDetailModel?, response: String) {
                        if (listener != null) {
                            listener!!.requestSuccess(RedpacketDetail, "", model)
                        }

                    }

                    override fun onRequestFailure(errCode: Int, msg: String) {
                        if (listener != null) {
                            listener!!.requestFail(RedpacketDetail, errCode, msg)
                        }
                    }
                })

    }
}