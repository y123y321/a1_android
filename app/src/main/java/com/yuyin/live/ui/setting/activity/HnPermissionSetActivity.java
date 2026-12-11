package com.yuyin.live.ui.setting.activity;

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

public class HnPermissionSetActivity extends BaseActivity {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<HnTabCateBean> mData=new ArrayList<>();
    @Override
    public int getContentViewId() {
        return R.layout.activity_permission_set;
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
                holder.setImageResource(R.id.mIvImg,mData.get(position).getPos());
                holder.setTextViewText(R.id.mTvName,mData.get(position).getType());
                holder.setTextViewText(R.id.mTvContent,mData.get(position).getName());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_permission_set;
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
                getAppDetailSettingIntent(HnPermissionSetActivity.this);

            }
        });
        mData.clear();
        mData.add(new HnTabCateBean("位置","获取当前位置，提供位置相关的功能匹配。", R.drawable.icon_permission_weizhi));
        mData.add(new HnTabCateBean("相机","访问摄像头以提供拍照或视频等功能。", R.drawable.icon_permission_xiangji));
        mData.add(new HnTabCateBean("麦克风","使用麦克风录音以提供与你消息、音视通话、录入等功能。", R.drawable.icon_permission_maikefeng));
        mData.add(new HnTabCateBean("悬浮窗","最小化房间、语音通话等功能。", R.drawable.icon_permission_xuanfuchuan));
        mData.add(new HnTabCateBean("存储","发送设备上的照片、文件等内容。", R.drawable.icon_permission_cunchu));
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
