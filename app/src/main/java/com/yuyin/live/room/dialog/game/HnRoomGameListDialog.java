package com.yuyin.live.room.dialog.game;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.event.HnRoomGameEventBusModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomGameBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.model.HnRoomGameMethodModel;
import com.yuyin.live.room.model.HnRoomGamePlayListModel;
import com.yuyin.live.room.activity.HnRoomAddGameListActivity;
import com.yuyin.live.room.adapter.game.HnRoomGameListAdapter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 玩法列表
 **/
public class HnRoomGameListDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnRoomGameListDialog dialog;

    private RecyclerView rvGameList;
    private HnLoadingLayout loading;
    private HnRoomGameListAdapter mAdapter;
    private List<HnRoomGameMethodModel.DBean.ListBean> mList = new ArrayList<>();

    private boolean isHost = false;
    private String mRoomId = "";

    private HnRoomGameBiz mGameBiz;
    private Gson mGson;

    private long mClickTime = 0;
    private View mEmptyLayout;

    public static HnRoomGameListDialog newInstance(String roomId,boolean isHost) {
        dialog = new HnRoomGameListDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putBoolean("isHost", isHost);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (getArguments() != null){
            isHost = getArguments().getBoolean("isHost");
            mRoomId = getArguments().getString("roomId");
        }
        mGameBiz = new HnRoomGameBiz();
        View view = View.inflate(mActivity, R.layout.dialog_room_game_list, null);
        loading = view.findViewById(R.id.loading);
        loading.setStatus(HnLoadingLayout.Loading);

        ExtKt.visible(view.findViewById(R.id.tvAddPlay),isHost);
        ExtKt.onClick(view.findViewById(R.id.tvAddPlay), 1000, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                HnRoomAddGameListActivity.actionStart(mActivity,mRoomId);
                return null;
            }
        });

        rvGameList = view.findViewById(R.id.rvGameList);
        initRv();
        initData();
        return view;
    }

    private void initData() {
        mGameBiz.getRoomGameMethodList(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                HnRoomGameMethodModel model = (HnRoomGameMethodModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    if (mEmptyLayout != null && loading != null && mAdapter != null){
                        HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
                    }
                    return;
                }
                if(mList.size() > 0){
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

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    private void initRv() {
        mAdapter = new HnRoomGameListAdapter(mList);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (!showCanClickTouch()) return;

                HnRoomGameDetailDialog.newInstance(mRoomId,mList.get(position),isHost)
                        .show(getFragmentManager(),"gameDetailDialog");
            }
        });

        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) rvGameList.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("还没有互动玩法哦~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
        mAdapter.setEmptyView(mEmptyLayout);

        rvGameList.setLayoutManager(new LinearLayoutManager(mActivity));
        rvGameList.setAdapter(mAdapter);
    }


    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null){
            if (getDialog().getWindow() != null){
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.6)
                );
            }
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return initDialog();
    }

    private Dialog initDialog() {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        if (getView() != null){
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) ((mActivity.getWindowManager().getDefaultDisplay().getHeight()) * 0.5);
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(HnRoomGameEventBusModel model) {
        if (model == null) return;
        if (HnRoomGameEventBusModel.TYPE_METHOD_LIST_REFRESH == model.getType()){
            initData();
        }else if (HnRoomGameEventBusModel.TYPE_GAME_LIST_UPDATE == model.getType()){
            if (mGson == null){
                mGson = new Gson();
            }
            HnRoomGamePlayListModel hnRoomGamePlayListModel = mGson.fromJson(model.getData(), HnRoomGamePlayListModel.class);
            if (hnRoomGamePlayListModel == null || hnRoomGamePlayListModel.getData() == null
                    || hnRoomGamePlayListModel.getData().getList() == null || hnRoomGamePlayListModel.getData().getList().size() <= 0) {
                if (mEmptyLayout != null && loading != null && mAdapter != null){
                    mList.clear();
                    mAdapter.notifyDataSetChanged();
                    HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
                }
                return;
            }
            if (mList.size() > 0){
                mList.clear();
            }
            mList.addAll(hnRoomGamePlayListModel.getData().getList());
            if (mAdapter != null){
                mAdapter.notifyDataSetChanged();
            }
            if (mEmptyLayout != null && loading != null && mAdapter != null){
                HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
        }else if (HnRoomGameEventBusModel.TYPE_GAME_LIST_DISMISS_DIALOG == model.getType()){
            dismissAllowingStateLoss();
        }
    }
}