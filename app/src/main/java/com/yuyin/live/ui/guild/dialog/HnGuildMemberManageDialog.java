package com.yuyin.live.ui.guild.dialog;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnGuildDetailModel;
import com.yuyin.live.R;

/**
 * 公会成员设置权限弹框
 */
public class HnGuildMemberManageDialog extends AppCompatDialogFragment {


    private BaseActivity mActivity;
    private static HnGuildMemberManageDialog dialog;
    private boolean is_admin;
    private String user_nickname;
    private HnColorfulNicknameBean user_colorful_nickname;
    private boolean isRedEnvelopeRight;
    ///是否展示管理员权限
    private String isShowAdmin;
    ///是否展示红包权限
    private String isShowRedEnvelope;

    private SuperTextView titleTv;
    private TextView removeTv;
    private ImageView mIvAdmin;
    private ImageView mIvRedPacket;
    private RelativeLayout mRlRedRight;
    private RelativeLayout mRlAdmin;



    public static HnGuildMemberManageDialog newInstance(boolean is_admin, String user_nickname,
                                                         HnColorfulNicknameBean user_colorful_nickname,
                                                         boolean isRedEnvelopeRight, String isShowAdmin,
                                                         String isShowRedEnvelope) {
        dialog = new HnGuildMemberManageDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_admin", is_admin);
        bundle.putString("user_nickname", user_nickname);
        bundle.putSerializable("user_colorful_nickname", user_colorful_nickname);
        bundle.putBoolean("isRedEnvelopeRight", isRedEnvelopeRight);
        bundle.putString("isShowAdmin",isShowAdmin);
        bundle.putString("isShowRedEnvelope", isShowRedEnvelope);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (getArguments() != null){
            is_admin = getArguments().getBoolean("is_admin");
            user_nickname = getArguments().getString("user_nickname");
            user_colorful_nickname = (HnColorfulNicknameBean) getArguments()
                    .getSerializable("user_colorful_nickname");
            isRedEnvelopeRight = getArguments().getBoolean("isRedEnvelopeRight");
            isShowAdmin =  getArguments().getString("isShowAdmin");
            isShowRedEnvelope =  getArguments().getString("isShowRedEnvelope");
        }
        View view = View.inflate(mActivity, R.layout.dialog_guild_member_manage, null);
        initView(view);
        setListener();
        updateView();
        return initDialog(view);
    }



    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }

    private void initView(View view){
        titleTv = view.findViewById(R.id.mTvDialogTitle);
        removeTv = view.findViewById(R.id.mTvRemove);
        mIvAdmin = view.findViewById(R.id.mIvAdmin);
        mIvRedPacket = view.findViewById(R.id.mIvRedPacket);
        mRlRedRight = view.findViewById(R.id.mRlRedRight);
        mRlAdmin = view.findViewById(R.id.mRlAdmin);
    }

    ///更新view
    private void updateView(){
        if(titleTv != null){
            HnColorfulNicknameUtil.setNickname(titleTv, user_nickname, user_colorful_nickname);
        }

        if(mRlRedRight != null){
            if("Y".equalsIgnoreCase(isShowRedEnvelope)){
                mRlRedRight.setVisibility(View.VISIBLE);
            }else{
                mRlRedRight.setVisibility(View.GONE);
            }
        }

        if(mRlAdmin != null){
            if("Y".equalsIgnoreCase(isShowAdmin)){
                mRlAdmin.setVisibility(View.VISIBLE);
            }else{
                mRlAdmin.setVisibility(View.GONE);
            }
        }

        if(mIvAdmin != null){
            if(is_admin){
                mIvAdmin.setImageResource(R.drawable.icon_guild_toggle_selected);
            }else{
                mIvAdmin.setImageResource(R.drawable.icon_guild_toggle_unchecked);
            }
        }
        if(mIvRedPacket != null){
            if(isRedEnvelopeRight){
                mIvRedPacket.setImageResource(R.drawable.icon_guild_toggle_selected);
            }else{
                mIvRedPacket.setImageResource(R.drawable.icon_guild_toggle_unchecked);
            }
        }


    }
    private void setListener(){
        removeTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(listener != null){
                    listener.removeClick();
                }
            }
        });

        mIvAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(listener != null){
                    listener.setAdminOrCancel();
                }
            }
        });

        mIvRedPacket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(listener != null){
                    listener.setRedEnvelopeOrCancel();
                }
            }
        });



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

    public void updateData(HnGuildDetailModel.DBean.OrganizationUserListBean bean){
        is_admin = bean.isAdmin();
        isRedEnvelopeRight = bean.isRedEnvelopeRight();
        updateView();
    }


    public interface OnClickListener {
        void removeClick();
        void setAdminOrCancel();
        void setRedEnvelopeOrCancel();
    }

    private HnGuildMemberManageDialog.OnClickListener listener;

    public HnGuildMemberManageDialog setOnClickListener(HnGuildMemberManageDialog.OnClickListener listener) {
        this.listener = listener;
        return this;
    }

}
