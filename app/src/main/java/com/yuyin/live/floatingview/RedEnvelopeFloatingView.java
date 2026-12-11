package com.yuyin.live.floatingview;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import androidx.core.view.ViewCompat;

import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnAppNotificationReadModel;
import com.yuyin.live.floatingview.utils.EnContext;
import com.yuyin.live.room.model.HnRedEnvelopeListModel;
import com.yuyin.live.room.model.HnRedEnvelopeNumModel;
import com.yuyin.live.ui.home.dailog.HnRedEnvelopeListDialog;

import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

public class RedEnvelopeFloatingView {

    private EnRedEnvelopeFloatingView mEnRedEnvelopeFloatingView;
    private static volatile RedEnvelopeFloatingView mInstance;
    private FrameLayout mContainer;
    ///用来请求未分配的红包接口
    private Disposable mRedEnvelopeObservable;
    private HnRedEnvelopeListModel redEnvelopeListModel;

    private RedEnvelopeFloatingView() {
    }

    public static RedEnvelopeFloatingView getInstance() {
        if (mInstance == null) {
            synchronized (RedEnvelopeFloatingView.class) {
                if (mInstance == null) {
                    mInstance = new RedEnvelopeFloatingView();
                }
            }
        }
        return mInstance;
    }

    private void showRedEnvelopeFloatingView(Context context,OnRedEnvelopeFloatCallClickListener onRedEnvelopeFloatCallClickListener,Activity activity) {
        synchronized (this) {
            if (mEnRedEnvelopeFloatingView != null) {
                return;
            }
            if(mContainer == null){
                mContainer = getActivityRoot(activity);
            }
            mEnRedEnvelopeFloatingView = new EnRedEnvelopeFloatingView(context.getApplicationContext(),onRedEnvelopeFloatCallClickListener);
            mEnRedEnvelopeFloatingView.setLayoutParams(getLayoutParams());
            addViewToWindow(mEnRedEnvelopeFloatingView);
        }
    }

    private FrameLayout getActivityRoot(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) activity.getWindow().getDecorView().findViewById(android.R.id.content);
        } catch (Exception e) {

        }
        return null;
    }

    private FrameLayout.LayoutParams getLayoutParams() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER_VERTICAL | Gravity.END;
        return params;
    }

    private void addViewToWindow(final EnRedEnvelopeFloatingView view) {
        if (mContainer == null) {
            return;
        }
        startToGetRedEnvelopeList();
        view.setVisibility(View.GONE);
        mContainer.addView(view);
    }


    public RedEnvelopeFloatingView show(OnRedEnvelopeFloatCallClickListener onRedEnvelopeFloatCallClickListener,Activity activity) {
        showRedEnvelopeFloatingView(EnContext.get(),onRedEnvelopeFloatCallClickListener,activity);
        return this;
    }

    public RedEnvelopeFloatingView attach(Activity activity) {
        attach(getActivityRoot(activity));
        return this;
    }

    public RedEnvelopeFloatingView attach(FrameLayout container) {
        if (container == null || mEnRedEnvelopeFloatingView == null) {
            mContainer = container;
            return this;
        }
        if (mEnRedEnvelopeFloatingView.getParent() == container) {
            return this;
        }
        if (mContainer != null && mEnRedEnvelopeFloatingView.getParent() == mContainer) {
            mContainer.removeView(mEnRedEnvelopeFloatingView);
        }
        try {
            if (mEnRedEnvelopeFloatingView.getParent() != null) {
                ((ViewGroup) mEnRedEnvelopeFloatingView.getParent()).removeView(mEnRedEnvelopeFloatingView);
            }
        } catch (Exception | Error e) {
            e.printStackTrace();
        }
        mContainer = container;
        addViewToWindow(mEnRedEnvelopeFloatingView);
        return this;
    }

    public RedEnvelopeFloatingView detach(Activity activity) {
        detach(getActivityRoot(activity));
        return this;
    }

    public RedEnvelopeFloatingView detach(FrameLayout container) {
        if (mEnRedEnvelopeFloatingView != null && container != null && ViewCompat.isAttachedToWindow(mEnRedEnvelopeFloatingView)) {
            container.removeView(mEnRedEnvelopeFloatingView);
        }
        if (mContainer == container) {
            mContainer = null;
        }
        if (mRedEnvelopeObservable != null) {
            mRedEnvelopeObservable.dispose();
            mRedEnvelopeObservable = null;
        }
        OkGo.getInstance().cancelTag(RedEnvelopeFloatingView.class.getSimpleName());
        return this;
    }

    public synchronized RedEnvelopeFloatingView remove() {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (mEnRedEnvelopeFloatingView == null) {
                    return;
                }
                mEnRedEnvelopeFloatingView.removeOnFloatClickListener();
                if (ViewCompat.isAttachedToWindow(mEnRedEnvelopeFloatingView) && mContainer != null) {
                    mContainer.removeView(mEnRedEnvelopeFloatingView);
                }
                if (mRedEnvelopeObservable != null) {
                    mRedEnvelopeObservable.dispose();
                    mRedEnvelopeObservable = null;
                }
                OkGo.getInstance().cancelTag(RedEnvelopeFloatingView.class.getSimpleName());
                mEnRedEnvelopeFloatingView = null;
            }
        });
        return this;
    }

    private void startToGetRedEnvelopeList() {
        if (mRedEnvelopeObservable != null) mRedEnvelopeObservable.dispose();
        mRedEnvelopeObservable = Observable.interval(0, 5*60* 1000, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<Long>() {
                    @Override
                    public void accept(Long aLong) throws Exception {
                        getRedEnvelopeList();
                    }
                });

    }

    //获取未分配的红包列表
    private void getRedEnvelopeList() {
        OkGo.getInstance().cancelTag(RedEnvelopeFloatingView.class.getSimpleName());
        OkGo.<HnRedEnvelopeListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RED_ENVELOPE_DELIVERY))
                .tag(RedEnvelopeFloatingView.class.getSimpleName())
                .execute(new JsonCallback<HnRedEnvelopeListModel>() {
                    @Override
                    public void onRequestSuccess(HnRedEnvelopeListModel model, String response) {
                        redEnvelopeListModel = model;
                        if(mEnRedEnvelopeFloatingView != null){
                            if(redEnvelopeListModel.getD() != null){
                                if( redEnvelopeListModel.getD().getRed_number() != null){
                                    if(redEnvelopeListModel.getD().getRed_number()>0){
                                        if(mEnRedEnvelopeFloatingView != null){
                                            mEnRedEnvelopeFloatingView.setVisibility(View.VISIBLE);
                                            mEnRedEnvelopeFloatingView.updateNum(model.getD().getRed_number());
                                        }
                                    }else{
                                        mEnRedEnvelopeFloatingView.setVisibility(View.GONE);
                                    }
                                }else{
                                    mEnRedEnvelopeFloatingView.setVisibility(View.GONE);
                                }
                            }else{
                                mEnRedEnvelopeFloatingView.setVisibility(View.GONE);
                            }
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        mEnRedEnvelopeFloatingView.setVisibility(View.GONE);
                        HnToastUtils.showBottomToast(msg);
                    }
                });
    }

    public void hiddenView(){
        if(mEnRedEnvelopeFloatingView != null){
            mEnRedEnvelopeFloatingView.setVisibility(View.GONE);
            if (mRedEnvelopeObservable != null) mRedEnvelopeObservable.dispose();
            OkGo.getInstance().cancelTag(RedEnvelopeFloatingView.class.getSimpleName());
        }
    }

//    public void showView(){
//        if(mEnRedEnvelopeFloatingView != null){
////            mEnRedEnvelopeFloatingView.setVisibility(View.VISIBLE);
//            startToGetRedEnvelopeList();
//        }
//    }

    public void refreshRedEnvelopeList(){
        if(mEnRedEnvelopeFloatingView != null){
            startToGetRedEnvelopeList();
        }
    }

    public interface OnRedEnvelopeFloatCallClickListener {
        void onCallClick();
    }

}
