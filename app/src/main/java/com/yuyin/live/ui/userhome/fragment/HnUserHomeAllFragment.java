package com.yuyin.live.ui.userhome.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.RoutePath;
import com.hn.library.Router;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.reslibrarytwo.model.RelationTopModel;
import com.yeyinglove.cheng.extra.ui.relationList.UserHomeRelationItemView;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import java.util.List;

import butterknife.BindView;

public class HnUserHomeAllFragment extends BaseScollFragment {

    //个人资料
    @BindView(R.id.mScrollView)
    View mScrollView;

    @BindView(R.id.rvRelation)
    RecyclerView rvRelation;
    @BindView(R.id.banner)
    View banner;
    @BindView(R.id.tvMyRelationShipTitle)
    TextView tvMyRelationShipTitle;
    @BindView(R.id.mTvMore)
    TextView mTvMore;

    private HnUserMessageDetailModel.DBean mUserBean;
    private String mUserId;
    private boolean isMe;


    public static HnUserHomeAllFragment newInstance(String mUserId) {
        HnUserHomeAllFragment fragment = new HnUserHomeAllFragment();
        Bundle bundle = new Bundle();
        bundle.putString("userId", mUserId);
        bundle.putString("id", mUserId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_user_home_all;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null) {
            mUserId = getArguments().getString("id");
            if (TextUtils.isEmpty(mUserId)) {
                mUserId = getArguments().getString("userId");
            }
            isMe = HnUserControl.getInstance().isMe(mUserId);
        }
        banner.setOnClickListener(v -> {
            Bundle bundle = null;
            if (!isMe) {
                bundle = new Bundle();
                bundle.putString("userId", mUserId);
            }
            Router.Companion.openScene(mActivity, RoutePath.relationList, bundle);
        });
        mTvMore.setOnClickListener(view -> {
            needRefresh = true;
            Bundle bundle = null;
            if (!isMe) {
                bundle = new Bundle();
                bundle.putString("userId", mUserId);
            }
            Router.Companion.openScene(mActivity, RoutePath.myRelation, bundle);
        });
        rvRelation.setLayoutManager(new LinearLayoutManager(mActivity));
        if (dataList != null) {
            updateRelationData(dataList);
            dataList = null;
            return;
        }
        if (isMe) {
            tvMyRelationShipTitle.setText("我的关系");
        } else {
            tvMyRelationShipTitle.setText("Ta的关系");
        }
    }

    public void updateUserBean(HnUserMessageDetailModel.DBean userBean) {
        mUserBean = userBean;
    }

    private List<RelationTopModel.ListBean> dataList;

    public void updateRelationData(List<RelationTopModel.ListBean> list) {
        if (isDetached() || tvMyRelationShipTitle == null) {
            dataList = list;
            return;
        }
        if (isMe) {
            tvMyRelationShipTitle.setText("我的关系（" + list.size() + "）");
        } else {
            tvMyRelationShipTitle.setText("Ta的关系（" + list.size() + "）");
        }
        CommRecyclerAdapter adapter = new CommRecyclerAdapter() {
            @Override
            public int getItemCount() {
                return list.size();
            }

            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                RelationTopModel.ListBean listBean = list.get(position);
                holder.<UserHomeRelationItemView>getView(R.id.relationView).setData(listBean);
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.item_user_home_relation;
            }
        };
        adapter.setOnItemClickListener(position -> {
            needRefresh = true;
            RelationTopModel.ListBean listBean = list.get(position);
            //跳转我的关系，对应的tab
            Bundle bundle = new Bundle();
            if (!isMe) {
                bundle.putString("userId", mUserId);
            }
            bundle.putString("tabId", listBean.getIntimacy_category_id());
            Router.Companion.openScene(mActivity, RoutePath.myRelation, bundle);
        });
        rvRelation.setAdapter(adapter);
    }


    private boolean needRefresh;

    @Override
    public void onStart() {
        super.onStart();
        if (needRefresh) {
            needRefresh = false;
            if (this.getActivity() instanceof HnUserHomeActivity) {
                ((HnUserHomeActivity) (this.getActivity())).updateRelationShipData();
            }
        }
    }

    @Override
    public void fetchData() {
    }


    @Override
    public void pullToRefresh() {
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (this.getActivity() instanceof HnUserHomeActivity) {
            ((HnUserHomeActivity) (this.getActivity())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mScrollView;
    }


}
