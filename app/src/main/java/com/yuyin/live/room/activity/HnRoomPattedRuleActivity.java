package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRelationShipBiz;
import com.yuyin.live.ui.relationship.model.HnRelationShipTypeModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnRoomPattedRuleActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecycler;

    private CommRecyclerAdapter mAdapter;
    private List<HnRelationShipTypeModel.DBean.ListBean> mData = new ArrayList<>();
    private HnRelationShipBiz mBiz;
    public static  void luncher(Activity activity,String userId){
        activity.startActivity(new Intent(activity,HnRoomPattedRuleActivity.class).putExtra("userId",userId));
    }
    @Override
    public int getContentViewId() {
        return R.layout.activity_room_patted_rule;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle("拍拍关系");
        setShowBack(true);
        mBiz = new HnRelationShipBiz();
        mBiz.setListener(this);

    }

    @Override
    public void getInitData() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                holder.setTextViewText(R.id.mTvName,mData.get(position).getIntimacy_category_name());
                holder.setTextViewText(R.id.mTvConetnt,mData.get(position).getIntimacy_category_declaration());
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg),mData.get(position).getIntimacy_category_icon_2());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_patter_rule;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new HnGridLayoutManager(this, 4));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mBiz.getRelationShipType(getIntent().getStringExtra("userId"));
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mBiz == null) return;
        if (mBiz.RelationShipType == type) {
            HnRelationShipTypeModel model = (HnRelationShipTypeModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                return;
            }
            mData.clear();
            mData.addAll(model.getD().getList()) ;
            mAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing()) return;
        HnToastUtils.showCenterToast(msg);
    }
}
