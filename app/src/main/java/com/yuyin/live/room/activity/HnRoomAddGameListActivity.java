package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.event.HnRoomGameEventBusModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomGameBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.adapter.game.HnRoomGameAddListAdapter;
import com.yuyin.live.room.model.HnRoomAddGameListModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 添加玩法 -> 房间游戏
 */
public class HnRoomAddGameListActivity extends BaseActivity {

    @BindView(R.id.tvManager)
    AppCompatTextView tvManager;
    @BindView(R.id.tvAddCustom)
    TextView tvAddCustom;
    @BindView(R.id.rvGameList)
    RecyclerView rvGameList;
    @BindView(R.id.loading)
    HnLoadingLayout loading;
    private HnRoomGameAddListAdapter mAdapter;
    private List<HnRoomAddGameListModel.DBean.ListBean> mList = new ArrayList<>();

    private boolean isDeleteStates = false;//是否是删除状态

    private HnRoomGameBiz mGameBiz;
    private String mRoomId = "";
    private View mEmptyLayout;

    public static void actionStart(Activity activity,String roomId){
        activity.startActivity(
                new Intent(activity,HnRoomAddGameListActivity.class)
                    .putExtra("roomId",roomId)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_room_add_game_list;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setShowTitleBar(false);
        setSwipeBackEnable(false);

        loading.setStatus(HnLoadingLayout.Loading);

        mGameBiz = new HnRoomGameBiz();
        mRoomId = getIntent().getStringExtra("roomId");

        changeToNormalStatus();
        initRv();
    }

    private void changeToNormalStatus(){
        isDeleteStates = false;
        tvManager.setText("管理");
        tvAddCustom.setText("添加自定义");
        for (int i = 0;i < mList.size();i++){
            mList.get(i).setDelete(false);
            mList.get(i).setChecked(false);
        }
        if (mAdapter != null){
            mAdapter.notifyDataSetChanged();
        }
    }

    private void changeToDeleteStatus() {
        isDeleteStates = true;
        tvManager.setText("完成");
        tvAddCustom.setText("删除");
        for (int i = 0;i < mList.size();i++){
            mList.get(i).setDelete(true);
            mList.get(i).setChecked(false);
        }
        if (mAdapter != null){
            mAdapter.notifyDataSetChanged();
        }
    }

    private void initRv() {
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) rvGameList.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout

                .setEmptyText("还没有互动玩法哦~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mAdapter = new HnRoomGameAddListAdapter(mList);
        mAdapter.setEmptyView(mEmptyLayout);
        mAdapter.setListener(new HnRoomGameAddListAdapter.OnClickOrSelectListener() {
            @Override
            public void onClick(int adapterPosition) {
                if (mList.size() > adapterPosition){
                    mList.get(adapterPosition).setChecked(!mList.get(adapterPosition).isChecked());
                    if (mAdapter != null){
                        mAdapter.notifyItemChanged(adapterPosition);
                    }
                }

            }

            @Override
            public void onCheckedChanged(int adapterPosition, boolean isChecked) {
                if (mList.size() > adapterPosition){
                    mList.get(adapterPosition).setSelected(isChecked ? "Y" : "N");
                }
            }

            @Override
            public void onRootClick(HnRoomAddGameListModel.DBean.ListBean item) {
                if (HnRoomGameAddListAdapter.DELETE_CONFIG.equals(item.getType())) return;
                HnRoomUpdateGameActivity.actionStart(HnRoomAddGameListActivity.this,
                        mRoomId,
                        item.getRoom_game_id(),
                        item.getRoom_game_config_id(),
                        item.getRoom_game_name(),
                        item.getRoom_game_detail()
                );
            }
        });
        rvGameList.setLayoutManager(new LinearLayoutManager(this));
        rvGameList.setAdapter(mAdapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        ExtKt.hideKeyboard(this);
    }

    @Override
    public void getInitData() {
        mGameBiz.getRoomGameList(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (isFinishing()) return;
                HnRoomAddGameListModel model = (HnRoomAddGameListModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    return;
                }
                if (mList.size() > 0){
                    mList.clear();
                }
                mList.addAll(model.getD().getList());
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
                if (mEmptyLayout != null && loading != null && mAdapter != null){
                    HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mEmptyLayout != null && loading != null && mAdapter != null){
                    HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
                }
            }
        });
    }

    @OnClick({R.id.ibBack,R.id.tvManager,R.id.tvAddCustom})
    public void onClick(View view){
        switch (view.getId()){
            case R.id.ibBack:
                finish();
                break;
            case R.id.tvManager:
                if (isDeleteStates){
                    changeToNormalStatus();
                }else {
                    changeToDeleteStatus();
                }
                break;
            case R.id.tvAddCustom:
                if (isDeleteStates){
                    CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() { }
                        @Override
                        public void rightClick() {
                            if (mList.size() > 0){
                                StringBuilder game_id = new StringBuilder();
                                Iterator iterator = mList.iterator();
                                while (iterator.hasNext()) {
                                    HnRoomAddGameListModel.DBean.ListBean model = (HnRoomAddGameListModel.DBean.ListBean) iterator.next();
                                    if (model == null) return;
                                    if (model.isChecked()){
                                        game_id.append(model.getRoom_game_id())
                                                .append(",");
                                    }
                                }
                                String deleteId = "";
                                if (game_id.length() > 0){
                                    deleteId = game_id.substring(0,game_id.length()-1);
                                }
                                if (mGameBiz != null){
                                    mGameBiz.deleteRoomGame(mRoomId, deleteId, new BaseRequestStateListener() {
                                        @Override
                                        public void requesting() { }
                                        @Override
                                        public void requestSuccess(String type, String response, Object obj) {
                                            if (isFinishing()) return;
                                            if (!TextUtils.isEmpty(response)){
                                                HnToastUtils.showCenterToast(response);
                                            }
                                            getInitData();
                                            changeToNormalStatus();
                                        }

                                        @Override
                                        public void requestFail(String type, int code, String msg) {
                                            if (isFinishing()) return;
                                            HnToastUtils.showCenterToast(msg);
                                        }
                                    });
                                }
                            }
                        }
                    })
                            .setContent("确认删除选中的游戏？").showDialog();
                }else {
                    HnRoomUpdateGameActivity.actionStart(this,mRoomId);
                }
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(HnRoomGameEventBusModel model) {
        if (model == null) return;
        if (HnRoomGameEventBusModel.TYPE_GAME_LIST_REFRESH == model.getType()){
            getInitData();
        }
    }

    @Override
    protected void onDestroy() {
        //提交选中的游戏
        if (mList != null && mList.size() > 0){
            StringBuilder room_game_config_id = new StringBuilder();
            StringBuilder room_game_id = new StringBuilder();

            for (HnRoomAddGameListModel.DBean.ListBean bean : mList){
                if (bean == null) continue;
                if ("Y".equals(bean.getSelected())){
                    if (HnRoomGameAddListAdapter.DELETE_CONFIG.equals(bean.getType())){
                        room_game_config_id
                                .append(bean.getRoom_game_config_id())
                                .append(",");
                    }else {
                        room_game_id
                                .append(bean.getRoom_game_id())
                                .append(",");
                    }
                }
            }
            String game_config_id = "";
            if (room_game_config_id.length() > 0){
                game_config_id = room_game_config_id.substring(0,room_game_config_id.length()-1);
            }
            String game_id = "";
            if (room_game_id.length() > 0){
                game_id = room_game_id.substring(0,room_game_id.length()-1);
            }
            mGameBiz.saveRoomGameMethod(mRoomId, game_config_id, game_id, new BaseRequestStateListener() {
                @Override
                public void requesting() { }
                @Override
                public void requestSuccess(String type, String response, Object obj) {
                    if (isFinishing()) return;
                    if (!TextUtils.isEmpty(response)){
                        HnToastUtils.showCenterToast(response);
                    }
//                    EventBus.getDefault().post(new HnRoomGameEventBusModel(HnRoomGameEventBusModel.TYPE_METHOD_LIST_REFRESH));
                }
                @Override
                public void requestFail(String type, int code, String msg) {
                    if (isFinishing()) return;
                    HnToastUtils.showCenterToast(msg);
                }
            });
        }
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
