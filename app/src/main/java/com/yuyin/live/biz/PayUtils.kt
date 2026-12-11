package com.yuyin.live.biz

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Looper
import com.google.gson.Gson
import com.hn.library.base.BaseActivity
import com.hn.library.utils.HnIsInstallThirdAppUtil
import com.hn.library.utils.HnToastUtils
import com.sand.qzf.paytypesdk.base.PayTypeSdk
import com.sand.qzf.paytypesdk.base.Resp
import com.ss.android.dypay.api.DyPay
import com.ss.android.dypay.api.DyPayConstant
import com.ss.android.dypay.api.IDyPayResultCallback
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram
import com.tencent.mm.opensdk.openapi.WXAPIFactory
import com.yuyin.live.ui.account.model.HnRechargeAllSdkModel
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream

class PayUtils {
    companion object {
//        fun tryStartWeixin(model: HnRechargeMsgModel, context: Context): Boolean {
//            if (model.d?.code_url?.startsWith("weixin://") == true) {
//                try {
//                    val intent = Intent()
//                    intent.setAction(Intent.ACTION_VIEW)
//                    intent.setData(Uri.parse(model.d.code_url))
//                    context.startActivity(intent)
//                } catch (e: Exception) {
//                    HnToastUtils.showCenterToast("订单支付失败!")
//                    e.printStackTrace()
//                }
//                return true
//            }
//
//            if (model.d?.pay_model == "shandev4" && context is BaseActivity) {
//                sandPay(model, context)
//                return true
//            }
//            return false
//        }

//        fun tryStartAlipay(model: HnRechargeMsgModel, context: Context): Boolean {
//            if (model.d?.data?.startsWith("alipays://") == true) {
//                try {
//                    val intent = Intent()
//                    intent.setAction(Intent.ACTION_VIEW)
//                    intent.setData(Uri.parse(model.d.data))
//                    context.startActivity(intent)
//                } catch (e: Exception) {
//                    HnToastUtils.showCenterToast("订单支付失败!")
//                    e.printStackTrace()
//                }
//                return true
//            }
//
//            if (model.d?.pay_model == "shandev4" && context is BaseActivity) {
//                sandPay(model, context)
//                return true
//            }
//            return false
//        }

        fun sandPay(payData: String, context: BaseActivity) {
            try {
                val model = Gson().fromJson(payData, HnRechargeAllSdkModel::class.java)

                if(model.shandeType == "alipay"){
                    if (!HnIsInstallThirdAppUtil.checkAliPayInstalled(context)) {
                        HnToastUtils.showCenterToast("请先安装支付宝客户端")
                        return
                    }
                }else if(model.shandeType == "wechat"){
                    if (!HnIsInstallThirdAppUtil.isWeixinAvilible(context)) {
                        HnToastUtils.showCenterToast("请先安装微信客户端")
                        return
                    }
                }
                context.showDoing("", null)
                PayTypeSdk.getInstance().cashierPay(context, model.shandeData) {
                    context.done()
                    if (it.status == Resp.ERROR) {
                        HnToastUtils.showCenterToast("订单支付失败!")
                    }
                }
            } catch (e: Exception) {
                HnToastUtils.showCenterToast("订单支付失败!")
                e.printStackTrace()
            }
        }

        /**
         * Starts the Douyin APP payment flow with the prepay response returned by the server.
         * The SDK expects the seven fields from the APP prepay response as strings.
         */
        fun douyinPay(payData: String?, context: BaseActivity): Boolean {
            if (context.isFinishing || payData.isNullOrBlank()) {
                HnToastUtils.showCenterToast("订单支付失败!")
                return false
            }

            try {
                if (!DyPay.isDypayAppUsable(context)) {
                    HnToastUtils.showCenterToast("请安装或升级抖音客户端")
                    return false
                }

                val json = JSONObject(payData)
                fun required(vararg names: String): String? {
                    names.forEach { name ->
                        val value = json.optString(name).trim()
                        if (value.isNotEmpty() && !value.equals("null", ignoreCase = true)) {
                            return value
                        }
                    }
                    return null
                }

                val appId = required(DyPayConstant.K_PAY_INFO_PARAM_APPID)
                val partnerId = required(DyPayConstant.K_PAY_INFO_PARAM_PARTNERID)
                val prepayId = required(DyPayConstant.K_PAY_INFO_PARAM_PREPAYID, "payData")
                val packageValue = required(DyPayConstant.K_PAY_INFO_PARAM_PACKAGE, "packageSign")
                val nonceStr = required(DyPayConstant.K_PAY_INFO_PARAM_NONCESTR, "nonce")
                val timestamp = required(DyPayConstant.K_PAY_INFO_PARAM_TIMESTAMP, "timeStamp")
                val sign = required(DyPayConstant.K_PAY_INFO_PARAM_SIGN)
                if (appId == null || partnerId == null || prepayId == null
                    || packageValue == null || nonceStr == null || timestamp == null || sign == null
                ) {
                    HnToastUtils.showCenterToast("支付参数无效")
                    return false
                }

                val payInfo = linkedMapOf(
                    DyPayConstant.K_PAY_INFO_PARAM_APPID to appId,
                    DyPayConstant.K_PAY_INFO_PARAM_PARTNERID to partnerId,
                    DyPayConstant.K_PAY_INFO_PARAM_PREPAYID to prepayId,
                    DyPayConstant.K_PAY_INFO_PARAM_PACKAGE to packageValue,
                    DyPayConstant.K_PAY_INFO_PARAM_NONCESTR to nonceStr,
                    DyPayConstant.K_PAY_INFO_PARAM_TIMESTAMP to timestamp,
                    DyPayConstant.K_PAY_INFO_PARAM_SIGN to sign
                )

                context.showDoing("", null)
                DyPay(context).pay(payInfo, object : IDyPayResultCallback {
                    override fun onResult(map: Map<String, String>) {
                        val resultCode = map[DyPayConstant.KEY_RESULT_CODE]
                        val errorMsg = map[DyPayConstant.KEY_RESULT_MSG]
                        val finish = Runnable {
                            if (!context.isFinishing) {
                                context.done()
                                handleDouyinResult(resultCode, errorMsg)
                            }
                        }
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            finish.run()
                        } else {
                            context.runOnUiThread(finish)
                        }
                    }
                }, true)
                return true
            } catch (ignored: Exception) {
                if (!context.isFinishing) context.done()
                HnToastUtils.showCenterToast("订单支付失败!")
                return false
            }
        }

        private fun handleDouyinResult(resultCode: String?, errorMsg: String?) {
            when (resultCode) {
                DyPayConstant.RESULT_CODE_SUCCESS.toString(),
                DyPayConstant.RESULT_CODE_CANCEL.toString(),
                DyPayConstant.RESULT_CODE_PROCESSING.toString() -> Unit
                DyPayConstant.CJ_PAY_SDK_VERSION_ERROR.toString() ->
                    HnToastUtils.showCenterToast("抖音版本过低，请升级抖音")
                DyPayConstant.RESULT_CODE_DUPLICATED_BLOCK.toString() ->
                    HnToastUtils.showCenterToast("订单正在支付，请勿重复操作")
                else -> HnToastUtils.showCenterToast(
                    if (errorMsg.isNullOrBlank()) "订单支付失败!" else errorMsg
                )
            }
        }

        fun weixinMiniProgramPay(payBean:String , context: Context) {
            val model = Gson().fromJson(payBean, HnRechargeAllSdkModel::class.java)

            val appId = model.appid ?: return
            val api = WXAPIFactory.createWXAPI(context, appId)
            val req = WXLaunchMiniProgram.Req()
            req.userName = model.userName
            req.path = model.path
            req.miniprogramType = WXLaunchMiniProgram.Req.MINIPTOGRAM_TYPE_RELEASE
            api.sendReq(req)
        }

        fun startOutWebView(url: String, context: Context) {
            try {
                val intent = Intent()
                intent.setAction(Intent.ACTION_VIEW)
                intent.setData(Uri.parse(url))
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
                context.startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        fun saveForm(url: String, context: Context): String {
            val file = File(context.cacheDir, "pay.html")
            FileOutputStream(file).use {
                it.write(url.toByteArray())
                it.flush()
            }
            return Uri.fromFile(file).toString()
//            Router.openScene(context, RoutePath.pay, args = Bundle().apply {
//                putString("url", Uri.fromFile(file).toString())
//            })
        }
    }
}
