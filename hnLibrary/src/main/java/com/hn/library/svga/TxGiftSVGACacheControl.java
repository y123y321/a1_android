package com.hn.library.svga;

import android.annotation.SuppressLint;
import android.os.Environment;
import android.text.TextUtils;

import com.hn.library.utils.HnLogUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnGiftDownBean;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/**
 */

public class TxGiftSVGACacheControl {
    private String TAG = "HnGiftDownManager";
    private static TxGiftSVGACacheControl instance;


    public static TxGiftSVGACacheControl getInstance() {
        if (instance == null) {
            synchronized (TxGiftSVGACacheControl.class) {
                if (instance == null) {
                    instance = new TxGiftSVGACacheControl();
                }
            }
        }
        return instance;
    }


    /**
     * 下载礼物
     */
    @SuppressLint("CheckResult")
    public void downloadGift(HnGiftDownBean result) {
        if (result == null || TextUtils.isEmpty(result.getGiftSourceUrl())) return;
        if (!Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) return;
        Observable.just(result)
                .subscribeOn(Schedulers.io())
                .observeOn(Schedulers.io())
                .map(data -> downLoadBigLift(data))
                .subscribe(aVoid -> {

                });
    }

    /**
     * 下载礼物
     */
    @SuppressLint("CheckResult")
    public void downloadGiftWithoutSecret(HnGiftDownBean result) {
        if (result == null || TextUtils.isEmpty(result.getGiftSourceUrl())) return;
        if (!Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) return;
        Observable.just(result)
                .subscribeOn(Schedulers.io())
                .observeOn(Schedulers.io())
                .map(data -> downLoadBigLiftWithoutSecret(data))
                .subscribe(aVoid -> {

                });
    }


    public void downloadFile(final HnGiftDownBean bean) {
        if (bean == null || TextUtils.isEmpty(bean.getGiftSourceUrl())) {
            return;
        }
        try {
            GetRequest<File> request = OkGo.<File>get(bean.getGiftSourceUrl());
            //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
            OkDownload.request(bean.getGiftId(), request)//
                    .priority(1)//
                    .extra1(bean)//
                    .save()//
                    .register(new DownloadListener(bean.getGiftId()) {
                        @Override
                        public void onStart(Progress progress) {

                        }

                        @Override
                        public void onProgress(Progress progress) {

                        }

                        @Override
                        public void onError(Progress progress) {
                            HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + " 下载失败:" + progress.exception.getMessage());
                        }

                        @Override
                        public void onFinish(File file, Progress progress) {
                            //更新数据
                            try {
                                if (file.getAbsolutePath().endsWith(".mp4") || file.getAbsolutePath().endsWith(".MP4")) {
                                    HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",mp4文件加载完成：" + file.getAbsolutePath());
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                }
                            } catch (Exception e) {
                            }
                        }

                        @Override
                        public void onRemove(Progress progress) {

                        }
                    })
                    .start();
        } catch (Exception e) {
            HnLogUtils.i(TAG, "下载出现异常：" + e.getMessage());
        }
    }

    /**
     * 下载大礼物
     *
     * @param bean 礼物数据
     * @return
     */
    public boolean downLoadBigLift(final HnGiftDownBean bean) {
        if (bean == null || TextUtils.isEmpty(bean.getGiftSourceUrl())) {
            return false;
        }
        try {
            GetRequest<File> request = OkGo.<File>get(bean.getGiftSourceUrl());
            //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
            OkDownload.request(bean.getGiftId(), request)//
                    .priority(1)//
                    .extra1(bean)//
                    .save()//
                    .register(new DownloadListener(bean.getGiftId()) {
                        @Override
                        public void onStart(Progress progress) {

                        }

                        @Override
                        public void onProgress(Progress progress) {

                        }

                        @Override
                        public void onError(Progress progress) {
                            HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + " 下载失败:" + progress.exception.getMessage());
                        }

                        @Override
                        public void onFinish(File file, Progress progress) {
                            //更新数据
                            try {
                                if (file.getAbsolutePath().endsWith(".mp4") || file.getAbsolutePath().endsWith(".MP4")) {
                                    HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",mp4文件下载完成：" + file.getAbsolutePath());
                                    String newPath = secret(file.getAbsolutePath());
                                    if (!TextUtils.isEmpty(newPath)) {
                                        HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",mp4文件加密完成：" + newPath);
                                        bean.setGiftSourcePath(newPath);
                                        Hawk.put(HnGiftDownBean.GIFT_ID + bean.getGiftId(), bean);
                                    }
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                } else if (file.getAbsolutePath().endsWith(".svga")) {
                                    HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",svga文件下载完成：" + file.getAbsolutePath());
                                    String newPath = secret(file.getAbsolutePath());
                                    if (!TextUtils.isEmpty(newPath)) {
                                        HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",svga文件加密完成：" + newPath);
                                        bean.setGiftSourcePath(newPath);
                                        Hawk.put(HnGiftDownBean.GIFT_ID + bean.getGiftId(), bean);

                                    }
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                } else if (file.getAbsolutePath().endsWith(".png")
                                        || file.getAbsolutePath().endsWith(".jpg")
                                        || file.getAbsolutePath().endsWith(".jpeg")
                                ) {
                                    HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",图片文件下载完成：" + file.getAbsolutePath());
                                    bean.setGiftSourcePath(file.getAbsolutePath());
                                    Hawk.put(HnGiftDownBean.GIFT_ID + bean.getGiftId(), bean);
                                }

                            } catch (Exception e) {
                            }
                        }

                        @Override
                        public void onRemove(Progress progress) {

                        }
                    })
                    .start();
        } catch (Exception e) {
            HnLogUtils.i(TAG, "下载出现异常：" + e.getMessage());
        }
        return true;

    }

    public boolean downLoadBigLiftWithoutSecret(final HnGiftDownBean bean) {
        if (bean == null || TextUtils.isEmpty(bean.getGiftSourceUrl())) {
            return false;
        }
        try {
            GetRequest<File> request = OkGo.<File>get(bean.getGiftSourceUrl());
            //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
            OkDownload.request(bean.getGiftId(), request)//
                    .priority(1)//
                    .extra1(bean)//
                    .save()//
                    .register(new DownloadListener(bean.getGiftId()) {
                        @Override
                        public void onStart(Progress progress) {

                        }

                        @Override
                        public void onProgress(Progress progress) {

                        }

                        @Override
                        public void onError(Progress progress) {
                            HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + " 下载失败:" + progress.exception.getMessage());
                        }

                        @Override
                        public void onFinish(File file, Progress progress) {
                            //更新数据
                            try {
                                HnLogUtils.i(TAG, "礼物id:" + bean.getGiftId() + ",未加密文件下载完成：" + file.getAbsolutePath());
                                bean.setGiftSourcePath(file.getAbsolutePath());
                                Hawk.put(HnGiftDownBean.GIFT_ID + bean.getGiftId(), bean);
                            } catch (Exception e) {
                            }
                        }

                        @Override
                        public void onRemove(Progress progress) {

                        }
                    })
                    .start();
        } catch (Exception e) {
            HnLogUtils.i(TAG, "下载出现异常：" + e.getMessage());
        }
        return true;

    }


    /**
     * 是否需要下载大礼物视频，加密
     */
    public String isNeedDownloadBigGiftByVideo(String giftId, String giftSource) {
        if (!TextUtils.isEmpty(giftSource)) {
            if (!giftSource.startsWith("http")) return null;
            HnGiftDownBean downBean = Hawk.get(HnGiftDownBean.GIFT_ID + giftId);
            if (downBean == null || TextUtils.isEmpty(downBean.getGiftId())) {
                downloadGift(new HnGiftDownBean(giftId, giftSource));
                return null;
            } else if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                //判断该大礼物是否在sd卡中存在
                if (TextUtils.isEmpty(downBean.getGiftSourcePath())) {
                    downloadGift(new HnGiftDownBean(giftId, giftSource));
                    return null;
                } else {
                    File file = new File(downBean.getGiftSourcePath());
                    if (file == null || !file.exists()) {
                        downloadGift(new HnGiftDownBean(giftId, giftSource));
                        return null;
                    }
                }
            }
            return downBean.getGiftSourcePath();
        } else {
            return null;
        }
    }

    /**
     * 是否需要下载大礼物，加密
     */
    public String isNeedDownloadBigGift(String giftId, String giftSource) {
        if (!TextUtils.isEmpty(giftSource)) {
            if (!giftSource.startsWith("http")) return null;
            HnGiftDownBean downBean = Hawk.get(HnGiftDownBean.GIFT_ID + giftId);
            if (downBean == null || TextUtils.isEmpty(downBean.getGiftId())) {
                downloadGift(new HnGiftDownBean(giftId, giftSource));
                return null;
            } else if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                //判断该大礼物是否在sd卡中存在
                if (TextUtils.isEmpty(downBean.getGiftSourcePath())) {
                    downloadGift(new HnGiftDownBean(giftId, giftSource));
                    return null;
                } else {
                    File file = new File(downBean.getGiftSourcePath());
                    if (file == null || !file.exists()) {
                        downloadGift(new HnGiftDownBean(giftId, giftSource));
                        return null;
                    }
                }
            }
            return downBean.getGiftSourcePath();
        } else {
            return null;
        }
    }

    /**
     * 是否需要下载大礼物，不加密
     */
    public String isNeedDownloadBigGiftWithoutSecret(String giftId, String giftSource) {
        if (!TextUtils.isEmpty(giftSource)) {
            if (!giftSource.startsWith("http")) return null;
            HnGiftDownBean downBean = Hawk.get(HnGiftDownBean.GIFT_ID + giftId);
            if (downBean == null || TextUtils.isEmpty(downBean.getGiftId())) {
                downloadGiftWithoutSecret(new HnGiftDownBean(giftId, giftSource));
                return null;
            } else if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                //判断该大礼物是否在sd卡中存在
                if (TextUtils.isEmpty(downBean.getGiftSourcePath())) {
                    downloadGiftWithoutSecret(new HnGiftDownBean(giftId, giftSource));
                    return null;
                } else {
                    File file = new File(downBean.getGiftSourcePath());
                    if (file == null || !file.exists()) {
                        downloadGiftWithoutSecret(new HnGiftDownBean(giftId, giftSource));
                        return null;
                    }
                }
            }
            return downBean.getGiftSourcePath();
        } else {
            return null;
        }
    }


    //加密
    public String secret(String str) {
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        try {
            String newPath = str.substring(0, str.lastIndexOf("."));
            bis = new BufferedInputStream(new FileInputStream(str));
            bos = new BufferedOutputStream(new FileOutputStream(newPath));
            int n;
            while ((n = bis.read()) != -1) {
                bos.write(n + 1);
            }
            return newPath;
        } catch (Exception e) {
            HnLogUtils.i(TAG, "svga文件加密失败");
            return null;
        } finally {
            try {
                if (bis != null) bis.close();
                if (bos != null) bos.close();
            } catch (Exception e) {
            }
        }
    }
    //加密
    public String secretVideo(String str) {
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        try {
            String newPath = str.substring(0, str.lastIndexOf("."))+"_v";
            bis = new BufferedInputStream(new FileInputStream(str));
            bos = new BufferedOutputStream(new FileOutputStream(newPath));
            int n;
            while ((n = bis.read()) != -1) {
                bos.write(n + 1);
            }
            return newPath;
        } catch (Exception e) {
            HnLogUtils.i(TAG, "video文件加密失败");
            return null;
        } finally {
            try {
                if (bis != null) bis.close();
                if (bos != null) bos.close();
            } catch (Exception e) {
            }
        }
    }

    //解密
    public void decrypt(String str) {
        Observable.create(new ObservableOnSubscribe<String>() {
            @Override
            public void subscribe(ObservableEmitter<String> e) throws Exception {
                BufferedInputStream bis = null;
                BufferedOutputStream bos = null;
                try {
                    bis = new BufferedInputStream(new FileInputStream(str));
                    String newPath = str + ".1";
                    bos = new BufferedOutputStream(new FileOutputStream(newPath));
                    int n;
                    while ((n = bis.read()) != -1) {
                        bos.write(n - 1);
                    }
                    e.onNext(newPath);
                } catch (Exception ea) {
                    e.onNext("");
                } finally {
                    try {
                        if (bis != null) bis.close();
                        if (bos != null) bos.close();
                    } catch (Exception eaa) {
                    }
                }
                e.onComplete();
            }
        })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(result -> {
                    if (onDecryptFinishListener != null) {
                        onDecryptFinishListener.onDecryptFinish(result);
                    }
                });
    }

    //解密
    public void decrypt(String str, OnDecryptFinishListener onDecryptFinishListener) {
        Observable.create(new ObservableOnSubscribe<String>() {
            @Override
            public void subscribe(ObservableEmitter<String> e) throws Exception {
                BufferedInputStream bis = null;
                BufferedOutputStream bos = null;
                try {
                    bis = new BufferedInputStream(new FileInputStream(str));
                    String newPath = str + ".1";
                    bos = new BufferedOutputStream(new FileOutputStream(newPath));
                    int n;
                    while ((n = bis.read()) != -1) {
                        bos.write(n - 1);
                    }
                    e.onNext(newPath);
                } catch (Exception ea) {
                    e.onNext("");
                } finally {
                    try {
                        if (bis != null) bis.close();
                        if (bos != null) bos.close();
                    } catch (Exception eaa) {
                    }
                }
                e.onComplete();
            }
        })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(result -> {
                    if (onDecryptFinishListener != null) {
                        onDecryptFinishListener.onDecryptFinish(result);
                    }
                });
    }

    //解密
    public void decryptVideo(String str, OnDecryptFinishListener onDecryptFinishListener) {
        Observable.create(new ObservableOnSubscribe<String>() {
            @Override
            public void subscribe(ObservableEmitter<String> e) throws Exception {
                BufferedInputStream bis = null;
                BufferedOutputStream bos = null;
                try {
                    bis = new BufferedInputStream(new FileInputStream(str));
                    String newPath = str + ".temp";
                    bos = new BufferedOutputStream(new FileOutputStream(newPath));
                    int n;
                    while ((n = bis.read()) != -1) {
                        bos.write(n - 1);
                    }
                    e.onNext(newPath);
                } catch (Exception ea) {
                    e.onNext("");
                } finally {
                    try {
                        if (bis != null) bis.close();
                        if (bos != null) bos.close();
                    } catch (Exception eaa) {
                    }
                }
                e.onComplete();
            }
        })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(result -> {
                    if (onDecryptFinishListener != null) {
                        onDecryptFinishListener.onDecryptFinish(result);
                    }
                });
    }

    private OnDecryptFinishListener onDecryptFinishListener;

    public void setOnDecryptFinishListener(OnDecryptFinishListener onDecryptFinishListener) {
        this.onDecryptFinishListener = onDecryptFinishListener;
    }

    public interface OnDecryptFinishListener {
        void onDecryptFinish(String result);
    }
}
