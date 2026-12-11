package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.live.bean.HnLiveRoomSetModel;
import com.yuyin.live.room.TtRoomConstans;

import java.util.ArrayList;
import java.util.List;

/**
 * 直播房间内设置背景
 */
public class HnLiveRoomBgDialog extends AppCompatDialogFragment {


    private BaseActivity mActivity;
    private static HnLiveRoomBgDialog dialog;
    private RecyclerView mRecyclerBg;
    private CommRecyclerAdapter mBgAdapter;
    private List<HnLiveRoomSetModel.DBean.RoomBackgroundListBean> mRoomBgData = new ArrayList<>();

    private int mRoomBgItem = 0;

    private String category = TtRoomConstans.ROOM_CATE_NORMAL;

    private OnViewClickListener onViewClickListener;
    private String roomBgNow;//当前房间背景URL

    public static HnLiveRoomBgDialog newInstance(String category, int roomBg,String roomBgNow) {
        dialog = new HnLiveRoomBgDialog();
        Bundle bundle = new Bundle();
        bundle.putString("category", category);
        bundle.putString("roomBgNow", roomBgNow);
        bundle.putInt("roomBg", roomBg);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (getArguments() != null){
            category = getArguments().getString("category");
            roomBgNow = getArguments().getString("roomBgNow");
            mRoomBgItem = getArguments().getInt("roomBg");
        }
        View view = View.inflate(mActivity, R.layout.dialog_live_room_bg, null);
        mRecyclerBg = view.findViewById(R.id.mRecyclerBg);
        view.findViewById(R.id.tvCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        view.findViewById(R.id.tvSure).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (onViewClickListener != null && !mRoomBgData.isEmpty()){
                    String roomBgId = "";
                    for (int i = 0;i < mRoomBgData.size();i++){
                        if ("Y".equals(mRoomBgData.get(i).getSelected())){
                            roomBgId = mRoomBgData.get(i).getRoom_background_id();
                            break;
                        }
                    }
                    if (TextUtils.isEmpty(roomBgId)){
                        HnToastUtils.showBottomToast("请选择房间背景~");
                        return;
                    }
                    onViewClickListener.onSureClick(roomBgId);
                }
            }
        });

        initRv();
        initData();
        return initDialog(view);
    }

    private void initData() {
        String s = HnPrefUtils.getString(HnConstants.Setting.CACHE_LIVE_ROOM_START, "");
        if (!TextUtils.isEmpty(s)){
            HnLiveRoomSetModel fromJson = new Gson().fromJson(s, HnLiveRoomSetModel.class);
            mRoomBgData.clear();
            if (fromJson != null && fromJson.getD() != null){
                mRoomBgData.addAll(fromJson.getD().getRoom_background_list());
            }
            if (!mRoomBgData.isEmpty()){
                boolean hasY = false;//是否有Y

                for (int i = 0;i < mRoomBgData.size();i++){
                    if (!TextUtils.isEmpty(roomBgNow) && roomBgNow.equals(mRoomBgData.get(i).getRoom_background_url())){
                        mRoomBgData.get(i).setSelected("Y");
                        hasY = true;
                    }else {
                        mRoomBgData.get(i).setSelected("N");
                    }
                }
                if (!hasY){
                    mRoomBgData.get(0).setSelected("Y");
                }
            }

            if (mBgAdapter != null){
                mBgAdapter.notifyDataSetChanged();
            }
        }
    }

    private void initRv() {
        mRecyclerBg.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        mRecyclerBg.setNestedScrollingEnabled(false);
        mBgAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mRoomBgData.size()) return;
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), mRoomBgData.get(position).getRoom_background_url());
                holder.setTextViewText(R.id.mTvName, mRoomBgData.get(position).getRoom_background_name());
                RelativeLayout mRlClick = holder.getView(R.id.mRlClick);
                if ("Y".equals(mRoomBgData.get(position).getSelected())) {
                    mRlClick.setBackgroundResource(R.drawable.shape_green_6);
                } else {
                    mRlClick.setBackgroundResource(R.drawable.shape_transparent_6);

                }
                mRlClick.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        for (int i = 0;i < mRoomBgData.size();i++){
                            if (position == i){
                                mRoomBgData.get(i).setSelected("Y");
                            }else {
                                mRoomBgData.get(i).setSelected("N");
                            }
                        }
                        notifyDataSetChanged();
                        mRecyclerBg.scrollToPosition(mRoomBgItem);
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_live_room_bg_item;
            }

            @Override
            public int getItemCount() {
                return mRoomBgData.size();
            }
        };
        mRecyclerBg.setAdapter(mBgAdapter);
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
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



    public HnLiveRoomBgDialog setOnViewClickListener(OnViewClickListener onViewClickListener) {
        this.onViewClickListener = onViewClickListener;
        return this;
    }
    public interface OnViewClickListener{
        void onSureClick(String id);
    }

}