package com.yuyin.live.live.dialog.pk;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.view.viewpager.HnNoScrollViewPager;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.live.fragment.pk.HnLiveReceivePkFragment;
import com.yuyin.live.live.fragment.pk.HnLiveSendPkFragment;
import com.yuyin.live.room.dialog.pk.HnRoomPkRuleDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 发起pk
 */
public class HnLiveRoomPkDialog extends AppCompatDialogFragment implements DialogInterface.OnKeyListener {
    private BaseActivity mActivity;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();

    @BindView(R.id.mViewPager)
    HnNoScrollViewPager mViewPager;
    @BindView(R.id.llSendPk)
    LinearLayout llSendPk;
    @BindView(R.id.tvReceivePk)
    TextView tvReceivePk;
    @BindView(R.id.tvSendPk)
    TextView tvSendPk;
    @BindView(R.id.rlPkDialogTop)
    RelativeLayout rlPkDialogTop;
    @BindView(R.id.llPkRule)
    ImageView llPkRule;
    @BindView(R.id.ivReceivePk)
    ImageView ivReceivePk;
    @BindView(R.id.ivSendPk)
    ImageView ivSendPk;
    @BindView(R.id.llReceivePk)
    LinearLayout llReceivePk;

    private String mRoomId = "";

    public static HnLiveRoomPkDialog newInstance(boolean isInvite, String mRoomId) {
        HnLiveRoomPkDialog fragment = new HnLiveRoomPkDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isInvite", isInvite);
        bundle.putString("mRoomId", mRoomId);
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

        View rootView = View.inflate(mActivity, R.layout.dialog_room_pk, null);
        ButterKnife.bind(this, rootView);
        if (getArguments() != null) {
            mRoomId = getArguments().getString("mRoomId");
        }

        initUI();
        initListener();

        if (getArguments() != null && getArguments().getBoolean("isInvite", false)) {
            if (llReceivePk != null) {
                llReceivePk.performClick();
            }
        }
        return rootView;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

    }



    @Override
    public void onPause() {
        super.onPause();
        if (llPkRule != null)
            ExtKt.visible(llPkRule, false);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (llPkRule != null)
            ExtKt.visible(llPkRule, true);
    }

    private Dialog initDialog() {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        if (getView() != null) {
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void initListener() {
        if (llSendPk != null) {
            ExtKt.onClick(llSendPk, 800, new Function1<LinearLayout, Unit>() {
                @Override
                public Unit invoke(LinearLayout linearLayout) {
                    onSendPkSelect();
                    return null;
                }
            });
        }
        if (llReceivePk != null) {
            ExtKt.onClick(llReceivePk, 800, new Function1<LinearLayout, Unit>() {
                @Override
                public Unit invoke(LinearLayout textView) {
                    onReceivePkSelect();
                    return null;
                }
            });
        }
        if (rlPkDialogTop != null) {
            ExtKt.onClick(rlPkDialogTop, 1000, new Function1<RelativeLayout, Unit>() {
                @Override
                public Unit invoke(RelativeLayout relativeLayout) {
                    dismissAllowingStateLoss();
                    return null;
                }
            });
        }
        if (llPkRule != null) {
            ExtKt.onClick(llPkRule, 800, new Function1<ImageView, Unit>() {
                @Override
                public Unit invoke(ImageView linearLayout) {
                    if (TextUtils.isEmpty(HnLiveSendPkFragment.Rule)) {
                        return null;
                    }
                    HnRoomPkRuleDialog.newInstance(HnLiveSendPkFragment.Rule)
                            .show(getChildFragmentManager(), "roomPkDialogRule");
                    return null;
                }
            });
        }
    }

    private void onSendPkSelect() {
        if (mActivity != null) {
            mViewPager.setCurrentItem(0);
            llSendPk.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.bg_room_pk_dialog_tab_select));
            llReceivePk.setBackground(null);
            tvSendPk.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            tvReceivePk.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black));
            ExtKt.visible(ivSendPk, true);
            ExtKt.visible(ivReceivePk, false);
        }
    }

    private void onReceivePkSelect() {
        if (mActivity != null) {
            mViewPager.setCurrentItem(1);
            llReceivePk.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.bg_room_pk_dialog_tab_select));
            llSendPk.setBackground(null);
            tvReceivePk.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
            tvSendPk.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black));
            ExtKt.visible(ivReceivePk, true);
            ExtKt.visible(ivSendPk, false);
        }
    }

    //设置宽高坐标
    private void initUI() {
        int height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.38);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rlPkDialogTop.getLayoutParams();
        layoutParams.width = RelativeLayout.LayoutParams.MATCH_PARENT;
        layoutParams.height = height;
        rlPkDialogTop.setLayoutParams(layoutParams);

        if (mActivity != null) {
            height = height + ExtKt.getStatusBarHeight(mActivity);
        }
        mFragments.add(HnLiveSendPkFragment.getInstance(mRoomId, height));
        mFragments.add(HnLiveReceivePkFragment.getInstance(mRoomId));
        mViewPager.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) {
            @Override
            public Fragment getItem(int i) {
                return mFragments.get(i);
            }

            @Override
            public int getCount() {
                return mFragments.size();
            }
        });
        mViewPager.setOffscreenPageLimit(mFragments.size());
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

    public HnLiveRoomPkDialog setOnClickListener(OnClickListener listener) {
        this.listener = listener;
        return this;
    }


    public interface OnClickListener {
        void itemClick();
    }
}

