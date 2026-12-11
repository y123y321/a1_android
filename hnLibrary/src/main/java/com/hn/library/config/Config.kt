package com.hn.library.config

import com.alipay.android.phone.mrpc.core.b
import com.alipay.sdk.widget.WebViewWindow

data class Config(
    var apiUrl: String,
    var h5Url: String,
    var showUrl: String,
    var staticUrl: String,
    var gameUrl: String,
    val imAppId: Int,
    val zegoId: Int,
    val zegoSign: String,
    val ossConfig: OssConfig,
    val kiwiConfig: KiwiConfig? = null,
    val wxAppKey: String = "",
    val wxAppSecret: String = "",
    val nuggetRule: String = "https://voicefiles.yushangls.top/frount/xyp.png",
    val turntableRule: String = "https://voicefiles.yushangls.top/frount/zp.png",
    val buglyAppId: String = "0d7f141c06",
    val netGuardAppId: String = "",
    val test: Boolean = false,
)

data class OssConfig(
    val appId: String,
    val accessKeyId: String,
    val accessKeySecret: String,
    val bucket: String,
    val region: String,
    val cdn: String,

    )

data class KiwiConfig(
    val appKey: String,
    val apiName: String,
    val h5Name: String,
    val showName: String,
    val staticName: String,
    val gameName: String,
    )


interface ConfigProvider {
    companion object {
        val config get() = b1
        private val b1 by lazy {
            Config(
                apiUrl = "https://srv2-api.wanyou.chat",
                h5Url = "https://srv2-h5.wanyou.chat",
                showUrl = "https://show.b1test.top",
                staticUrl = "https://srv2-static.wanyou.chat",
                gameUrl = "https://game.b1test.top",
                imAppId = 1600139196,
                zegoId = 50208591,
                zegoSign = "db9b984270ea4a14012a6870bdab3f3c43ca3258e30851a7873915505ec5fd24",
                ossConfig = OssConfig(
                    appId = "1406851314",
                    accessKeyId = "AKID15DAvToxtiKjva9JH1Xs1xgCUZQ6ZoqJ",
                    accessKeySecret = "WxPrEOL5jXCfvzqUxSlrjPtA77uVt66u",
                    bucket = "test-11",
                    region = "ap-guangzhou",
                    cdn = "https://srv2-store.wanyou.chat"
                ),
                buglyAppId = "0d7f141c06",
                )
        }

        private val b1Game by lazy {
            Config(
                apiUrl = "https://wanyouapi.wanyou.chat:10086",
                h5Url = "https://wanyouh5.wanyou.chat:10083",
                showUrl = "https://show.b1test.top",
                staticUrl = "https://wanyoustatic.wanyou.chat:10082",
                gameUrl = "https://game.b1test.top",
                imAppId = 1600139196,
                zegoId = 50208591,
                zegoSign = "db9b984270ea4a14012a6870bdab3f3c43ca3258e30851a7873915505ec5fd24",
                ossConfig = OssConfig(
                    appId = "1406851314",
                    accessKeyId = "AKID15DAvToxtiKjva9JH1Xs1xgCUZQ6ZoqJ",
                    accessKeySecret = "WxPrEOL5jXCfvzqUxSlrjPtA77uVt66u",
                    bucket = "test-11",
                    region = "ap-guangzhou",
                    cdn = "https://srv2-store.wanyou.chat"
                ),
                buglyAppId = "0d7f141c06",
                netGuardAppId = "37c59eaf-a1a0-44c8-b22f-b4dbab0c90dd",
            )
        }

        private val ios by lazy {
            Config(
                apiUrl = "https://api.xinyuai.chat",
                h5Url = "https://h5.xinyuai.chat",
                showUrl = "https://show.b1test.top",
                staticUrl = "https://static.xinyuai.chat",
                gameUrl = "https://game.b1test.top",
                imAppId = 1600139196,
                zegoId = 50208591,
                zegoSign = "db9b984270ea4a14012a6870bdab3f3c43ca3258e30851a7873915505ec5fd24",
                ossConfig = OssConfig(
                    appId = "1406851314",
                    accessKeyId = "AKID15DAvToxtiKjva9JH1Xs1xgCUZQ6ZoqJ",
                    accessKeySecret = "WxPrEOL5jXCfvzqUxSlrjPtA77uVt66u",
                    bucket = "test-11",
                    region = "ap-guangzhou",
                    cdn = "https://srv2-store.wanyou.chat"
                ),
                buglyAppId = "0d7f141c06"
//                test = true,
            )
        }

        private val test by lazy {
            Config(
                apiUrl = "https://testapi.wanyou.chat",
//                apiUrl = "http://192.168.0.39:8000",
                h5Url = "http://162.14.116.37:83",
                showUrl = "http://show.b1test.top",
                staticUrl = "http://162.14.116.37:82",
                gameUrl = "http://game.b1test.top",
                imAppId = 1600138461,
                zegoId = 1031473875,
                zegoSign = "b8c6af300bcf255e621d3b840f2004f55c16a5943d186380c7c30e2024ae4231",
                ossConfig = OssConfig(
                    appId = "1406851314",
                    accessKeyId = "AKIDsjPtMnx1rcDcolcJm086qlbIkT8mNoJz",
                    accessKeySecret = "Vm044uV1NUM9l8pRtDLPKC52nIZbNuCP",
                    bucket = "php-test-lite",
                    region = "ap-guangzhou",
                    cdn = "https://test-php.wanyou.chat"
                ),
                buglyAppId = "0000000000",
                netGuardAppId = "",

//                test = true,
            )
        }

        private val test1 by lazy {
            Config(
                apiUrl = "https://testapi.wanyou.chat:10086",
//                apiUrl = "http://192.168.0.39:8000",
                h5Url = "https://testh5.wanyou.chat:10083",
                showUrl = "http://show.b1test.top",
                staticUrl = "http://static.testchat.com.cn:10082",
                gameUrl = "http://game.b1test.top",
                imAppId = 1600138461,
                zegoId = 1031473875,
                zegoSign = "b8c6af300bcf255e621d3b840f2004f55c16a5943d186380c7c30e2024ae4231",
                ossConfig = OssConfig(
                    appId = "1406851314",
                    accessKeyId = "AKIDsjPtMnx1rcDcolcJm086qlbIkT8mNoJz",
                    accessKeySecret = "Vm044uV1NUM9l8pRtDLPKC52nIZbNuCP",
                    bucket = "php-test-lite",
                    region = "ap-guangzhou",
                    cdn = "https://test-php.wanyou.chat"
                ),
                buglyAppId = "0000000000",
                netGuardAppId = "37c59eaf-a1a0-44c8-b22f-b4dbab0c90dd",

//                test = true,
            )
        }
    }
}
