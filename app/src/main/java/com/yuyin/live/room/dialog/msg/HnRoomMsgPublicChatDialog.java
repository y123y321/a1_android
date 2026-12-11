package com.yuyin.live.room.dialog.msg;

import android.graphics.Typeface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.rance.chatui.util.PathUtil;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnMostRichBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.chat.fragment.HnHotChatFragment;
import com.yuyin.live.ui.chat.fragment.HnRichFragment;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 类描述：用户上麦队列  当前排名
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.
 */

public class HnRoomMsgPublicChatDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private String mRoomId;
    private boolean canLookUserHome=true;
    private int position = 0;

    private SlidingTabLayout mSlidTab;

    private View viewTop;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private HnHotChatFragment hnHotChatFragment;
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private HnHomeBiz mHomeBiz;
    private HnMostRichBiz mBiz;

    public static HnRoomMsgPublicChatDialog newInstance(String roomId,boolean canLookUserHome,int position) {
        HnRoomMsgPublicChatDialog dialog = new HnRoomMsgPublicChatDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putBoolean("canLookUserHome",canLookUserHome);
        bundle.putInt("position",position);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.PXBottomDialog);
        PathUtil.getInstance().initDirs("image", "image", mActivity);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        getDialog().setCanceledOnTouchOutside(true);
        mRoomId=getArguments().getString("roomId");
        canLookUserHome=getArguments().getBoolean("canLookUserHome",true);
        position = getArguments().getInt("position");

        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mBiz = new HnMostRichBiz();

        View view = View.inflate(mActivity, R.layout.dialog_room_msg_public_chat, null);
        viewTop = view.findViewById(R.id.viewTop);

        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewTop.getLayoutParams();
        layoutParams.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.2);
        viewTop.setLayoutParams(layoutParams);


//        getChildFragmentManager().beginTransaction().replace(R.id.mFrame, HnChatPublicFragment.getInstance(mRoomId,true)).commitAllowingStateLoss();
        ExtKt.onClick(view.findViewById(R.id.ivBack), 1000, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                dismissAllowingStateLoss();
                return null;
            }
        });

        initData();
        initFragments(view);
        return view;
    }

    private void initData(){

    }

    private void initFragments(View view) {
        ViewPager mViewPager = view.findViewById(R.id.mViewPager);
        mSlidTab = view.findViewById(R.id.mSlidTab);

        mTitles.clear();
        mFragments.clear();
        mTitles.add(new HnTabCateBean("home","热聊大厅","-1"));
        hnHotChatFragment = new HnHotChatFragment();
        mFragments.add(hnHotChatFragment);
        mTitles.add(new HnTabCateBean("home","礼物头条","-1"));
        mFragments.add(new HnRichFragment());

        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getChildFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        setTabTextSizeAndFont(0);
        if (0 == position){
            mViewPager.setCurrentItem(0);
        }else {
            mViewPager.setCurrentItem(1);
        }
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) { }
            @Override
            public void onPageSelected(int i) {
                setTabTextSizeAndFont(i);
            }
            @Override
            public void onPageScrollStateChanged(int i) { }
        });
    }

    protected synchronized void setTabTextSizeAndFont(int pos) {
        if (mSlidTab == null) return;
        for (int i = 0;i < mSlidTab.getTabCount();i++){
            TextView titleView = mSlidTab.getTitleView(i);
            if (titleView != null) {
                titleView.setTextSize(16);
                titleView.setTypeface(Typeface.defaultFromStyle(Typeface.BOLD));
                if (pos == i){
                    if (i == 0){
                        titleView.setTextColor(ContextCompat.getColor(mActivity,R.color.main_color_theme));
                        mSlidTab.setIndicatorColor(ContextCompat.getColor(mActivity,R.color.main_color_theme));
                    }else if (i == 1){
                        titleView.setTextColor(ContextCompat.getColor(mActivity,R.color.room_text_color_reds));
                        mSlidTab.setIndicatorColor(ContextCompat.getColor(mActivity,R.color.room_text_color_reds));
                    }
                }else {
                    titleView.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_black_hs));
                }

            }
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = WindowManager.LayoutParams.MATCH_PARENT;
        params.gravity = Gravity.BOTTOM;
        window.setAttributes(params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "msgPublicChat");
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
        if (mHomeBiz == null) return;
        if (mHomeBiz.PublicChatTop.equals(type)) {

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mHomeBiz == null) return;
        if (mHomeBiz.PublicChatTop.equals(type)) {

        }
    }
}
