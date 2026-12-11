package com.yuyin.live.room.dialog.pk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomPkBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.model.pk.HnRoomPkModel;
import com.yuyin.live.room.adapter.pk.HnRoomPkSearchAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 发起pk
 */
@SuppressLint("NewApi")
public class HnRoomPkSearchDialog extends DialogFragment implements DialogInterface.OnKeyListener {

    private BaseActivity mActivity;

    @BindView(R.id.mEtSearch)
    HnEditText mEtSearch;
    @BindView(R.id.ivBack)
    ImageView ivBack;
    @BindView(R.id.rlPkDialogTop)
    RelativeLayout rlPkDialogTop;

    @BindView(R.id.recyclerview)
    RecyclerView rvSendPkList;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnRoomPkSearchAdapter mAdapter;
    private List<HnRoomPkModel.DBean.ListBean> mData = new ArrayList<>();
    private View mEmptyLayout;
    private HnRoomPkBiz mPkBiz;
    private String mRoomId = "";

    public static HnRoomPkSearchDialog newInstance(String mRoomId) {
        HnRoomPkSearchDialog fragment = new HnRoomPkSearchDialog();
        Bundle bundle = new Bundle();
        bundle.putString("mRoomId",mRoomId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return initDialog();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            mRoomId = getArguments().getString("mRoomId");
        }
        View rootView = View.inflate(mActivity, R.layout.dialog_room_pk_search, null);
        ButterKnife.bind(this, rootView);
        initUI();
        initListener();
        loadHistoryData();
        return rootView;
    }

    private void loadHistoryData() {
        if (mPkBiz == null){
            mPkBiz = new HnRoomPkBiz();
        }
        mPkBiz.getHistoryPkList(mRoomId, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()){
                    return;
                }
                refreshFinish();
                setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
                HnRoomPkModel model = (HnRoomPkModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    return;
                }
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
            }
            @Override
            public void requestFail(String type, int code, String msg) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()){
                    return;
                }
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showCenterToast(msg);
                }
            }
        });
    }

    private Dialog initDialog(){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        if (getView() != null){
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.PXBottomDialog);
        return dialog;
    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    private void initListener() {
        if (rlPkDialogTop != null){
            rlPkDialogTop.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissAllowingStateLoss();

                }
            });
        }
        if (ivBack != null){
            ExtKt.onClick(ivBack, 1000, new Function1<ImageView, Unit>() {
                @Override
                public Unit invoke(ImageView imageView) {
                    dismissAllowingStateLoss();
                    return null;
                }
            });
        }
        mEtSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                HnSystemUtils.hideSoftInput(mEtSearch);
                String mSearchKey = mEtSearch.getText().toString().trim();
                searchPkRoomList(mSearchKey);
                return true;
            }
            return false;
        });
    }

    private void searchPkRoomList(String mSearchKey) {
        if (mPkBiz == null){
            mPkBiz = new HnRoomPkBiz();
        }
        mPkBiz.getSearchPkList(mRoomId, mSearchKey, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()){
                    return;
                }
                refreshFinish();
                setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
                HnRoomPkModel model = (HnRoomPkModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    return;
                }
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
            }
            @Override
            public void requestFail(String type, int code, String msg) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()){
                    return;
                }
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showCenterToast(msg);
                }
            }
        });
    }

    //设置宽高坐标
    private void initUI() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rlPkDialogTop.getLayoutParams();
        layoutParams.width = RelativeLayout.LayoutParams.MATCH_PARENT;
        layoutParams.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.5);
        rlPkDialogTop.setLayoutParams(layoutParams);
        initRefresh();
        initRv();
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) rvSendPkList.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void sendPkInvite(int position, HnRoomPkModel.DBean.ListBean listBean){
        if (listBean == null) return;
        if (mPkBiz == null){
            mPkBiz = new HnRoomPkBiz();
        }
        mPkBiz.sendPkInvite(mRoomId, listBean.getRoom_id(), HnRoomPkBiz.PK_INVITE_CATEGORY_SELECT, new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                try {
                    listBean.setIn_invite_flg("Y");
                    if (mAdapter != null){
                        mAdapter.notifyItemChanged(position);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            @Override
            public void requestFail(String type, int code, String msg) {
                if (mPkBiz == null || mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showCenterToast(msg);
                }
            }
        });
    }

    private void initRv() {
        mAdapter = new HnRoomPkSearchAdapter(mData);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                switch (view.getId()){
                    case R.id.tvInvite:
                        sendPkInvite(position,mAdapter.getData().get(position));
                        break;
                }
            }
        });
        rvSendPkList.setLayoutManager(new LinearLayoutManager(mActivity));
        rvSendPkList.setHasFixedSize(true);
        rvSendPkList.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.setEmptyView(mEmptyLayout);
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    public void setLoadViewState(int state, HnLoadingLayout mHnLoadingLayout) {
        if (mHnLoadingLayout == null) return;
        if (state != mHnLoadingLayout.getStatus()) {
            mHnLoadingLayout.setStatus(state);
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setGravity(Gravity.BOTTOM);
                int width = ViewGroup.LayoutParams.MATCH_PARENT;
                int height = ViewGroup.LayoutParams.MATCH_PARENT;
                window.setLayout(width, height);
            }
        }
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

    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK) {
            return true;
        }
        return false;
    }

    private OnClickListener listener;

    public HnRoomPkSearchDialog setOnClickListener(OnClickListener listener) {
        this.listener = listener;
        return this;
    }


    public interface OnClickListener {
        void itemClick();
    }
}

