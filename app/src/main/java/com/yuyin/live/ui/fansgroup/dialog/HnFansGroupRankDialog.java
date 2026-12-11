package com.yuyin.live.ui.fansgroup.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnFansGroupRankModel;
import com.reslibrarytwo.model.HnFansGroupStateModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnFansGroupBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.fansgroup.adapter.HnFansGroupRoomRankAdapter;


/**
 * 粉丝团排行榜
 */
public class HnFansGroupRankDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static HnFansGroupRankDialog sDialog;
    private BaseActivity mActivity;
    private HnFansGroupBiz mFansBiz;
    private String to_user_id;
    private int mPage = 1;

    private TextView tvMyName;
    private TextView tvMyRank;
    private TextView tvMyHeart;
    private TextView tvJoinFansGroup;
    private TextView tvHideFansGroup;
    private TextView tvFansName;
    private TextView tvFansLevel;
    private TextView tvEyes;
    private PtrClassicFrameLayout mRefresh;
    private RecyclerView rvFansRank;
    private FrescoImageView ivHeader;
    private RelativeLayout rlFans;
    private RelativeLayout rlBottom;
    private boolean meIsHost;

    private HnFansGroupRoomRankAdapter mAdapter;

    public static HnFansGroupRankDialog newInstance(String to_user_id,boolean meIsHost) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnFansGroupRankDialog();
        }
        args.putString("to_user_id",to_user_id);
        args.putBoolean("meIsHost",meIsHost);
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mFansBiz = new HnFansGroupBiz(mActivity);
        mFansBiz.setListener(this);
        if (getArguments() != null){
            to_user_id = getArguments().getString("to_user_id");
            meIsHost = getArguments().getBoolean("meIsHost",false);
        }
        View view = View.inflate(mActivity, R.layout.dialog_fans_group_rank, null);
        initView(view);
        initRefresh();
        initRankRv();
        view.findViewById(R.id.ivBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });

        if (tvEyes != null){
            ExtKt.onClick(tvEyes,1000,textView -> {
                if (mFansBiz != null){
                    mFansBiz.openOrCloseFansGroup(to_user_id);
                }
                return null;
            });
        }
        FrescoExtKt.setControllerDefUrlNoPlace(ivHeader, HnUserControl.getInstance().getUserAvatar());
        tvMyName.setText(HnUserControl.getInstance().getUserName());
        getData();
        return initDialog(view);
    }

    private void initRankRv() {
        if (rvFansRank != null && mActivity != null){
            mAdapter = new HnFansGroupRoomRankAdapter();
            mAdapter.setEmptyView(LayoutInflater.from(mActivity).inflate(R.layout.common_empty_layout, null));
            mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
            mAdapter.getLoadMoreModule().setPreLoadNumber(6);
            mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
                @Override
                public void onLoadMore() {
                    mPage += 1;
                    getData();
                }
            });
            mAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                    if (mActivity == null || mAdapter == null || position >= mAdapter.getData().size()) return;
                    if (!meIsHost){
                        HnUserHomeActivity.luncher(mActivity,mAdapter.getData().get(position).getUser_id());
                    }
                }
            });
            rvFansRank.setLayoutManager(new HnLinearLayoutManager(mActivity));
            rvFansRank.setAdapter(mAdapter);
        }
    }

    private void initRefresh() {
        if (mRefresh != null){
            mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
            mRefresh.setPtrHandler(new PtrDefaultHandler() {
                @Override
                public void onRefreshBegin(PtrFrameLayout frame) {
                    mPage = 1;
                    getData();
                }
            });
        }
    }

    private void initView(View view) {
        tvJoinFansGroup = view.findViewById(R.id.tvJoinFansGroup);
        tvMyName = view.findViewById(R.id.tvMyName);
        tvMyRank = view.findViewById(R.id.tvMyRank);
        tvHideFansGroup = view.findViewById(R.id.tvHideFansGroup);
        mRefresh = view.findViewById(R.id.mRefresh);
        rvFansRank = view.findViewById(R.id.rvFansRank);
        ivHeader = view.findViewById(R.id.ivHeader);
        tvMyHeart = view.findViewById(R.id.tvMyHeart);
        rlFans = view.findViewById(R.id.rlFans);
        tvFansName = view.findViewById(R.id.tvFansName);
        tvFansLevel = view.findViewById(R.id.tvFansLevel);
        rlBottom = view.findViewById(R.id.rlBottom);
        tvEyes = view.findViewById(R.id.tvEyes);
        if (mActivity != null){
            tvFansLevel.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
        }
        if (rlBottom != null){
            ExtKt.visible(rlBottom,!meIsHost);
        }
    }

    private void getData(){
        mFansBiz.getFansGroupRankList(to_user_id,HnFansGroupBiz.FANS_GROUP_RANK_ALL,mPage);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = HnUtils.dip2px(mActivity,445.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "rankFansGroupDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        if (mFansBiz.FansGroupRank.equals(type)){
            if (mRefresh != null){
                mRefresh.refreshComplete();
            }
            HnFansGroupRankModel model = (HnFansGroupRankModel) obj;
            if (model == null || model.getD() == null) return;
            if (mRefresh != null && tvHideFansGroup != null){
                if ("Y".equals(model.getD().getFans_group_show())){
                    //粉丝团榜单的状态：Y=榜单显示，N=榜单隐藏
                    mRefresh.setVisibility(View.VISIBLE);
                    tvHideFansGroup.setVisibility(View.GONE);
                    if (mAdapter != null){
                        if (mPage == 1){
                            mAdapter.setList(model.getD().getList());
                        }else {
                            mAdapter.addData(model.getD().getList());
                        }
                        HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
                    }
                }else {
                    mRefresh.setVisibility(View.GONE);
                    tvHideFansGroup.setVisibility(View.VISIBLE);
                }
            }
            if (tvMyRank != null && tvJoinFansGroup != null && tvMyHeart != null && tvMyName != null && rlFans != null && tvFansName != null){
                if ("Y".equals(model.getD().getMy_exists_flg())){
                    //自己在粉丝团内
                    tvMyRank.setText(model.getD().getMy_rank());
                    tvJoinFansGroup.setVisibility(View.GONE);
                    tvMyHeart.setVisibility(View.VISIBLE);
                    tvMyHeart.setText(model.getD().getMy_value());
                    rlFans.setVisibility(View.VISIBLE);
                    HnLevelUtil.setFansGroupBg(rlFans,tvFansLevel,Integer.parseInt(model.getD().getMy_level()));
                    tvFansName.setText(model.getD().getGroup_name());
                    tvFansLevel.setText(model.getD().getMy_level());
                    if (tvEyes != null && tvMyName != null){
                        ExtKt.visible(tvEyes,true);
                        if ("Y".equals(model.getD().getMy_show())){
                            tvMyName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_fans_group_eye_open,0);
                            tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_open,0,0,0);
                        }else {
                            tvMyName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_fans_group_eye_close,0);
                            tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_close,0,0,0);
                        }
                    }
                }else {
                    ExtKt.visible(tvEyes,false);
                    tvMyRank.setText(" - ");
                    tvJoinFansGroup.setVisibility(View.VISIBLE);
                    tvMyHeart.setVisibility(View.GONE);
                    tvMyName.setCompoundDrawablesWithIntrinsicBounds(0,0,0,0);
                    rlFans.setVisibility(View.GONE);
                    ExtKt.onClick(tvJoinFansGroup,1000,textView -> {
                        dismissAllowingStateLoss();
                        return null;
                    });
                }
            }
        }else if (mFansBiz.FansGroupRankHide.equals(type)){
            HnFansGroupStateModel model = (HnFansGroupStateModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            if (tvEyes != null && tvMyName != null){
                if ("Y".equals(model.getD().getFlg())){
                    tvMyName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_fans_group_eye_open,0);
                    tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_open,0,0,0);
                }else {
                    tvMyName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_fans_group_eye_close,0);
                    tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_close,0,0,0);
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        if (mFansBiz.FansGroupRank.equals(type)){
            if (tvEyes != null){
                ExtKt.visible(tvEyes,false);
            }
        }
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        mPage = 1;
    }
}
