package com.yuyin.live.ui.home.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.widget.AppCompatTextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.live.LiveRoomStartSetMessageActivity;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.home.fragment.HnLiveRoomChildFragment;

public class HnLiveRoomListActivity extends BaseActivity {

    private HnLiveRoomChildFragment mFragment;
    private AppCompatTextView mTvTitleName;

    public static void launch(Activity activity, String typeId) {
        Intent intent = new Intent(activity, HnLiveRoomListActivity.class);
        intent.putExtra("typeId", typeId);
        activity.startActivity(intent);
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_live_room_list;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        mTvTitleName = findViewById(R.id.mTvTitleName);
        mTvTitleName.setText("个人电台");
        String typeId = getIntent().getStringExtra("typeId");
        if (typeId == null) {
            typeId = "0";
        }

        if (mFragment == null) {
            mFragment = HnLiveRoomChildFragment.newInstance(typeId, TtRoomConstans.ROOM_LIST_TYPE_CATEGORY);
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.mFrameLayout, mFragment).commitAllowingStateLoss();
        // 手动触发 Fragment 的数据加载
        mFragment.setUserVisibleHint(true);
        mFragment.fetchData();
        initlistener();
    }

    public void initlistener(){
        findViewById(R.id.mIvFinish).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        findViewById(R.id.mTvLiveStart).setVisibility(View.VISIBLE);
        findViewById(R.id.mTvLiveStart).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HnUserControl.getInstance().isHavePhone()) {
                    LiveRoomStartSetMessageActivity.luncher(HnLiveRoomListActivity.this, HnUserControl.getInstance().getOwnerLiveRoomId());
                } else {
                    HnBindPhoneHintActivity.luncher(HnLiveRoomListActivity.this, HnUiUtils.getString(R.string.create_room_need_bind_phone));
                }
            }
        });

    }
    @Override
    public void getInitData() {

    }
}
