package com.yuyin.live.ui.permission;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class TxNotificationPermissionSetActivity extends BaseActivity {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<HnTabCateBean> mData=new ArrayList<>();
    @Override
    public int getContentViewId() {
        return R.layout.activity_notification_permission_set;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setShowBack(true);

    }

    private void initAdapter() {
        mAdapter=new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if(position>=mData.size())return;
                holder.setTextViewText(R.id.mTvName,mData.get(position).getType());
                holder.setTextViewText(R.id.mTvContent,mData.get(position).getName());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_notifitcation_permission_set;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL,false));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                getAppDetailSettingIntent(TxNotificationPermissionSetActivity.this);

            }
        });
        mData.clear();
        mData.add(new HnTabCateBean("新消息系统通知","关闭后将无法接收到系统通知以及公告",0));
        mData.add(new HnTabCateBean("互动消息","关闭后将无法接收到接收到点赞、评论等通知",0));
        mData.add(new HnTabCateBean("私聊消息","关闭后将无法接收到好友给您发送的消息通知",0));
        mData.add(new HnTabCateBean("语音通话提醒","关闭后将无法接收到好友给您发起的语音通话提醒",0));
        mData.add(new HnTabCateBean("派单消息","关闭后达人将无法接收到派单通知",0));
        mAdapter.notifyDataSetChanged();
    }

    @Override
    public void getInitData() {
        initAdapter();
    }
    /**
     * 进入app的 跳转到权限设置界面
     */
    public  void getAppDetailSettingIntent(Context context) {
        Intent intent = new Intent();
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        if (Build.VERSION.SDK_INT >= 9) {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        } else if (Build.VERSION.SDK_INT <= 8) {
            intent.setAction(Intent.ACTION_VIEW);
            intent.setClassName("com.android.settings", "com.android.settings.InstalledAppDetails");
            intent.putExtra("com.android.settings.ApplicationPkgName", context.getPackageName());
        }
        context.startActivity(intent);
    }

}
