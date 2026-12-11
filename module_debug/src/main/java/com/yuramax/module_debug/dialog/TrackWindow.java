package com.yuramax.module_debug.dialog;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.hjq.xtoast.XToast;
import com.hn.library.utils.HnToastUtils;
import com.yuramax.module_debug.R;
import com.yuramax.module_debug.TrackWindowManager;
import com.yuramax.module_debug.adapter.TrackAdapter;
import com.yuramax.module_debug.bean.LogcatInfo;
import com.yuramax.module_debug.manager.LogcatManager;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/10/25
 * desc   : 埋点
 * version: 1.0
 */
public class TrackWindow extends XToast implements View.OnClickListener, LogcatManager.Listener{

    private View mSaveView;
    private View mCleanView;
    private RecyclerView rvTrack;
    private View mDownView;
    private TrackAdapter mAdapter;
    private Activity activity;

    private String content = "HnTracking";

    public TrackWindow(Activity activity) {
        super(activity.getApplication());
        this.activity = activity;
        setView(R.layout.toast_track_window);
        setGravity(Gravity.CENTER);
        initView();
        LogcatManager.start(this);
    }

    private void initView() {
        mSaveView = findViewById(R.id.iv_log_save);
        mCleanView = findViewById(R.id.iv_log_clean);
        rvTrack = (RecyclerView) findViewById(R.id.rvTrackLog);
        mDownView = findViewById(R.id.ib_log_down);

        mAdapter = new TrackAdapter(new ArrayList<>());
        rvTrack.setLayoutManager(new LinearLayoutManager(activity));
        rvTrack.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                mAdapter.onItemClick(position);
            }
        });
        mAdapter.setOnItemLongClickListener(new OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(@NonNull BaseQuickAdapter adapter, @NonNull View view, int position) {

                if (activity == null) return true;
                ClipboardManager clipboard = (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
                clipboard.setPrimaryClip(ClipData.newPlainText("text", mAdapter.getData().get(position).getLog()));
                HnToastUtils.showBottomToast("已复制到剪贴板");
                return true;
            }
        });
        mSaveView.setOnClickListener(this);
        mCleanView.setOnClickListener(this);
        mDownView.setOnClickListener(this);
    }

    @Override
    public void onReceiveLog(LogcatInfo info) {
        // 这个 Tag 必须不在过滤列表中，并且这个日志是当前应用打印的
        if (Integer.parseInt(info.getPid()) == android.os.Process.myPid()) {
            rvTrack.post(new LogRunnable(info));
        }
    }

    @Override
    public void onClick(View v) {
        if (v == mSaveView) {
            TrackWindowManager.cancel();
            LogcatManager.destroy();
        }else if (v == mCleanView) {
            LogcatManager.clear();
            mAdapter.clearData();
        }else if (v == mDownView) {
            try {
                // 滚动到列表最底部
                rvTrack.smoothScrollToPosition(mAdapter.getData().size() - 1);
            } catch (Exception e) {
            }
        }
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics localDisplayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(localDisplayMetrics);
        return localDisplayMetrics.heightPixels - getStatusBarHeight(context);
    }

    public static int getStatusBarHeight(Context context) {
        int statusBarHeight = 0;
        try {
            Class<?> c = Class.forName("com.android.internal.R$dimen");
            Object o = c.newInstance();
            Field field = c.getField("status_bar_height");
            int x = (Integer) field.get(o);
            statusBarHeight = context.getApplicationContext().getResources().getDimensionPixelSize(x);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return statusBarHeight == 0 ? dip2px(context, 25) : statusBarHeight;
    }

    public static int dip2px(Context context, float dpValue) {
        final float scale = context.getApplicationContext().getResources().getDisplayMetrics().density;
        return (int) (dpValue * scale + 0.5f);
    }

    @Override
    public XToast setHeight(int height) {
        return super.setHeight(getScreenHeight(activity) / 2);
    }

    private class LogRunnable implements Runnable {

        private LogcatInfo info;

        private LogRunnable(LogcatInfo info) {
            this.info = info;
        }

        @Override
        public void run() {
            if (!info.getLevel().equals("E")) {
                return;
            }
            if (mAdapter.getData().size() > 0) {
                LogcatInfo lastInfo = mAdapter.getData().get(mAdapter.getData().size() - 1);
                if (info.getLevel().equals(lastInfo.getLevel())
                        && info.getTag().equals(lastInfo.getTag())
                        && info.getTime().equals(lastInfo.getTime())) {
                    if (lastInfo.getLog().contains("headers") && lastInfo.getLog().contains("body")){
                        return;
                    }
                    mAdapter.getData().get(mAdapter.getData().size() - 1).addLog(info.getLog());
                    mAdapter.notifyItemChanged(mAdapter.getData().size() - 1);
                }else {
                    if (info.getLog().contains(content) || info.getTag().contains(content)) {
                        mAdapter.addItem(info);
                        rvTrack.smoothScrollToPosition(mAdapter.getData().size() - 1);
                    }
                }
            }else {
                if (info.getLog().contains(content) || info.getTag().contains(content)) {
                    mAdapter.addItem(info);
                    rvTrack.smoothScrollToPosition(mAdapter.getData().size() - 1);
                }
            }
        }
    }
}