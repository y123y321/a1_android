package com.yuyin.live.room.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnGiftScrawlSendBean;
import com.yuyin.live.ui.gift.dialog.HnGiftScrawlDialog;

import java.util.HashMap;
import java.util.List;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;

/**
 */

public class HnGetBitmapControl {


    /**
     * 回调接口
     */
    public interface UploadCallback {

        /**
         * 上传完成
         */
        void onSuccess(HashMap<String, Bitmap> mBitmapData);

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
    public static void putImgs(Context context, final List<HnGiftScrawlSendBean> images, final UploadCallback qiNiuCallback) {
        // 七牛返回的文件名
        HashMap<String, Bitmap> mBitmapData = new HashMap<>();
        try {
            Observable
                    // 依次发送list中的数据
                    .fromIterable(images)
                    // 变换，在这里上传图片
                    // 修改为concatMap确保图片顺序
                    .concatMap(new Function<HnGiftScrawlSendBean, ObservableSource<Integer>>() {
                        @Override
                        public ObservableSource<Integer> apply(final HnGiftScrawlSendBean s) {
                            return Observable.create(new ObservableOnSubscribe<Integer>() {
                                @Override
                                public void subscribe(final ObservableEmitter<Integer> emitter) {
                                    if (context == null) {
                                        emitter.onNext(images.indexOf(s));
                                        emitter.onComplete();

                                    } else if (images.indexOf(s) == 0 || !s.getModel().getGift_logo().equals(images.get(images.indexOf(s) - 1).getModel().getGift_logo())) {
                                        Glide.with(context)
                                                .asBitmap()
                                                .load(NetConstant.setImageUriMid(s.getModel().getGift_logo()))
                                                .diskCacheStrategy(DiskCacheStrategy.ALL)
                                                .centerCrop()
                                                .override(HnDimenUtil.dp2px(HnUiUtils.getContext(), HnGiftScrawlDialog.ScrawlW_H),
                                                        HnDimenUtil.dp2px(HnUiUtils.getContext(), HnGiftScrawlDialog.ScrawlW_H))
                                                .into(new SimpleTarget<Bitmap>(HnDimenUtil.dp2px(HnUiUtils.getContext(), HnGiftScrawlDialog.ScrawlW_H),
                                                        HnDimenUtil.dp2px(HnUiUtils.getContext(), HnGiftScrawlDialog.ScrawlW_H)) {
                                                    @Override
                                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                                        if (!mBitmapData.containsKey(s.getModel().getGift_logo())) {
                                                            mBitmapData.put(s.getModel().getGift_logo(), resource);
                                                        }
                                                        emitter.onNext(images.indexOf(s));
                                                        emitter.onComplete();
                                                    }
                                                });
                                    } else {
                                        emitter.onNext(images.indexOf(s));
                                        emitter.onComplete();
                                    }
                                }
                            }).subscribeOn(AndroidSchedulers.mainThread());
                        }
                    })
                    // 线程切换
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(new Consumer<Integer>() {
                        @Override
                        public void accept(Integer o) {
                            // 如果全部完成，调用成功接口
                            if (o == images.size() - 1) {
                                qiNiuCallback.onSuccess(mBitmapData);
                            }
                        }
                    });

        } catch (Exception e) {
            qiNiuCallback.onError(e.getMessage());
        }


    }

}
