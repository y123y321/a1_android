package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnSkillTabModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.activity.HnSkillShareActivity;
import com.yuyin.live.ui.skill.activity.HnSkillUserFilterActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：充值选择
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnHomeSkillDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    @BindView(R.id.mRecyclerHead)
    RecyclerView mRecyclerHead;
    @BindView(R.id.mRecyclerSkill)
    RecyclerView mRecyclerSkill;
    private BaseActivity mActivity;
    private static HnHomeSkillDialog dialog;
    private HnSkillBiz mSkillBiz;
    Unbinder mUnbinder;
    private List<HnSkillTabModel.DBean.ListBean> mSkillData = new ArrayList<>();
    private List<String> mHeadData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter, mHeadAdapter;
    private String mRoomId = "0";

    private String random = "";

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnHomeSkillDialog newInstance(String mSkillHead) {
        dialog = new HnHomeSkillDialog();
        Bundle bundle=new Bundle();
        bundle.putString("mSkillHead",mSkillHead);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public void onResume() {
        super.onResume();
//        random = HnTracking.INSTANCE.getRandomStr(random);
//        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_GAME(),random);
    }

    @Override
    public void onPause() {
        super.onPause();
//        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_DISCOVERY_GAME(),random);
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_home_skill, null);
        mUnbinder = ButterKnife.bind(this, view);
        String mSkillHead=getArguments().getString("mSkillHead");
        if(!TextUtils.isEmpty(mSkillHead)){
            mHeadData.clear();
            mHeadData.addAll(Arrays.asList(mSkillHead.split(",")));
        }

        initAdapter();

        mSkillBiz.getSkillCate();
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mSkillData.size()) {
                    FrescoExtKt.setControllerDefRes(holder.getView(R.id.mIvCate), R.drawable.icon_skill_all);
                    holder.setTextViewText(R.id.mTvCateName, "更多");
                } else {
                    FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvCate), mSkillData.get(position).getSkill_icon());
                    holder.setTextViewText(R.id.mTvCateName, mSkillData.get(position).getSkill_name());
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_share_cate;
            }

            @Override
            public int getItemCount() {
                return mSkillData.size() + 1;
            }
        };
        mRecyclerSkill.setLayoutManager(new GridLayoutManager(mActivity, 4));
        mRecyclerSkill.setHasFixedSize(true);
        mRecyclerSkill.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mSkillData.size()||position<0) {
                    mActivity.openActivity(HnSkillShareActivity.class);
                } else {
                    HnSkillUserFilterActivity.luncher(mActivity,
                            mSkillData.get(position).getSkill_id(), mSkillData.get(position).getSkill_name());
                }
                dismiss();
            }
        });


        mHeadAdapter=new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if(position>=mHeadData.size())return;
                FrescoExtKt.setControllerDefStatic(holder.getView(R.id.mIvImg),mHeadData.get(position));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_home_skill_dialog_head;
            }

            @Override
            public int getItemCount() {
                if(mHeadData.size()>3)return 3;
                return mHeadData.size();
            }
        };
        mRecyclerHead.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL,false));
        mRecyclerHead.setAdapter(mHeadAdapter);
        mRecyclerHead.setHasFixedSize(true);

        mHeadAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                toOrderRoom();
            }
        });
    }
    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "homeSkill");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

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

    @OnClick(R.id.mLlGoRoom)
    public void onViewClicked() {
        if (!showCanClickTouch()) return;
        uploadTrack();
        toOrderRoom();
    }

    private void uploadTrack() {
        String random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_GAME_QUICH_ORDER(),random);
    }

    private void toOrderRoom(){
        if (TextUtils.isEmpty(mRoomId) || "0".equals(mRoomId)) return;
        HnRoomEnterActivity.luncher(mActivity, mRoomId, false, "0", null);
        dismiss();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
      if (mActivity==null| mSkillBiz == null) return;
        if (mSkillBiz.SkillCate.equals(type)) {
            HnSkillTabModel model = (HnSkillTabModel) obj;
            if (model.getD().getList() != null && model.getD().getList().size() > 0) {
                mSkillData.clear();
                mSkillData.addAll(model.getD().getList());
            }
            mRoomId = model.getD().getFast_order_room_id();
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity==null|| mSkillBiz == null) return;
        if (mSkillBiz.SkillCate.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
    }
}
