package com.yuyin.live.room.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;

import com.hn.library.config.HnConstants;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnLoginTargetModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.home.adapter.HnExitRecommondRoomAdapter;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * 推荐房间
 */
@Deprecated
public class HnRoomRecommondActivity extends AppCompatActivity implements View.OnClickListener {

    private RecyclerView rvRecommondRoom;
    private View mView;

    private HnExitRecommondRoomAdapter mAdapter;
    private List<HnLoginTargetModel.DBean.TargetInfoBean.ListBean> mList = new ArrayList<>();
    private int mCurrentPosition = 0;//当前展示的item位置

    public static void luncher(Context context, ArrayList<HnLoginTargetModel.DBean.TargetInfoBean.ListBean> targetInfoBean) {
        context.startActivity(
                new Intent(context, HnRoomRecommondActivity.class)
                        .putParcelableArrayListExtra("bean", targetInfoBean)
        );
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_exit_recommond);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        rvRecommondRoom = findViewById(R.id.rvRecommondRoom);
        mView = findViewById(R.id.mView);
        findViewById(R.id.mIvClose).setOnClickListener(this);
        findViewById(R.id.mTvEnterRoom).setOnClickListener(this);
        findViewById(R.id.mTvExchange).setOnClickListener(this);

        ArrayList<HnLoginTargetModel.DBean.TargetInfoBean.ListBean> targetInfoBean = getIntent().getParcelableArrayListExtra("bean");
        if (targetInfoBean == null || targetInfoBean.size() <= 0) {
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.Setting.TOURIST_FIRST_RECOMMEND_ROOM, ""));
            finish();
            return;
        }
        mList.clear();
        mList.addAll(targetInfoBean);
        initRv();
        mView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
    }

    private void initRv() {
        mAdapter = new HnExitRecommondRoomAdapter(mList);
        rvRecommondRoom.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        rvRecommondRoom.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == RecyclerView.SCROLL_STATE_IDLE || newState == RecyclerView.SCROLL_STATE_DRAGGING) {
                    RecyclerView.LayoutManager layoutManager = rvRecommondRoom.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        LinearLayoutManager linearManager = (LinearLayoutManager) layoutManager;
                        mCurrentPosition = linearManager.findFirstVisibleItemPosition();

                    }
                }
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
            }
        });
        rvRecommondRoom.setAdapter(mAdapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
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
            case R.id.mIvClose:
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.Setting.TOURIST_FIRST_RECOMMEND_ROOM, ""));
                finish();
                break;
            case R.id.mTvEnterRoom:
                HnRoomEnterActivity.luncher(this, mList.get(mCurrentPosition).getRoom_id(), false, "", "", true);
                break;
            case R.id.mTvExchange:
                if (mCurrentPosition < mList.size()-1) {
                    rvRecommondRoom.smoothScrollToPosition(mCurrentPosition + 1);
                } else {
                    mCurrentPosition = 0;
                    rvRecommondRoom.scrollToPosition(mCurrentPosition);
                }
                break;
        }
    }
}
