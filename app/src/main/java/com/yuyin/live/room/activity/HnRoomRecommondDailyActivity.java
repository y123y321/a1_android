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
import android.view.View;

import com.hn.library.config.HnConstants;
import com.hn.library.ext.RecyclerViewExtKt;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.home.adapter.HnIndicatorAdapter;
import com.yuyin.live.ui.home.adapter.HnRecommondRoomDailyAdapter;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.entity.HnRoomRecommendDailyBean;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * 每日推荐房间
 */
public class  HnRoomRecommondDailyActivity extends AppCompatActivity implements View.OnClickListener {

    private RecyclerView rvRecommondRoom;
    private RecyclerView rvIndicator;

    private HnRecommondRoomDailyAdapter mAdapter;
    private List<HnRoomRecommendDailyBean.DBean.ListBean> mList = new ArrayList<>();
    private int mCurrentPosition = 0;//当前展示的item位置

    private HnIndicatorAdapter mIndicatorAdapter;
    private List<Boolean> mIndicatorList = new ArrayList<>();

    private boolean isScrollToLeft = false;//是否向左滑
    private boolean isScrollStateSetting = false;


    public static void actionStart(Context context,HnRoomRecommendDailyBean bean) {
        context.startActivity(
                new Intent(context, HnRoomRecommondDailyActivity.class)
                    .putExtra("bean",bean)
        );
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_recommond_daily);
        HnPrefUtils.setString(HnConstants.Setting.ROOM_RECOMMEND_DAILY_DIALOG, HnDateUtils.dateFormat(System.currentTimeMillis()/1000+""));
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        rvRecommondRoom = findViewById(R.id.rvRecommondRoom);
        rvIndicator = findViewById(R.id.rvIndicator);
        findViewById(R.id.mIvClose).setOnClickListener(this);
        findViewById(R.id.viewClose).setOnClickListener(this);
        findViewById(R.id.mLl).setOnClickListener(this);

        initRv();
        initRvIndicator();

        HnRoomRecommendDailyBean bean = getIntent().getParcelableExtra("bean");
        if (bean == null){
            finish();
            return;
        }
        initData(bean);
        initListener();
    }

    private void initListener() {
        ExtKt.onClick(findViewById(R.id.mTvEnterRoom),1000, textView -> {
            if (mCurrentPosition < mList.size() && mCurrentPosition >= 0){
//                HnRoomEnterActivity.luncher(this, mList.get(mCurrentPosition).getRoom_id(), false, "", "", false);
                HnRoomEnterActivity.actionStart(this, HnTrackingConstant.Companion.getENTER_ROOM_HOME_DIALOG(), mList.get(mCurrentPosition).getRoom_id(), false, "", "", false);
            }
            return null;
        });
    }

    private void initData(HnRoomRecommendDailyBean model) {
        if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
            finish();
            return;
        }
        if (mList.size() > 0){
            mList.clear();
        }
        mList.addAll(model.getD().getList());
        if (mAdapter != null){
            mAdapter.notifyDataSetChanged();
        }

        if (mIndicatorList.size() > 0){
            mIndicatorList.clear();
        }
        for (int i = 0;i < mList.size();i++){
            mIndicatorList.add(i == 0);
        }
        if (mIndicatorAdapter != null){
            mIndicatorAdapter.notifyDataSetChanged();
        }
    }

    private void initRvIndicator() {
        mIndicatorAdapter = new HnIndicatorAdapter(mIndicatorList);
        rvIndicator.setLayoutManager(new LinearLayoutManager(this,RecyclerView.HORIZONTAL,false));
        rvIndicator.setAdapter(mIndicatorAdapter);
    }

    private void initRv() {
        mAdapter = new HnRecommondRoomDailyAdapter(mList);
        rvRecommondRoom.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        rvRecommondRoom.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                switch (newState){
                    case RecyclerView.SCROLL_STATE_IDLE:
                        if (isScrollStateSetting){
                            isScrollStateSetting = false;
                            return;
                        }
                        HnLogUtils.e("HnRoomRecommondDailyActivity","SCROLL_STATE_IDLE");
                        scrollToPosition();
                        break;
                    case RecyclerView.SCROLL_STATE_DRAGGING:
                        HnLogUtils.e("HnRoomRecommondDailyActivity","SCROLL_STATE_DRAGGING");
                        break;
                    case RecyclerView.SCROLL_STATE_SETTLING:
                        isScrollStateSetting = true;
                        HnLogUtils.e("HnRoomRecommondDailyActivity","SCROLL_STATE_SETTLING");
                        break;
                }
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                isScrollToLeft = dx < 0;
            }
        });
        RecyclerViewExtKt.setMaxFlingVelocity(rvRecommondRoom,0);
        rvRecommondRoom.setAdapter(mAdapter);
    }

    private void scrollToPosition(){
        RecyclerView.LayoutManager layoutManager = rvRecommondRoom.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearManager = (LinearLayoutManager) layoutManager;
            mCurrentPosition = linearManager.findFirstVisibleItemPosition();
            HnLogUtils.e("HnRoomRecommondDailyActivity","mCurrentPosition：" + mCurrentPosition);
            try {
                if (isScrollToLeft){
                    if (mCurrentPosition < 0){
                        mCurrentPosition = 0;
                    }
                }else {
                    if (mCurrentPosition < mList.size()){
                        mCurrentPosition++;
                    }else {
                        mCurrentPosition = mList.size()-1;
                    }
                }
                rvRecommondRoom.smoothScrollToPosition(mCurrentPosition);
                if (mIndicatorList.size() > 0){
                    if (mCurrentPosition >= mIndicatorList.size()){
                        return;
                    }
                    for (int i = 0;i < mIndicatorList.size();i++){
                        mIndicatorList.set(i,i == mCurrentPosition);
                    }
                    if (mIndicatorAdapter != null){
                        mIndicatorAdapter.notifyDataSetChanged();
                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().post(new EventBusBean(0,HnConstants.Setting.TOURIST_FIRST_RECOMMEND_ROOM,""));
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
            case R.id.viewClose:
            case R.id.mIvClose:
//                EventBus.getDefault().post(new EventBusBean(0, HnConstants.Setting.TOURIST_FIRST_RECOMMEND_ROOM, ""));
                finish();
                break;
            case R.id.mLl:
                break;
            case R.id.mTvExchange:
                if (mCurrentPosition+1 < mList.size()-1) {
                    rvRecommondRoom.smoothScrollToPosition(mCurrentPosition+1 );
                } else {
                    mCurrentPosition = 0;
                    rvRecommondRoom.scrollToPosition(mCurrentPosition);
                }
                break;
        }
    }


}
