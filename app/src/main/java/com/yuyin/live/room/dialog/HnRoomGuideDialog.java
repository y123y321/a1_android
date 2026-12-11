package com.yuyin.live.room.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;

import butterknife.BindView;
import butterknife.ButterKnife;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 首次开播引导
 */
@SuppressLint("NewApi")
public class HnRoomGuideDialog extends DialogFragment implements DialogInterface.OnKeyListener {

    private BaseActivity mActivity;

    @BindView(R.id.rlGuide2Start)
    RelativeLayout rlGuide2Start;
    @BindView(R.id.viewBottomGuide)
    View viewBottomGuide;
    @BindView(R.id.ivGuide2)
    ImageView ivGuide2;
    @BindView(R.id.rlGuideRoot)
    RelativeLayout rlGuideRoot;

    public static HnRoomGuideDialog newInstance(int[] location, int height, int width) {
        HnRoomGuideDialog fragment = new HnRoomGuideDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("height",height);
        bundle.putInt("width",width);
        bundle.putIntArray("location",location);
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
        View rootView = View.inflate(mActivity, R.layout.guide_room, null);
        ButterKnife.bind(this, rootView);
        if (rlGuideRoot != null){
            ExtKt.onClick(rlGuideRoot, 1000, new Function1<RelativeLayout, Unit>() {
                @Override
                public Unit invoke(RelativeLayout relativeLayout) {
                    HnPrefUtils.setBoolean(HnConstants.GuideSetting.Guide_Room_Pk, true);
                    dismissAllowingStateLoss();
                    return null;
                }
            });
        }
        initUI();
        Dialog dialog = new Dialog(mActivity, R.style.PXTransDialog);
        dialog.setContentView(rootView);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setOnKeyListener(this);
        return dialog;
    }

    //设置宽高坐标
    private void initUI() {
        if (getArguments() != null && mActivity != null){
            int height = getArguments().getInt("height");
            int width = getArguments().getInt("width");
            int[] location = getArguments().getIntArray("location");
            if (location != null){
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) rlGuide2Start.getLayoutParams();
                layoutParams.width = location[0];
                layoutParams.height = height;
                rlGuide2Start.setLayoutParams(layoutParams);

                LinearLayout.LayoutParams layoutParams1 = (LinearLayout.LayoutParams) viewBottomGuide.getLayoutParams();
                layoutParams1.height = height;
                layoutParams1.width = width;
                viewBottomGuide.setLayoutParams(layoutParams1);

                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ivGuide2.getLayoutParams();
                layoutParams2.leftMargin = location[0] - HnUtils.dip2px(mActivity,6.0f);
                ivGuide2.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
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
            super.show(manager, "homeGuide");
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

    public HnRoomGuideDialog setOnClickListener(OnClickListener listener) {
        this.listener = listener;
        return this;
    }


    public interface OnClickListener {
        void itemClick();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if(listener!=null){
            listener.itemClick();
        }
    }
}

