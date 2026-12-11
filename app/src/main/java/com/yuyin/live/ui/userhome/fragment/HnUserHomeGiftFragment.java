package com.yuyin.live.ui.userhome.fragment;

import static android.content.Context.LAYOUT_INFLATER_SERVICE;
import static androidx.core.content.ContextCompat.getSystemService;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomNoTextLoadMoreView;
import com.reslibrarytwo.model.HnUserHomeGiftWallModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userhome.adapter.HnUserGiftAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnUserBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 礼物墙
 */
public class HnUserHomeGiftFragment extends BaseScollFragment implements BaseRequestStateListener {

    private static final String TYPE_ALL = "0";
    private static final String TYPE_GET = "1";
    private TextView mTvLit;
    private TextView mTvAll;
    private ImageView tips;
    @BindView(R.id.rvGet)
    RecyclerView rvGet;
    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;
    private HnUserGiftAdapter mGetAdapter;
    //    private HnUserGiftAdapter mAllAdapter;
    private int mGetPage = 1;
    private int mAllPage = 1;
    private List<HnUserHomeGiftWallModel.DBean.ListBean> mGetData = new ArrayList<>();
    private List<HnUserHomeGiftWallModel.DBean.ListBean> mAllData = new ArrayList<>();

    private String mUserUid;
    private HnUserBiz mUserBiz;
    private boolean mCurrentIsGet = true;//当前是否是已得到

    public static HnUserHomeGiftFragment newInstance(String name) {
        HnUserHomeGiftFragment fragment = new HnUserHomeGiftFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", name);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_user_home_gift_child;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null) {
            mUserUid = getArguments().getString("id", "");
        }
        mUserBiz = new HnUserBiz(mActivity);
        mUserBiz.setListener(this);

        initGetRv();

        mLoadLayout.setEmptyText((R.string.now_no_data));
        showLoading();
    }
    private void showLoading(){
        mLoadLayout.setVisibility(View.VISIBLE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
    }


    private void initGetRv() {
        mGetAdapter = new HnUserGiftAdapter(new ArrayList<>());
        mGetAdapter.getLoadMoreModule().setLoadMoreView(new CustomNoTextLoadMoreView());
        mGetAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mGetAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            if (mCurrentIsGet) {
                mGetPage += 1;
                getGetData();
                HnLogUtils.e("", "礼物墙：mCurrentIsGet:" + mCurrentIsGet + "，mGetPage:" + mGetPage);
            } else {
                mAllPage += 1;
                getAllData();
                HnLogUtils.e("", "礼物墙：mCurrentIsGet:" + mCurrentIsGet + "，mAllPage:" + mAllPage);
            }
        });
        rvGet.setLayoutManager(new GridLayoutManager(mActivity, 3));
        rvGet.setAdapter(mGetAdapter);

        View mHeaderView = LayoutInflater.from(mActivity).inflate(R.layout.header_layout_uh_gift, null);

        mTvLit = mHeaderView.findViewById(R.id.tvLit);
        mTvAll = mHeaderView.findViewById(R.id.tvAll);
        tips = mHeaderView.findViewById(R.id.tips);
        mTvLit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tabGetSelect(true);
            }
        });
        mTvAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tabGetSelect(false);
            }
        });

        tips.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopup(view);
            }
        });
        mGetAdapter.addHeaderView(mHeaderView);
    }

    private void showPopup(View anchorView) {

        // 加载 PopupWindow 的布局
        LayoutInflater inflater = (LayoutInflater) getContext()
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View popupView = inflater.inflate(R.layout.popup_layout, null);

        // 设置 PopupWindow 的大小和焦点
        boolean focusable = true; // 可以获得焦点
        final PopupWindow popupWindow = new PopupWindow(popupView,ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT, focusable);
        // 显示 PopupWindow
        float density = getResources().getDisplayMetrics().density;
//        popupWindow.showAsDropDown(anchorView, -(int)(250 * density), 10); // 往右移动 250 dp，往下移动 10 dp
        popupWindow.showAsDropDown(anchorView, 0, 0); // 显示在按钮的下方

    }

    private void tabGetSelect(boolean isGet) {
        if (mTvLit == null || mTvAll == null) return;
        changeGiftTab(isGet);
        if (isGet) {
            mTvLit.setTextColor(ContextCompat.getColor(getActivity(), R.color.black));
            mTvLit.setBackground(ContextCompat.getDrawable(getActivity(), R.drawable.shape_bg_main_select));
            mTvAll.setTextColor(ContextCompat.getColor(getActivity(), R.color.black));
            mTvAll.setBackground(ContextCompat.getDrawable(getActivity(), R.drawable.shape_bg_main_unselect));
        } else {
            mTvLit.setTextColor(ContextCompat.getColor(getActivity(), R.color.black));
            mTvLit.setBackground(ContextCompat.getDrawable(getActivity(), R.drawable.shape_bg_main_unselect));
            mTvAll.setTextColor(ContextCompat.getColor(getActivity(), R.color.black));
            mTvAll.setBackground(ContextCompat.getDrawable(getActivity(), R.drawable.shape_bg_main_select));
        }

    }

    @Override
    public void fetchData() {
        tabGetSelect(true);
    }

    public void changeGiftTab(boolean isGet) {
        if (rvGet == null || mGetAdapter == null) return;
        mCurrentIsGet = isGet;
        if (mCurrentIsGet) {
            if (mAllData.size() > 0) {
                rvGet.scrollToPosition(0);
            }
            if (mGetData.isEmpty()) {
                showLoading();
                mGetPage = 1;
                getGetData();

            } else {
                mGetAdapter.setList(mGetData);
                showGetEmptyView(true);
            }

        } else {
            if (mGetData.size() > 0) {
                rvGet.scrollToPosition(0);
            }
            if (mAllData.isEmpty()) {
                showLoading();
                mAllPage = 1;
                getAllData();
            } else {
                mGetAdapter.setList(mAllData);
                showGetEmptyView(false);
            }


        }
    }

    private void getAllData() {
        if (mUserBiz != null) {
            mUserBiz.getUserGiftWallData(mUserUid, TYPE_ALL, mAllPage);
        }
    }

    private void getGetData() {
        if (mUserBiz != null) {
            mUserBiz.getUserGiftWallData(mUserUid, TYPE_GET, mGetPage);
        }
    }

    private synchronized void showGetEmptyView(boolean isGet) {
        if (mGetAdapter == null || mGetAdapter.getDefItemCount() < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
            mLoadLayout.setVisibility(View.VISIBLE);
        } else {
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            mLoadLayout.setVisibility(View.GONE);
        }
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
        return rvGet;
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mUserBiz == null) return;
        if (mUserBiz.UserGiftWall.equals(type)) {
            HnUserHomeGiftWallModel model = (HnUserHomeGiftWallModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showGetEmptyView(TYPE_GET.equals(response));
                return;
            }
            if (TYPE_GET.equals(response)) {
                if (mGetPage == 1) {
                    mGetData.clear();
                    mGetAdapter.setList(model.getD().getList());
                } else {
                    mGetAdapter.addData(model.getD().getList());
                }
                mGetData.addAll(model.getD().getList());
                HnUiUtils.setRefreshMode(mGetAdapter, mGetPage, 20, mGetAdapter.getData().size());
                HnLogUtils.e("", "礼物墙结果：mGetPage:" + mGetPage + "，mGetData:" + mGetData.size());
            } else {
                if (mAllPage == 1) {
                    mAllData.clear();
                    mGetAdapter.setList(model.getD().getList());
                } else {
                    mGetAdapter.addData(model.getD().getList());
                }
                mAllData.addAll(model.getD().getList());
                HnUiUtils.setRefreshMode(mGetAdapter, mAllPage, 20, mGetAdapter.getData().size());
                HnLogUtils.e("", "礼物墙结果：mAllPage:" + mAllPage + "，mAllData:" + mAllData.size());
            }

            showGetEmptyView(TYPE_GET.equals(response));
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mUserBiz == null) return;
        showGetEmptyView(TYPE_GET.equals(msg));
    }
}
