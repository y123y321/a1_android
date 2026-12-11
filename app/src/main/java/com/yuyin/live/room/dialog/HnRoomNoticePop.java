package com.yuyin.live.room.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.group.ScrollBottomScrollView;
import com.yuyin.live.R;

/**
 * 房间公告
 * 创建人：刘勇
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomNoticePop extends PopupWindow implements ScrollBottomScrollView.OnScrollBottomListener {

    private View parentView;
    private TextView mTvNoticeTitle, mTvNoticeContent;
    private ImageView mIvAnim;
    private ScrollBottomScrollView mScrollView;
    private Context mContext;
    private boolean onTouch = false;


    public HnRoomNoticePop(Context context) {
        super(context);
        mContext = context;
        initView(context);
        setPopConfig();
    }

    /**
     * 初始化控件
     *
     * @param context
     */
    private void initView(Context context) {
        parentView = View.inflate(context, R.layout.dialog_room_notice, null);
        mTvNoticeTitle = parentView.findViewById(R.id.mTvNoticeTitle);
        mTvNoticeContent = parentView.findViewById(R.id.mTvNoticeContent);
        mScrollView = parentView.findViewById(R.id.mScrollView);
        mIvAnim = parentView.findViewById(R.id.mIvAnim);
        setContentView(parentView);
        mScrollView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                onTouch = true;
                return false;
            }
        });
        mScrollView.registerOnScrollViewScrollToBottom(this);
    }


    public void setContent( String title, String content) {
        if (mTvNoticeContent != null) mTvNoticeContent.setText(content);
        if (mTvNoticeTitle != null) mTvNoticeTitle.setText(title);
    }

    /**
     * 配置弹出框属性
     *
     * @updateInfo (此处输入修改内容, 若无修改可不写.)
     */
    private void setPopConfig() {
        this.setWidth(HnDimenUtil.dp2px(mContext,256));
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        // 设置弹出窗体可点击
        this.setFocusable(true);
        this.setOutsideTouchable(true);// 设置外部触摸会关闭窗口
        //添加pop窗口关闭事件
        this.setOnDismissListener(new poponDismissListener());
        // 允许点击外部消失
        this.setBackgroundDrawable(new BitmapDrawable());//注意这里如果不设置，下面的setOutsideTouchable(true);允许点击外部消失会失效
    }


    /**
     * 设置显示在v下方(以v的左边距为开始位置)
     *
     * @param v
     */
    public void showUp(View v, String title, String content, boolean auto) {
        setContent(title,content);
        //在控件上方显示
        this.showAsDropDown(v, 0, HnDimenUtil.dp2px(HnUiUtils.getContext(), 8));
        if(!auto){
            onTouch = true;
        }
        if (auto && parentView != null) {
            parentView.postDelayed(new Runnable() {
                @Override
                public void run() {
                    try{
                        if (parentView != null&&mContext!=null&&isShowing() && !onTouch) {
                            dismiss();
                        }
                    }catch (Exception e){}

                }
            }, 6 * 1000);
        }

        if(mTvNoticeContent!=null&&mTvNoticeContent.getLineCount()>6&&mIvAnim!=null&&mContext!=null){
            Animation animation = AnimationUtils.loadAnimation(mContext, R.anim.shark_y);
            animation.setRepeatCount(Animation.INFINITE);
            mIvAnim.startAnimation(animation );
        }
    }

    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @Override
    public void srollToBottom() {
        if(mIvAnim!=null){
            mIvAnim.clearAnimation();
        }
    }

    public interface OnItemClickListener {
        void itemClick(String name, String type);

        void dismissLis();
    }


    class poponDismissListener implements OnDismissListener {

        @Override
        public void onDismiss() {
            if (listener != null)
                listener.dismissLis();
        }

    }
}
