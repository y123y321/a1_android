package com.yuyin.live.ui.gift.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：主页面
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnGiftSendNumPopWindow extends PopupWindow {


    private View parentView;
    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<HnRoomSetBean> mData = new ArrayList<>();
    private Context mContext;
    private long mSelectNum;
    private boolean mTreasureGift;
    private int popupWidth;
    private int popupHeight;

    public HnGiftSendNumPopWindow(Context context, long num) {
        this(context, num, false);
    }

    public HnGiftSendNumPopWindow(Context context, long num, boolean treasureGift) {
        super(context);
        mContext = context;
        mSelectNum = num;
        mTreasureGift = treasureGift;
        initView(context);
        setPopConfig();
    }

    /**
     * 初始化控件
     *
     * @param context
     */
    private void initView(Context context) {
        parentView = View.inflate(context, R.layout.popwind_gift_num, null);
        mRecycler = parentView.findViewById(R.id.mRecycler);
        if (mData == null) mData = new ArrayList<>();
        mData.clear();

        initData();
        initAdapter();
        setContentView(parentView);
    }

    private void initData() {

        mData.clear();
        if (!mTreasureGift) {
            mData.add(new HnRoomSetBean("一生一世", 1314));
            mData.add(new HnRoomSetBean("天长地久", 999));
            mData.add(new HnRoomSetBean("我爱你", 520));
            mData.add(new HnRoomSetBean("要抱抱", 188));
        }

        mData.add(new HnRoomSetBean("长厢厮守", 99));
        mData.add(new HnRoomSetBean("事事顺意", 66));

        mData.add(new HnRoomSetBean("十全十美", 10));
        mData.add(new HnRoomSetBean("六六大顺", 6));
        mData.add(new HnRoomSetBean("一心一意", 1));


    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (mContext == null || position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvNum, mData.get(position).getNum() + "");
                holder.setTextViewText(R.id.mTvName, mData.get(position).getName() + "");
                if (mSelectNum == mData.get(position).getNum()) {
                    holder.getView(R.id.mTvNum).setSelected(true);
                    holder.getView(R.id.mTvName).setSelected(true);
                } else {
                    holder.getView(R.id.mTvNum).setSelected(false);
                    holder.getView(R.id.mTvName).setSelected(false);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_gift_send_num_pop;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new com.hn.library.base.adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (mContext == null || position >= mData.size()) return;
                Hawk.put(HnConstants.Setting.Gift_Num_Select_Save,mData.get(position).getNum());

                if (listener != null) listener.itemClick(mData.get(position).getNum());
                dismiss();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
    }


    /**
     * 配置弹出框属性
     *
     * @updateInfo (此处输入修改内容, 若无修改可不写.)
     */
    private void setPopConfig() {
        this.setWidth(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        // 设置弹出窗体可点击
        this.setFocusable(true);
        this.setOutsideTouchable(true);// 设置外部触摸会关闭窗口
        //添加pop窗口关闭事件
//        this.setOnDismissListener(new poponDismissListener());
        // 允许点击外部消失
        this.setBackgroundDrawable(new BitmapDrawable());//注意这里如果不设置，下面的setOutsideTouchable(true);允许点击外部消失会失效

        //获取自身的长宽高
    }

    public void resetType(long num) {
        resetType(num, false);
    }

    public void resetType(long num, boolean treasureGift) {
        this.mSelectNum = num;
        this.mTreasureGift = treasureGift;
        initData();
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
    }


    public void showUp(View v,int height) {
        //在控件上方显示
        //获取需要在其上方显示的控件的位置信息
        parentView.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        popupHeight = parentView.getMeasuredHeight();
        popupWidth = parentView.getMeasuredWidth();
        try {
            int[] location = new int[2];
            v.getLocationOnScreen(location);
            //在控件上方显示
            showAtLocation(v, Gravity.NO_GRAVITY, (location[0] + v.getWidth() / 2) - popupWidth / 2,
                    height-popupHeight-HnDimenUtil.dp2px(mContext,50));
        } catch (Exception e) {
        }
    }
    public void showUp2(View v) {
        //在控件上方显示
        //获取需要在其上方显示的控件的位置信息
        parentView.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        popupHeight = parentView.getMeasuredHeight();
        popupWidth = parentView.getMeasuredWidth();
        try {
            int[] location = new int[2];
            v.getLocationOnScreen(location);
            //在控件上方显示
            showAtLocation(v, Gravity.BOTTOM, (int) (location[0] - HnUtils.getWidthInPx(mContext)/2+popupWidth /2) /*(location[0] + v.getWidth() / 2) - popupWidth / 2+500*/,
                    HnDimenUtil.dp2px(mContext,60));
        } catch (Exception e) {
        }
    }

    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void itemClick(int num);

    }


//    class poponDismissListener implements OnDismissListener {
//
//        @Override
//        public void onDismiss() {
//            if (listener != null)
//                listener.dismissLis();
//        }
//    }
}
