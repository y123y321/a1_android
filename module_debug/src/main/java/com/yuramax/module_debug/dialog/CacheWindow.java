package com.yuramax.module_debug.dialog;

import android.app.Activity;
import android.view.Gravity;
import android.widget.TextView;

import com.hjq.xtoast.XToast;
import com.hn.library.PushBean;
import com.yuramax.module_debug.R;
import com.yuramax.module_debug.ScreenUtils;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

public class CacheWindow extends XToast {

    private Activity activity;
    private TextView tvNowMemoryInfo;
    private Disposable disposable;

    public CacheWindow(Activity activity) {
        super(activity.getApplication());
        this.activity = activity;
        setView(R.layout.toast_cache_window);
        setGravity(Gravity.CENTER);
        initView();
    }

    private void initView() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        tvNowMemoryInfo = (TextView) findViewById(R.id.tvNowMemoryInfo);
        startTimeCount();
    }


    public void startTimeCount(){
        closeObservable();
        disposable = Observable.interval(0,2000, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<Long>() {
                    @Override
                    public void accept(Long aLong) throws Exception {
                        if (tvNowMemoryInfo == null) return;
                        long maxMemory = Runtime.getRuntime().maxMemory();
                        long totalMemory = Runtime.getRuntime().totalMemory();
                        long freeMemory = Runtime.getRuntime().freeMemory();
                        maxMemory /= (1024 * 1024);
                        totalMemory /= (1024 * 1024);
                        freeMemory /= (1024 * 1024);
                        String builder = "最大分配内存：" + maxMemory + "M" + "\n" +
                                "已分配：" + totalMemory + "M" + "\n" +
                                "这" + totalMemory + "M中有" + freeMemory + "M空闲";
                        tvNowMemoryInfo.setText(builder);
                    }
                });
    }

    public void closeObservable() {
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override
    public XToast setHeight(int height) {
        return super.setHeight(ScreenUtils.getScreenHeight(activity));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(PushBean bean) {

    }
}
