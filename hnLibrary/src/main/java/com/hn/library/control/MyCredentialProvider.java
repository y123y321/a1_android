package com.hn.library.control;

import android.text.TextUtils;

import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnUploadPhotoModel;
import com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider;
import com.tencent.qcloud.core.auth.QCloudLifecycleCredentials;
import com.tencent.qcloud.core.auth.SessionQCloudCredentials;
import com.tencent.qcloud.core.common.QCloudClientException;

import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;

/**
 * 上传
 */

public class MyCredentialProvider extends BasicLifecycleCredentialProvider {

    @Override
    protected QCloudLifecycleCredentials fetchNewCredentials() throws QCloudClientException {
        HnUploadPhotoModel.DBean uploadConfig = HnAppConfigUtil.getTencentConfig();
        if (uploadConfig == null || uploadConfig.getCredentials() == null || uploadConfig.getExpiredTime() <= 0
                || System.currentTimeMillis() > uploadConfig.getExpiredTime() * 1000) {
            uploadConfig = requestUploadConfig();
        }

        if (uploadConfig == null || uploadConfig.getCredentials() == null) {
            throw new QCloudClientException("获取腾讯上传配置失败");
        }

        String tmpSecretId = uploadConfig.getCredentials().getTmpSecretId();
        String tmpSecretKey = uploadConfig.getCredentials().getTmpSecretKey();
        String sessionToken = uploadConfig.getCredentials().getSessionToken();
        long expiredTime = uploadConfig.getExpiredTime();

        if (TextUtils.isEmpty(tmpSecretId) || TextUtils.isEmpty(tmpSecretKey) || TextUtils.isEmpty(sessionToken) || expiredTime <= 0) {
            throw new QCloudClientException("腾讯上传凭证无效");
        }

        return new SessionQCloudCredentials(tmpSecretId, tmpSecretKey, sessionToken, expiredTime);
    }

    private HnUploadPhotoModel.DBean requestUploadConfig() throws QCloudClientException {
        HnUploadPhotoModel model = Single.create((SingleOnSubscribe<HnUploadPhotoModel>) e -> {
            OkGo.<HnUploadPhotoModel>post(NetConstant.FILE_UPLOAD_API_TEN)
                    .execute(new JsonCallback<HnUploadPhotoModel>() {
                        @Override
                        public void onRequestSuccess(HnUploadPhotoModel model, String response) {
                            e.onSuccess(model);
                        }

                        @Override
                        public void onRequestFailure(int code, String msg) {
                            e.onSuccess(null);
                        }
                    });
        }).blockingGet();
        if (model == null || model.getD() == null || model.getD().getCredentials() == null) {
            throw new QCloudClientException("获取腾讯上传配置失败");
        }
        HnAppConfigUtil.setUploadConfig(model);
        return HnAppConfigUtil.getTencentConfig();
    }
}
