package com.yuyin.live.task;

import com.hn.library.config.HnConstants;
import com.hn.library.launchstarter.Task;
import com.hn.library.utils.HnPrefUtils;

public class InitMiitTask extends Task {
    private static String SM_PublicKey = "MIIDLzCCAhegAwIBAgIBMDANBgkqhkiG9w0BAQUFADAyMQswCQYDVQQGEwJDTjELMAkGA1UECwwCU00xFjAUBgNVBAMMDWUuaXNodW1laS5jb20wHhcNMjMxMTIwMDIzMDEwWhcNNDMxMTE1MDIzMDEwWjAyMQswCQYDVQQGEwJDTjELMAkGA1UECwwCU00xFjAUBgNVBAMMDWUuaXNodW1laS5jb20wggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCN+hH4nZDSvJTtkY41Taoko3YUYhhDWa6GOet+DJjuw1DHawbB13LpTxpqNaKd6ETswYg4PExNkNKtmWgBt4Ilc9PWSCdcr1TUKBcqepAo+FmoaoK5TB/srdxHjqNWwa/xSf+nWeb0+cfBU9HJGsN6K+2KCi4aYJYDx2KGXDPf2GMqudNrnsaC50KMtGMydi/t/xG4Uo1GRK+AnkIMKIBEUFOtYi5nPBe4yfX4KKoY6OHyICBhk4+zl7jN+3Dh3/sPYI/WQGBfkpr6ggl8zNcjB1JEJPLWxKEopBQhHyBk6/jvlHBxdCnmwKH7VmoXf7H1eHAph8bgsE22jV9d+Q7dAgMBAAGjUDBOMB0GA1UdDgQWBBQw+okXw/Fhj3BKhQvdbLgWSe7eLjAfBgNVHSMEGDAWgBQw+okXw/Fhj3BKhQvdbLgWSe7eLjAMBgNVHRMEBTADAQH/MA0GCSqGSIb3DQEBBQUAA4IBAQAj2QQbOjN7vmutRIYn0g2cxkWY/M96eDujg9xbgQEEF1B4aDfSi8WyN/vqK0cEraG8O8AYHbJmKFy4QvRtGqHy5CxdUY8xsAqxhF6ZqqjuoIiT+iHk4Z4SA/IJRdCAiFqq3Zv8vKCfCQIJSusgOimxADv6FiYpO+gkr/9soqfVl8Six2BLD/3mhxojvLGbi6g+/17Z1DcpVCNK9Gvi9rejzeulc2wN8o/kyOhsOigKKjTmeJVfHSvw+bl1OqA2lBzOYoDatUo2TzS7MQ2FOgCo31drWLIBsNKizEFqNQZrjoD0bbGVDHkC5vALIgZZB1PRbj/NAemzR41FNRGOjwcE";

    @Override
    public void run() {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
            initSmSdk();
        }
    }


    public static void initSmSdk() {
// 如下条件判断保证只在主进程中初始化 SDK
//            String deviceId = SmAntiFraud.getDeviceId();
//        SmAntiFraud.SmOption option = new SmAntiFraud.SmOption();
//        option.setOrganization("aXjPsVRAIsqZwFAfgQiM");
//        option.setAppId("default");
//        option.setPublicKey(SM_PublicKey);
//        SmAntiFraud.registerServerIdCallback(new SmAntiFraud.IServerSmidCallback() {
//            @Override
//            public void onSuccess(String boxId) {
//                HnWriteLogSDCard.writeLog("initSmSdk---onSuccess：", boxId);
//
//            }
//
//            @Override
//            public void onError(int code) {
//                HnWriteLogSDCard.writeLog("initSmSdk---error：", String.valueOf(code));
//            }
//        });
//        SmAntiFraud.create(HnBaseApplication.getContext(), option);
    }
}
