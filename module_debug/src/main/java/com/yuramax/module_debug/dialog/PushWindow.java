package com.yuramax.module_debug.dialog;

import android.app.Activity;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.hjq.xtoast.XToast;
import com.hn.library.utils.HnToastUtils;
import com.yuramax.module_debug.ChooseWindowManager;
import com.yuramax.module_debug.PushWindowManager;
import com.yuramax.module_debug.R;
import com.yuramax.module_debug.ScreenUtils;
import com.yuramax.module_debug.adapter.PushAdapter;
import com.hn.library.PushBean;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import java.util.ArrayList;
import java.util.List;

/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/10/25
 * desc   :
 * version: 1.0
 */
public class PushWindow extends XToast {
    private RecyclerView rv_push_list;
    private ImageView iv_log_clean;
    private ImageView iv_log_close;
    private ImageView iv_log_down;
    private RelativeLayout llTitleBar;
    private PushAdapter mAdapter;
    private List<PushBean> mData = new ArrayList<>();
    private Activity activity;

    public PushWindow(Activity activity) {
        super(activity.getApplication());
        this.activity = activity;
        setView(R.layout.toast_push_window);
        setGravity(Gravity.CENTER);
        initView();
    }

    private void initView() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        rv_push_list = (RecyclerView) findViewById(R.id.rv_push_list);
        iv_log_clean = (ImageView) findViewById(R.id.iv_log_clean);
        iv_log_close = (ImageView) findViewById(R.id.iv_log_close);
        iv_log_down = (ImageView) findViewById(R.id.iv_log_down);
        llTitleBar = (RelativeLayout) findViewById(R.id.llTitleBar);
        iv_log_clean.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mData.clear();
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
            }
        });
        iv_log_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PushWindowManager.cancel();
            }
        });
        iv_log_down.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PushWindowManager.cancel();
                ChooseWindowManager.show(activity);
            }
        });
        initRv();
    }

    private void initRv() {
        rv_push_list.setHasFixedSize(true);
        rv_push_list.setLayoutManager(new LinearLayoutManager(activity));

        mAdapter = new PushAdapter(mData);
        rv_push_list.setAdapter(mAdapter);
        mAdapter.setOnItemLongClickListener(new OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(@NonNull BaseQuickAdapter adapter, @NonNull View view, int position) {
                if (activity == null) return true;
                ClipboardManager clipboard = (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
                clipboard.setPrimaryClip(ClipData.newPlainText("text", mAdapter.getData().get(position).getContent()));
                HnToastUtils.showBottomToast("已复制到剪贴板");
                return true;
            }
        });
    }

    @Override
    public XToast setHeight(int height) {
        return super.setHeight(ScreenUtils.getScreenHeight(activity) / 2);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(PushBean bean) {
        if (bean == null) return;
        mData.add(bean);
        if (mAdapter != null){
            mAdapter.notifyItemInserted(mData.size());
            rv_push_list.smoothScrollToPosition(mData.size()-1);
        }
    }

}