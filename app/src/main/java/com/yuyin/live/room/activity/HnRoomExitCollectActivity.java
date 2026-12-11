package com.yuyin.live.room.activity;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;
import com.yuyin.live.utils.HnHawkUtil;

public class HnRoomExitCollectActivity extends AppCompatActivity implements View.OnClickListener {
    private CheckBox mCheckBox;
    private String mRoomId;

    public static void luncher(Context context, String roomId, String roomName, String roomCover) {
//        if (Hawk.contains(HnHawkUtil.IgnoreHintCollectRoom) && HnHawkUtil.get(HnHawkUtil.IgnoreHintCollectRoom) != null) {
//            List<String> roomIds = HnHawkUtil.get(HnHawkUtil.IgnoreHintCollectRoom);
//            if (roomIds != null && roomIds.contains(roomId)) {
//                return;
//            }
//        }
//        context.startActivity(new Intent(context, HnRoomExitCollectActivity.class)
//                .putExtra("roomId", roomId)
//                .putExtra("roomName", roomName)
//                .putExtra("roomCover", roomCover)
//        );
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mRoomId = getIntent().getStringExtra("roomId");
        setContentView(R.layout.activity_room_exit_collect);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);

        FrescoImageView mIvImg = findViewById(R.id.mIvImg);
        TextView mTvRoomName = findViewById(R.id.mTvRoomName);
        mCheckBox = findViewById(R.id.mCheckBox);
        findViewById(R.id.mTvCollect).setOnClickListener(this);
        findViewById(R.id.mIvClose).setOnClickListener(this);

        mTvRoomName.setText(getIntent().getStringExtra("roomName"));
        FrescoExtKt.setControllerDefUrl(mIvImg, getIntent().getStringExtra("roomCover"));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mCheckBox != null && mCheckBox.isChecked() && !TextUtils.isEmpty(mRoomId)) {
            HnHawkUtil.insertStrList(HnHawkUtil.IgnoreHintCollectRoom, mRoomId);
        }
        HnAppManager.getInstance().finishActivity(this);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK)) {
            return false;
        } else {
            return super.onKeyDown(keyCode, event);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvCollect:
                HnUserControl.getInstance().setCollectRoom("N", mRoomId, new HnUserControl.OnUserFollowListener() {
                    @Override
                    public void onSuccess(String uid, String state, Object response) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast("收藏成功");
                        finish();
                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
                break;
            case R.id.mIvClose:
                finish();
                break;
        }
    }
}
