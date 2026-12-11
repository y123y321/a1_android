package com.yuyin.live.room.dialog.team;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：修改房间标签 你好
 * Version:  1.0.0
 */
public class HnRoomTeamWinDialog extends AppCompatDialogFragment {

    private static HnRoomTeamWinDialog sDialog;
    @BindView(R.id.mIvImgOne)
    FrescoImageView mIvImgOne;
    @BindView(R.id.mTvNameOne)
    TextView mTvNameOne;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRlOne)
    RelativeLayout mRlOne;


    private List<HnRoomImMsgEntity.DataBean.SuccessTeamBean> mData = new ArrayList<>();
    private HnRoomImMsgEntity.DataBean.SuccessTeamBean mBeanOne;
    private String mWinTeam;
    private BaseActivity mActivity;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }

    public static HnRoomTeamWinDialog newInstance(List<HnRoomImMsgEntity.DataBean.SuccessTeamBean> data, String winTeam) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnRoomTeamWinDialog();
        args.putSerializable("data", (Serializable) data);
        args.putString("winTeam", winTeam);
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
        List<HnRoomImMsgEntity.DataBean.SuccessTeamBean> teamBeans = (List<HnRoomImMsgEntity.DataBean.SuccessTeamBean>) getArguments().getSerializable("data");
        mWinTeam = getArguments().getString("winTeam");
        View view = View.inflate(mActivity, R.layout.dialog_room_team_win, null);
        mUnbinder=ButterKnife.bind(this, view);
        if (teamBeans == null || teamBeans.size() < 1) {
            mRlOne.setVisibility(View.INVISIBLE);
            mRecycler.setVisibility(View.GONE);
        }
        if (teamBeans.size() > 0) {
            mBeanOne = teamBeans.get(0);
            mRlOne.setVisibility(View.VISIBLE);
            if ("0".equals(mBeanOne.getUser_id())) {
                mTvNameOne.setText(mBeanOne.getRoom_seat_number() + "号麦位");
            } else {
                mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mBeanOne.getUser_nickname(), mBeanOne.getUser_colorful_nickname()));
            }

            FrescoExtKt.setControllerDefUrl(mIvImgOne, mBeanOne.getUser_avatar());
        }
        if (teamBeans.size() > 1) {
            teamBeans.remove(0);
            mData.addAll(teamBeans);
            mRecycler.setVisibility(View.VISIBLE);
            mRecycler.setLayoutManager(new GridLayoutManager(getActivity(), 3));
            mRecycler.setHasFixedSize(true);
            mRecycler.setAdapter(new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mData.size()) {
                        return;
                    }
                    FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), mData.get(position).getUser_avatar());
                    if ("0".equals(mData.get(position).getUser_id())) {
                        holder.setTextViewText(R.id.mTvName, mData.get(position).getRoom_seat_number() + "号麦位");
                    } else {
                        holder.setTextViewText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(mData.get(position).getUser_nickname(), mData.get(position).getUser_colorful_nickname()));
                    }
                    if ("red".equals(mWinTeam)) {
                        holder.getView(R.id.mRlHead).setBackgroundResource(R.drawable.shape_teamred_round);
                    } else {
                        holder.getView(R.id.mRlHead).setBackgroundResource(R.drawable.shape_teamblue_round);
                    }
                    holder.getView(R.id.mIvImg).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if ("0".equals(mData.get(position).getUser_id())) return;
                            HnUserHomeActivity.luncher(getActivity(), mData.get(position).getUser_id());
                        }
                    });
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_room_team_win_head;
                }

                @Override
                public int getItemCount() {
                    return 3;
                }
            });

        }


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();

        sDialog = null;
    }

    public void  showDialog(FragmentManager manager, String tag){
        if(isAdded()){
            dialogDismiss();
        }
        show(manager,tag);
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


    @OnClick({R.id.mIvClose, R.id.mIvImgOne})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mIvImgOne:
                if (mBeanOne != null) {
                    if ("0".equals(mBeanOne.getUser_id())) return;
                    HnUserHomeActivity.luncher(getActivity(), mBeanOne.getUser_id());
                }
                break;
        }
    }
}
