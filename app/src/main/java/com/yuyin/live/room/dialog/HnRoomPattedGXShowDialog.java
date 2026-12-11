package com.yuyin.live.room.dialog;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnGridLayoutManager;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRoomPattedGxInfoModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;


public class HnRoomPattedGXShowDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mViewLine1)
    View mViewLine1;
    @BindView(R.id.mIvHead1)
    FrescoImageView mIvHead1;
    @BindView(R.id.mTvUserName1)
    TextView mTvUserName1;
    @BindView(R.id.mIvHead2)
    FrescoImageView mIvHead2;
    @BindView(R.id.mTvUserName2)
    TextView mTvUserName2;


    public static HnRoomPattedGXShowDialog newInstance(String userId1, String userId2, String name1, String name2) {
        Bundle bundle = new Bundle();
        bundle.putString("userId1", userId1);
        bundle.putString("userId2", userId2);
        bundle.putString("name1", name1);
        bundle.putString("name2", name2);
        HnRoomPattedGXShowDialog dialog = new HnRoomPattedGXShowDialog();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_room_patted_gx_show;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder().setStyleId(R.style.PXCenterDialog).setGravity(Gravity.CENTER).setHeight(PARAMS_WrapContent).setWidth(80);
    }

    @Override
    public void initView(View view) {


    }

    @Override
    public void initData() {
        String userId1 = getArguments().getString("userId1");
        String userId2 = getArguments().getString("userId2");
        String name1 = getArguments().getString("name1");
        String name2 = getArguments().getString("name2");


        FrescoExtKt.setControllerDefUrl(mIvHead1, userId1);
        mTvUserName1.setText(name1);
        FrescoExtKt.setControllerDefUrl(mIvHead2, userId2);
        mTvUserName2.setText(name2);

        mTvHint.setVisibility(View.VISIBLE);
        mViewLine1.setVisibility(View.VISIBLE);

        mTvHint.setText("主持人正在为你们\n选择关系~");

    }


}
