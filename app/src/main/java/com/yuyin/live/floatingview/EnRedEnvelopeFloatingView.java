package com.yuyin.live.floatingview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRedEnvelopeListModel;
import com.yuyin.live.room.model.RoomMsgSendModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;


/**
 * 红包悬浮窗组件
 *
 */
public class EnRedEnvelopeFloatingView extends FloatingMagnetView{

    private TextView mTvRedEnvelopeCount;
    private View parentView;
    private RedEnvelopeFloatingView.OnRedEnvelopeFloatCallClickListener onRedEnvelopeFloatCallClickListener;

    public EnRedEnvelopeFloatingView(Context context, RedEnvelopeFloatingView.OnRedEnvelopeFloatCallClickListener onRedEnvelopeFloatCallClickListener) {
        super(context);
        parentView = inflate(context, R.layout.float_red_envelope_samll, this);
        this.onRedEnvelopeFloatCallClickListener = onRedEnvelopeFloatCallClickListener;
        initView();
        setOnFloatCallClickListener(new OnFloatCallClickListener() {
            @Override
            public void onCallClick() {
                if(onRedEnvelopeFloatCallClickListener != null){
                    onRedEnvelopeFloatCallClickListener.onCallClick();
                }
            }
        });
    }

    private void initView(){
        mTvRedEnvelopeCount = parentView.findViewById(R.id.mTvRedEnvelopeCount);
    }

    public void updateNum(int num){
        String numText="";
        if(num<=99){
            numText = num+"";
        }else{
            numText = "99+";
        }
        mTvRedEnvelopeCount.setText(numText);
        if(num <= 0 ){
            this.setVisibility(View.GONE);
        }else{
            this.setVisibility(View.VISIBLE);
        }
        invalidate();
    }

    @Override
    protected void onDetachedFromWindow() {
        // 在视图被移除时取消注册
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();

    }

    @Override
    protected void onAttachedToWindow() {
        if(!EventBus.getDefault().isRegistered(this)){
            EventBus.getDefault().register(this);
        }
        super.onAttachedToWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refresh(HnRedEnvelopeListModel.DBean  bean) {
        updateNum(bean.getRed_number());
    }

}
