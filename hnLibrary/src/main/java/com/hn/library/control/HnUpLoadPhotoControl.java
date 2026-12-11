package com.hn.library.control;


import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

import com.hn.library.HnBaseApplication;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnLogUtils;
import com.tencent.cos.xml.CosXmlService;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.transfer.COSXMLUploadTask;
import com.tencent.cos.xml.transfer.TransferConfig;
import com.tencent.cos.xml.transfer.TransferManager;
import com.tencent.qcloud.core.auth.QCloudCredentialProvider;

import static com.hn.library.utils.HnUtils.checkConnectionOk;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：上传图片
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUpLoadPhotoControl {
    private static CosXmlService cosXmlService;
    public static COSXMLUploadTask cosxmlUploadTask;
    public static final int UploadImage = 1;
    public static final int UploadVideo = 2;
    public static final int UploadFile = 3;
    public static final int UploadVoice = 4;
    public static final int UploadMusic = 5;

    public static final String TYPE_FeedBack = "feedback";//反馈
    public static final String TYPE_Room= "room";//反馈

    /**
     * 初始化腾讯上传
     */
    public static void initTenceUpload() {

        //创建COSClientConfig对象，根据需要修改默认的配置参数
        String host = HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_BUCKET) +
                "-" + HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_APPID)
                + ".cos.accelerate.myqcloud.com";
        CosXmlServiceConfig serviceConfig = new CosXmlServiceConfig.Builder()
                .setAccelerate(true)
                .setAppidAndRegion(HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_APPID), HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_REGION))
                .isHttps(true)
                .setRegion(HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_REGION))
                .setDebuggable(false)
                .setHostFormat(host) // 修改请求的域名
                .addHeader("Host", host) // 修改 header 中的 host 字段

                .builder();

        QCloudCredentialProvider credentialProvider = new MyCredentialProvider();
        cosXmlService = new CosXmlService(HnBaseApplication.getContext(), serviceConfig, credentialProvider);

    }

    /**
     * 腾讯上传签名
     */
    public static void getTenSign(final String path, final int type, UpStutaListener listener) {
        mListener = null;
        mListener = listener;
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            if (mListener != null) {
                mListener.uploadError(1, "连接失败，请检查网络是否正常");
            }
            return;
        }
        if (TextUtils.isEmpty(path)) {
            if (mListener != null) {
                mListener.uploadError(1, "上传失败，地址错误");
            }
            return;
        }
        upload(path, type);
    }

    /**
     * 腾讯上传签名
     */
    public static void getTenSign(final String path, final int type) {
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            if (mListener != null) {
                mListener.uploadError(1, "连接失败，请检查网络是否正常");
            }
            return;
        }
        if (TextUtils.isEmpty(path)) {
            if (mListener != null) {
                mListener.uploadError(1, "上传失败，地址错误");
            }
            return;
        }
        upload(path, type);
    }

    public static void getTenSign(final String path, final int type, String uploadType, UpStutaListener listener) {
        mListener = null;
        mListener = listener;
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            if (mListener != null) {
                mListener.uploadError(1, "连接失败，请检查网络是否正常");
            }
            return;
        }
        if (TextUtils.isEmpty(path)) {
            if (mListener != null) {
                mListener.uploadError(1, "上传失败，地址错误");
            }
            return;
        }
        upload(path, type,uploadType);
    }

    private static void upload(final String path, final int type) {
        if (cosXmlService == null) {
            initTenceUpload();
        }
        String cosPath = null;

        if (UploadImage == type) {
            cosPath = "/image/" + HnDateUtils.today() + "/" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        } else if (UploadVideo == type) {
            cosPath = "/video/" + HnDateUtils.today() + "/" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        } else if (UploadFile == type) {
            if (TextUtils.isEmpty(HnUserControl.getInstance().getUserId())) {
                cosPath = "/file/" + HnDateUtils.today() + "/" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
            } else {
                cosPath = "/file/" + HnDateUtils.today() + "/" + HnUserControl.getInstance().getUserId() + "_" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
            }
        } else if (UploadVoice == type) {
            cosPath = "/voice/" + HnDateUtils.today() + "/" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        } else if (UploadMusic == type) {
            cosPath = "/music/" + HnDateUtils.today() + "/" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        }
        if (TextUtils.isEmpty(cosPath)) {
            if (mListener != null) {
                mListener.uploadError(1, "上传失败，请稍后重试");
            }
            return;
        }
        TransferConfig transferConfig = new TransferConfig.Builder().build();
        TransferManager transferManager = new TransferManager(cosXmlService, transferConfig);
        final String finalCosPath = cosPath;
        cosxmlUploadTask = transferManager.upload(HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_BUCKET)+"-"+HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_APPID),
                cosPath, path, null);
        cosxmlUploadTask.setCosXmlProgressListener(new CosXmlProgressListener() {
            @Override
            public void onProgress(long complete, long target) {
                final float progress = 1.0f * complete / target * 100;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (mListener != null) {
                            mListener.uploadProgress((int) progress);
                        }
                    }
                });
            }
        });

        cosxmlUploadTask.setCosXmlResultListener(new CosXmlResultListener() {
            @Override
            public void onSuccess(CosXmlRequest request, final CosXmlResult result) {
                if (result != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (mListener != null) {
                                String s = HnAppConfigUtil.getTencentConfig(NetConstant.IMAGE_CDN_PATH) + finalCosPath;
                                mListener.uploadSuccess(s, null, type);
                            }
                        }
                    });
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (mListener != null) {
                                mListener.uploadError(1, "上传失败，请稍后重试");
                            }
                        }
                    });
                }
            }

            @Override
            public void onFail(CosXmlRequest request, CosXmlClientException exception, CosXmlServiceException serviceException) {
                HnLogUtils.e("Failed: " + (exception == null ? serviceException.getMessage() : exception.toString()));
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (mListener != null) {
                            mListener.uploadError(1, "上传失败，请稍后重试");
                        }
                    }
                });
            }
        });
    }

    private static void upload(final String path, final int type, String uploadType) {
        if (cosXmlService == null) {
            initTenceUpload();
        }
        String cosPath = null;

        if (UploadImage == type) {
            cosPath = "/image/" + uploadType + "/" + HnDateUtils.today() + "/" + HnUserControl.getInstance().getUserId() + "_android_" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        } else if (UploadVideo == type) {
            cosPath = "/video/" + uploadType + "/" + HnDateUtils.today() + "/" + HnUserControl.getInstance().getUserId() + "_android_" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        } else if (UploadFile == type) {
            cosPath = "/file/" + uploadType + "/" + HnDateUtils.today() + "/" + HnUserControl.getInstance().getUserId() + "_android_" + System.currentTimeMillis() +"_"+path.substring(path.lastIndexOf("/") + 1);
        } else if (UploadVoice == type) {
            cosPath = "/voice/" + uploadType + "/" + HnDateUtils.today() + "/" + HnUserControl.getInstance().getUserId() + "_android_" + System.currentTimeMillis() + "." + path.substring(path.lastIndexOf(".") + 1);
        }
        if (TextUtils.isEmpty(cosPath)) {
            if (mListener != null) {
                mListener.uploadError(1, "上传失败，请稍后重试");
            }
            return;
        }
        TransferConfig transferConfig = new TransferConfig.Builder().build();
        TransferManager transferManager = new TransferManager(cosXmlService, transferConfig);
        final String finalCosPath = cosPath;
        cosxmlUploadTask = transferManager.upload(HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_BUCKET)+"-"+HnAppConfigUtil.getTencentConfig(NetConstant.TENCENT_APPID), cosPath, path, null);
        cosxmlUploadTask.setCosXmlProgressListener(new CosXmlProgressListener() {
            @Override
            public void onProgress(long complete, long target) {
                final float progress = 1.0f * complete / target * 100;
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (mListener != null) {
                            mListener.uploadProgress((int) progress);
                        }
                    }
                });
            }
        });

        cosxmlUploadTask.setCosXmlResultListener(new CosXmlResultListener() {
            @Override
            public void onSuccess(CosXmlRequest request, final CosXmlResult result) {
                if (result != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (mListener != null) {
                                String s = HnAppConfigUtil.getTencentConfig(NetConstant.IMAGE_CDN_PATH) + finalCosPath;
                                mListener.uploadSuccess(s, null, type);
                            }
                        }
                    });
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            if (mListener != null) {
                                mListener.uploadError(1, "上传失败，请稍后重试");
                            }
                        }
                    });
                }
            }

            @Override
            public void onFail(CosXmlRequest request, CosXmlClientException exception, CosXmlServiceException serviceException) {
                HnLogUtils.e("Failed: " + (exception == null ? serviceException.getMessage() : exception.toString()));
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        if (mListener != null) {
                            mListener.uploadError(1, "上传失败，请稍后重试");
                        }
                    }
                });
            }
        });
    }

    public static void stop() {
        if (cosxmlUploadTask != null) {
            cosxmlUploadTask.cancel();
        }
    }

    private static UpStutaListener mListener;

    public static void setUpStutaListener(UpStutaListener listener) {
        mListener = listener;
    }

    public static void removeUpListener() {
        mListener = null;
    }

    public interface UpStutaListener {
        void uploadSuccess(String key, Object token, int type);

        void uploadProgress(int progress);

        void uploadError(int code, String msg);
    }
}
