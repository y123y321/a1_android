package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnRoomCamptionModel;
import com.yuyin.live.R;
import com.yuyin.live.room.adapter.HnRoomCamptionAdapter;
import com.yuyin.live.biz.HnRoomBiz;

import java.util.ArrayList;
import java.util.List;

/**
 * 设置房间冠名
 **/
public class HnRoomCamptionDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private TextView tvSure;
    private EditText etSearch;
    private RecyclerView rvCamption;
    private HnLoadingLayout mLoadLayout;
    private PtrClassicFrameLayout mRefresh;

    private View mEmptyLayout;
    private int mPage = 1;

    private BaseActivity mActivity;
    private static HnRoomCamptionDialog dialog;
    private String roomId;

    private OnCamptionListener onCamptionListener;

    private HnRoomCamptionAdapter mAdapter;
    private List<HnRoomCamptionModel.DBean.RowBean> mList = new ArrayList<>();

    private HnRoomBiz mRoomBiz;

    private String mSearchKey = "";

    public static HnRoomCamptionDialog newInstance(String roomId) {
        dialog = new HnRoomCamptionDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            roomId = getArguments().getString("roomId");
        }
        View view = View.inflate(mActivity, R.layout.dialog_room_camption, null);
        tvSure = view.findViewById(R.id.tvSure);
        etSearch = view.findViewById(R.id.etSearch);
        rvCamption = view.findViewById(R.id.rvCamption);
        mLoadLayout = view.findViewById(R.id.loading);
        mRefresh = view.findViewById(R.id.ptr_refresh);
        tvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onCamptionListener != null){
                    onCamptionListener.onSureClick();
                }
                dismissAllowingStateLoss();
            }
        });
        etSearch.setOnEditorActionListener((v, actionId, event) -> {
                    if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                        HnSystemUtils.hideSoftInput(etSearch);
                        mSearchKey = etSearch.getText().toString().trim();
                        getData();
                        return true;
                    }
                    return false;
                });
        initRefresh();
        initRv();
        getData();
        return view;
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getData();
        });
    }

    public void getData() {
        if (mRoomBiz != null){
            mRoomBiz.getPartyRoomCamption(roomId,mSearchKey,mPage,20);
        }
    }

    private void initRv() {
        mAdapter = new HnRoomCamptionAdapter(mList);
        rvCamption.setHasFixedSize(true);
        rvCamption.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        rvCamption.setAdapter(mAdapter);

        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) rvCamption.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
        mAdapter.setEmptyView(mEmptyLayout);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getData();
            }
        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mList.size()) return;
                switch (view.getId()){
                    case R.id.mIvUserImg:

                        break;
                    case R.id.mTvFun:
                        HnRoomCamptionModel.DBean.RowBean rowBean = mList.get(position);
                        if (rowBean == null) return;
                        if (TextUtils.isEmpty(rowBean.getNaming_status())) return;
                        if ("Y".equals(rowBean.getNaming_status())){
                            CommDialog.newInstance(mActivity)
                                    .setLeftText("取消")
                                    .setRightText("确定")
                                    .setContent(HnColorfulNicknameUtil.buildNicknameInText(
                                            "确定取消\n" + rowBean.getUser_nickname() + "冠名身份吗？",
                                            rowBean.getUser_nickname(), rowBean.getUser_colorful_nickname()))
                                    .setClickTwoListener(new CommDialog.TwoSelDialog() {
                                        @Override
                                        public void leftClick() { }

                                        @Override
                                        public void rightClick() {
                                            if (mRoomBiz != null){
                                                mRoomBiz.setPartyRoomCamption(mList.get(position).getUser_id(),roomId,"-1");
                                            }
                                        }
                                    })
                                    .show();
                        }else {
                            //设置冠名，弹出时间
                            HnRoomDatePickDialog.newInstance()
                                    .setOnItemClickListener(new HnRoomDatePickDialog.OnItemClickListener() {
                                        @Override
                                        public void onSureClick(String text) {
                                            //是否已有冠名
                                            if (mList.size() <= 0) return;
                                            if ("Y".equals(mList.get(0).getNaming_status())) {
                                                //有冠名，替换
                                                HnRoomCamptionReplaceDialog.newInstance(mList.get(0).getUser_avatar(),"",mList.get(position).getUser_avatar(),"")
                                                        .setListener(new HnRoomCamptionReplaceDialog.OnSureClickListener() {
                                                            @Override
                                                            public void sure() {
                                                                mRoomBiz.setPartyRoomCamption(mList.get(position).getUser_id(),roomId,text);
                                                            }
                                                        })
                                                        .show(getChildFragmentManager(),"replaceCamption");
                                            } else {
                                                CommDialog.newInstance(mActivity)
                                                        .setLeftText("取消")
                                                        .setRightText("确定")
                                                        .setContent(HnColorfulNicknameUtil.buildNicknameInText(
                                                                "确定设置" + mList.get(position).getUser_nickname() + "冠名身份吗？",
                                                                mList.get(position).getUser_nickname(),
                                                                mList.get(position).getUser_colorful_nickname()))
                                                        .setClickTwoListener(new CommDialog.TwoSelDialog() {
                                                            @Override
                                                            public void leftClick() { }

                                                            @Override
                                                            public void rightClick() {
                                                                mRoomBiz.setPartyRoomCamption(mList.get(position).getUser_id(),roomId,text);
                                                            }
                                                        })
                                                        .show();
                                            }
                                        }
                                    })
                                    .show(getChildFragmentManager(),"partyRoomDatePick");
                        }
                        break;
                }
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null){
            if (getDialog().getWindow() != null){
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.7)
                );
            }
        }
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

    public HnRoomCamptionDialog setOnCamptionListener(OnCamptionListener onCamptionListener) {
        this.onCamptionListener = onCamptionListener;
        return this;
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mRoomBiz.PartyRoomCamption.equals(type)){
            //冠名和用户列表
            refreshFinish();
            HnRoomCamptionModel model = (HnRoomCamptionModel) obj;
            if (model == null) return;
            if (model.getD() == null) return;
            if (model.getD().getRow() == null) return;
            if (model.getD().getRow().size() > 0){
                if (mPage == 1 || !TextUtils.isEmpty(response)) {
                    mList.clear();
                }
                mList.addAll(model.getD().getRow());
            }else {
                if (!TextUtils.isEmpty(response)) {
                    mList.clear();
                }
            }
            if (mAdapter != null){
                mAdapter.notifyDataSetChanged();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mList.size());
        }else if (mRoomBiz.PartyRoomSetCamption.equals(type)){
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mRoomBiz.PartyRoomCamption.equals(type)){
            HnToastUtils.showCenterToast(msg);
            refreshFinish();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mList.size());
        }else if (mRoomBiz.PartyRoomSetCamption.equals(type)){
            dismissAllowingStateLoss();
        }
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    public interface OnCamptionListener{
        void onSureClick();
    }

}
