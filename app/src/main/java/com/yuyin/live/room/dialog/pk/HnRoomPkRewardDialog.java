package com.yuyin.live.room.dialog.pk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hn.library.base.BaseActivity;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.yuyin.live.R;
import com.yuyin.live.room.model.pk.HnRoomPkRewardModel;
import com.yuyin.live.room.adapter.pk.HnPkRoomRewardAdapter;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * 提前结束惩罚
 */
@SuppressLint("NewApi")
public class HnRoomPkRewardDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private RecyclerView rvPkReward;
    private Gson mGson;

    public static HnRoomPkRewardDialog newInstance() {
        HnRoomPkRewardDialog fragment = new HnRoomPkRewardDialog();
        Bundle bundle = new Bundle();
        fragment.setArguments(bundle);
        return fragment;
    }

    public static HnRoomPkRewardDialog newInstance(List<HnRoomPkRewardModel.DataBean.GiftListBean> gift_list) {
        HnRoomPkRewardDialog fragment = new HnRoomPkRewardDialog();
        Bundle bundle = new Bundle();
        // 使用 JSON 字符串传递数据，避免 Parcelable 问题
        Gson gson = new Gson();
        String json = gson.toJson(gift_list);
        bundle.putString("gift_list_json", json);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        mGson = new Gson();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View rootView = View.inflate(mActivity, R.layout.dialog_room_pk_reward, null);
        List<HnRoomPkRewardModel.DataBean.GiftListBean> gift_list = new ArrayList<>();
        if (getArguments() != null){
            String json = getArguments().getString("gift_list_json");
            if (!TextUtils.isEmpty(json)) {
                try {
                    Type type = new TypeToken<List<HnRoomPkRewardModel.DataBean.GiftListBean>>() {}.getType();
                    gift_list = mGson.fromJson(json, type);
                } catch (Exception e) {
                    gift_list = new ArrayList<>();
                }
            }
        }
        if (gift_list == null) {
            gift_list = new ArrayList<>();
        }

        int fullWidth = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);

        rvPkReward = rootView.findViewById(R.id.rvPkReward);

        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rvPkReward.getLayoutParams();
        if (gift_list != null){
            if (gift_list.size() == 1){
                layoutParams.width = fullWidth / 2;
                rvPkReward.setLayoutManager(new GridLayoutManager(mActivity,1, LinearLayoutManager.VERTICAL,false));
            }else {
                layoutParams.width = fullWidth;
                rvPkReward.setLayoutManager(new GridLayoutManager(mActivity,2, LinearLayoutManager.VERTICAL,false));
            }
        }
        rvPkReward.setLayoutParams(layoutParams);

        HnPkRoomRewardAdapter adapter = new HnPkRoomRewardAdapter();
        rvPkReward.setAdapter(adapter);
        adapter.setNewInstance(gift_list);

        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        if (getView() != null) {
            dialog.setContentView(getView());
        }
        dialog.setContentView(rootView);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = fullWidth;
        dialog.setCanceledOnTouchOutside(true);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }




    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "HnRoomPkEarlyTerminationDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}

