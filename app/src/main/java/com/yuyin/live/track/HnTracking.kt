package com.yuyin.live.track

import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.EncryptUtils
import com.hn.library.utils.HnLogUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BaseResponseModel

/**
 * 埋点
 *
 * 公共参数   请求头内容
public_app_id string  后台分配
public_idfa  string
public_uuid string
public_imei string
public_oaid  string
public_device_id string

接口参数  post
1.进入页面
page_id  string   页面ID 定义
user_id  string  用户ID
rand   string   8位随机字符串

2. 退出页面    （单次进入与退出的rand值一致）
page_id string  页面ID
user_id   用户ID
rand   string   8位随机字符串
leave_flg    string  Y 退出APP

 */
object HnTracking {

    private const val ACTION_ENTER = "enter"
    private const val ACTION_LEAVE = "leave"

    private val uploadUrl by lazy {
//        if (NetConstant.SERVER_IS_TEST){
//            "${NetConstant.TRACKING_TEST}?action=upload"
//        }else{
//            "${NetConstant.TRACKING}?action=upload"
//        }
    }

    @Synchronized
    fun getRandomStr():String =
            "${System.currentTimeMillis()}".run {
                substring(length - 8,length)
            }

    @Synchronized
    fun onPageStart(pageId:String,random:String){
        if (random.isBlank() || pageId.isBlank()){
            return
        }
        val time = System.currentTimeMillis() / 1000
        HnLogUtils.e(HnTracking::class.java.simpleName, "page_id：${pageId}，action_category：${ACTION_ENTER} --->\n " +
                "headers -- > public_app_id：${HnTrackingConstant.APP_ID}，sign_timestamp：${time}，sign_value：${EncryptUtils.md5Encryp("${time}_${HnTrackingConstant.APP_KEY}")}\n" +
                " body   -- > page_id：${pageId}，user_id：${if (HnUserControl.getInstance().userId.isNullOrEmpty()) "" else HnUserControl.getInstance().userId}，" +
                "rand：${random}，user_create_time：${HnUserControl.getInstance().user_Create_Time}，action_category：${ACTION_ENTER}"
        )
//        EventBus.getDefault().post(TrackBean().run {
//            page_id = pageId
//            action_category = ACTION_ENTER
//            headerBean = TrackBean.HeaderBean(HnTrackingConstant.APP_ID,"$time",EncryptUtils.md5Encryp("${time}_${HnTrackingConstant.APP_KEY}"))
//            bodyBean = TrackBean.BodyBean(page_id,ACTION_ENTER,HnUserControl.getInstance().userId,random,HnUserControl.getInstance().user_Create_Time)
//            this
//        })
//        OkGo.post<BaseResponseModel>(uploadUrl)
//                .headers("public-app-id",HnTrackingConstant.APP_ID)
//                .headers("sign-timestamp", "$time")
//                .headers("sign-value", EncryptUtils.md5Encryp("${time}_${HnTrackingConstant.APP_KEY}"))
//                .params("page_id", pageId)
//                .params("user_id",if (HnUserControl.getInstance().userId.isNullOrEmpty()) "" else HnUserControl.getInstance().userId)
//                .params("rand", random)
//                .params("user_create_time",HnUserControl.getInstance().user_Create_Time)
//                .params("action_category",ACTION_ENTER)
//                .isMultipart(true)
//                .execute(object : JsonCallback<BaseResponseModel?>() {
//                    override fun onRequestSuccess(model: BaseResponseModel?, response: String) {}
//                    override fun onRequestFailure(code: Int, msg: String) {}
//                })
    }

    @Synchronized
    fun onPageEnd(pageId:String,random:String){
        if (random.isBlank() || pageId.isBlank()){
            return
        }
        val time = System.currentTimeMillis() / 1000
        HnLogUtils.e(HnTracking::class.java.simpleName, "page_id：${pageId}，action_category：${ACTION_LEAVE} --->\n " +
                "headers -- > public_app_id：${HnTrackingConstant.APP_ID}，sign_timestamp：${time}，sign_value：${EncryptUtils.md5Encryp("${time}_${HnTrackingConstant.APP_KEY}")}\n" +
                " body   -- > page_id：${pageId}，user_id：${if (HnUserControl.getInstance().userId.isNullOrEmpty()) "" else HnUserControl.getInstance().userId}，" +
                "rand：${random}，user_create_time：${HnUserControl.getInstance().user_Create_Time}，action_category：${ACTION_LEAVE}"
        )
//        EventBus.getDefault().post(TrackBean().run {
//            page_id = pageId
//            action_category = ACTION_LEAVE
//            headerBean = TrackBean.HeaderBean(HnTrackingConstant.APP_ID,"$time",EncryptUtils.md5Encryp("${time}_${HnTrackingConstant.APP_KEY}"))
//            bodyBean = TrackBean.BodyBean(page_id,ACTION_LEAVE,HnUserControl.getInstance().userId,random,HnUserControl.getInstance().user_Create_Time)
//            this
//        })
//        OkGo.post<BaseResponseModel>(uploadUrl)
//                .headers("public-app-id",HnTrackingConstant.APP_ID)
//                .headers("sign-timestamp", "$time")
//                .headers("sign-value", EncryptUtils.md5Encryp("${time}_${HnTrackingConstant.APP_KEY}"))
//                .params("page_id", pageId)
//                .params("user_id",if (HnUserControl.getInstance().userId.isNullOrEmpty()) "" else HnUserControl.getInstance().userId)
//                .params("rand", random)
//                .params("user_create_time",HnUserControl.getInstance().user_Create_Time)
//                .params("action_category",ACTION_LEAVE)
//                .isMultipart(true)
//                .execute(object : JsonCallback<BaseResponseModel?>() {
//                    override fun onRequestSuccess(model: BaseResponseModel?, response: String) {}
//                    override fun onRequestFailure(code: Int, msg: String) {}
//                })
    }
}