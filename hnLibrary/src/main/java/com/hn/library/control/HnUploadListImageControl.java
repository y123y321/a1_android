package com.hn.library.control;

import android.annotation.SuppressLint;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

/**
 */

public class HnUploadListImageControl {


    /**
     * 回调接口
     */
    public interface UploadCallback {

        /**
         * 上传完成
         */
        void onSuccess(List<String> picUrls);

        /**
         * 上传失败
         */
        void onError(String msg);
    }

    /**
     * 上传图片到七牛
     *
     * @param images        图片地址
     * @param qiNiuCallback 回调接口
     */
    @SuppressLint("CheckResult")
    public static void putImgs(final List<String> images, final UploadCallback qiNiuCallback) {
        if (images == null || images.isEmpty()) {
            qiNiuCallback.onSuccess(new ArrayList<String>());
            return;
        }
        // 七牛返回的文件名
        final ArrayList<String> resultImagePath = new ArrayList<>();
        try {
            Observable
                    // 依次发送list中的数据
                    .fromIterable(images)
                    // 变换，在这里上传图片
                    // 修改为concatMap确保图片顺序
                    .concatMap(new Function<String, ObservableSource<String>>() {
                        @Override
                        public ObservableSource<String> apply(final String s) throws Exception {
                            return Observable.create(new ObservableOnSubscribe<String>() {
                                @Override
                                public void subscribe(final ObservableEmitter<String> emitter) throws Exception {
                                    HnUpLoadPhotoControl.getTenSign(s, HnUpLoadPhotoControl.UploadImage, new HnUpLoadPhotoControl.UpStutaListener() {
                                        @Override
                                        public void uploadSuccess(String key, Object token, int type) {
                                            if (!emitter.isDisposed()) {
                                                emitter.onNext(key);
                                                emitter.onComplete();
                                            }
                                        }

                                        @Override
                                        public void uploadProgress(int progress) {

                                        }

                                        @Override
                                        public void uploadError(int code, String msg) {
                                            if (!emitter.isDisposed()) {
                                                emitter.onError(new RuntimeException(msg));
                                            }
                                        }
                                    });
                                }
                            }).subscribeOn(Schedulers.io());
                        }
                    })
                    // 线程切换
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(new Consumer<String>() {
                        @Override
                        public void accept(String o) throws Exception {
                            resultImagePath.add(o);
                            // 如果全部完成，调用成功接口
                            if (resultImagePath.size() == images.size()) {
                                qiNiuCallback.onSuccess(resultImagePath);
                            }
                        }
                    }, new Consumer<Throwable>() {
                        @Override
                        public void accept(Throwable throwable) throws Exception {
                            qiNiuCallback.onError(throwable == null || throwable.getMessage() == null ? "上传失败，请稍后重试" : throwable.getMessage());
                        }
                    });

        } catch (Exception e) {
            qiNiuCallback.onError(e.getMessage());
        }


    }

    @SuppressLint("CheckResult")
    public static void putImgs(final List<String> images, int uploadType, String fileType, final UploadCallback qiNiuCallback) {
        if (images == null || images.isEmpty()) {
            qiNiuCallback.onSuccess(new ArrayList<String>());
            return;
        }
        // 七牛返回的文件名
        final ArrayList<String> resultImagePath = new ArrayList<>();
        try {
            Observable
                    // 依次发送list中的数据
                    .fromIterable(images)
                    // 变换，在这里上传图片
                    // 修改为concatMap确保图片顺序
                    .concatMap(new Function<String, ObservableSource<String>>() {
                        @Override
                        public ObservableSource<String> apply(final String s) throws Exception {
                            return Observable.create(new ObservableOnSubscribe<String>() {
                                @Override
                                public void subscribe(final ObservableEmitter<String> emitter) throws Exception {
                                    HnUpLoadPhotoControl.getTenSign(s, uploadType,fileType, new HnUpLoadPhotoControl.UpStutaListener() {
                                        @Override
                                        public void uploadSuccess(String key, Object token, int type) {
                                            if (!emitter.isDisposed()) {
                                                emitter.onNext(key);
                                                emitter.onComplete();
                                            }
                                        }

                                        @Override
                                        public void uploadProgress(int progress) {

                                        }

                                        @Override
                                        public void uploadError(int code, String msg) {
                                            if (!emitter.isDisposed()) {
                                                emitter.onError(new RuntimeException(msg));
                                            }
                                        }
                                    });
                                }
                            }).subscribeOn(Schedulers.io());
                        }
                    })
                    // 线程切换
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(new Consumer<String>() {
                        @Override
                        public void accept(String o) throws Exception {
                            resultImagePath.add(o);
                            // 如果全部完成，调用成功接口
                            if (resultImagePath.size() == images.size()) {
                                qiNiuCallback.onSuccess(resultImagePath);
                            }
                        }
                    }, new Consumer<Throwable>() {
                        @Override
                        public void accept(Throwable throwable) throws Exception {
                            qiNiuCallback.onError(throwable == null || throwable.getMessage() == null ? "上传失败，请稍后重试" : throwable.getMessage());
                        }
                    });

        } catch (Exception e) {
            qiNiuCallback.onError(e.getMessage());
        }


    }

}
