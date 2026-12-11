package com.yuyin.live.ui.guild.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.R;
import com.yuyin.live.live.bean.HnGuideModel;

import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 首次开播引导
 */
@SuppressLint("NewApi")
public class HnGuideHomeMainDialog extends DialogFragment implements DialogInterface.OnKeyListener {

    @BindView(R.id.rlGuideRoot)
    RelativeLayout rlGuideRoot;

    //第一步
    @BindView(R.id.llStep1)
    LinearLayout llStep1;
    @BindView(R.id.rlGuide1)
    RelativeLayout rlGuide1;
    @BindView(R.id.ivGuide1)
    ImageView ivGuide1;
    @BindView(R.id.rlStep1Top)
    RelativeLayout rlStep1Top;
    @BindView(R.id.llStep1Content)
    LinearLayout llStep1Content;


    //第二步
    @BindView(R.id.llStep2)
    LinearLayout llStep2;
    @BindView(R.id.vTop2)
    View vTop2;
    @BindView(R.id.ivGuide2)
    ImageView ivGuide2;
    @BindView(R.id.rlGuide2Start)
    RelativeLayout rlGuide2Start;
    @BindView(R.id.rlStep2Top)
    RelativeLayout rlStep2Top;

    private BaseActivity mActivity;

    public static HnGuideHomeMainDialog newInstance() {
        HnGuideHomeMainDialog fragment = new HnGuideHomeMainDialog();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View rootView = View.inflate(mActivity, R.layout.dialog_guide_home_main, null);
        ButterKnife.bind(this, rootView);
        rlGuideRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (llStep1.getVisibility() == View.VISIBLE){
                    llStep1.setVisibility(View.GONE);
                    llStep2.setVisibility(View.VISIBLE);
                    return;
                }
                if (llStep2.getVisibility() == View.VISIBLE){
                    Hawk.put(HnConstants.Setting.LIVE_ROOM_FIRST_LIVE,false);
                    dismissAllowingStateLoss();
                }
            }
        });
        if (llStep1 != null){
            llStep1.setVisibility(View.VISIBLE);
        }
        if (llStep2 != null){
            llStep2.setVisibility(View.GONE);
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
        if (Hawk.contains(HnConstants.GuideSetting.Guide_Live_Room_Location)){
            Map<Integer, HnGuideModel> map = Hawk.get(HnConstants.GuideSetting.Guide_Live_Room_Location);
            if (map == null || map.size() <= 1) {
                dismissAllowingStateLoss();
            }
            HnGuideModel model1 = map.get(HnGuideModel.GUIDE_1);
            HnGuideModel model2 = map.get(HnGuideModel.GUIDE_2);

            if (model1 != null){
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) rlStep1Top.getLayoutParams();
                layoutParams.height = model1.getPosition()[1] - HnUiUtils.getStatusBarHeight(mActivity);
                rlStep1Top.setLayoutParams(layoutParams);

                LinearLayout.LayoutParams layoutParam2 = (LinearLayout.LayoutParams) llStep1Content.getLayoutParams();
                if (model1.getHeight() > 100){
                    layoutParam2.height = model1.getHeight() / 2;
                }else {
                    layoutParam2.height = model1.getHeight();
                }
                llStep1Content.setLayoutParams(layoutParam2);

                LinearLayout.LayoutParams layoutParam3 = (LinearLayout.LayoutParams) rlGuide1.getLayoutParams();
                layoutParam3.width = (int) (model1.getWidth() / 4 - HnUtils.dp2px(getResources(),4.0f));
                rlGuide1.setLayoutParams(layoutParam3);

                LinearLayout.LayoutParams layoutParam4 = (LinearLayout.LayoutParams) ivGuide1.getLayoutParams();
                layoutParam4.leftMargin = (int) (model1.getWidth() / 8 - HnUtils.dp2px(getResources(),4.0f));
                ivGuide1.setLayoutParams(layoutParam4);
            }

            if (model2 != null){
                LinearLayout.LayoutParams paramsStart = (LinearLayout.LayoutParams) rlGuide2Start.getLayoutParams();
                paramsStart.width = model2.getPosition()[0];
                paramsStart.height = LinearLayout.LayoutParams.MATCH_PARENT;
                rlGuide2Start.setLayoutParams(paramsStart);

                LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) vTop2.getLayoutParams();
                params1.width = model2.getWidth();
                params1.height = model2.getHeight();
                vTop2.setLayoutParams(params1);

                RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) ivGuide2.getLayoutParams();
                params2.leftMargin = model2.getPosition()[0] + model2.getWidth() / 2;
                ivGuide2.setLayoutParams(params2);

                LinearLayout.LayoutParams params3 = (LinearLayout.LayoutParams) rlStep2Top.getLayoutParams();
                params3.height = model2.getPosition()[1] - HnUiUtils.getStatusBarHeight(mActivity);
                rlStep2Top.setLayoutParams(params3);
            }
            Hawk.delete(HnConstants.GuideSetting.Guide_Live_Room_Location);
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

    public HnGuideHomeMainDialog setOnClickListener(OnClickListener listener) {
        this.listener = listener;
        return this;
    }


    public interface OnClickListener {
        void itemClick();
    }
}

