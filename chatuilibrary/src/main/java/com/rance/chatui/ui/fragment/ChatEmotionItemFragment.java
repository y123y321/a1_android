package com.rance.chatui.ui.fragment;

import android.graphics.Color;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.base.adapter.OnItemLongClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.poptransformerstip.TipGravity;
import com.hn.library.view.poptransformerstip.TransformersTip;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.R;
import com.rance.chatui.enity.EmojiCateEnity;

import java.util.ArrayList;

/**
 * 作者：Rance on 2016/12/13 16:01
 * 邮箱：rance935@163.com
 */
public class ChatEmotionItemFragment extends HnViewPagerBaseFragment {
    private RecyclerView mRecycler;
    private HnLoadingLayout mLoadingLayout;
    private CommRecyclerAdapter mAdapter;
    private ArrayList<EmojiCateEnity.DBean.ListBean> mData = new ArrayList<>();
    private TransformersTip mLookDetailPop;
    private String mCateId;

    private boolean mGetServerData = false;
    public static ChatEmotionItemFragment newInstance(String cateId) {
        Bundle bundle = new Bundle();
        ChatEmotionItemFragment fragment = new ChatEmotionItemFragment();
        bundle.putString("cateId", cateId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_chat_emotion_item;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mCateId=getArguments().getString("cateId");
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mRecycler = view.findViewById(R.id.mRecycler);
        mLoadingLayout = view.findViewById(R.id.mLoadingLayout);
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading,mLoadingLayout);
        initWidget();
    }

    @Override
    public void fetchData() {
        EmojiCateEnity.DBean bean = Hawk.get(ChatEmotionFragment.Emotion_Cache_Data_Item+mCateId);
        long last_request_time = Hawk.get(ChatEmotionFragment.Emotion_Cache_Data_Item_Time,0L);
        if (bean == null || bean.getList() == null || bean.getList().size() < 1) {
            mGetServerData = true;
            getEmotionData();
        } else {
            mGetServerData = false;
            mData.clear();
            mData.addAll(bean.getList());
            mAdapter.notifyDataSetChanged();
            if (System.currentTimeMillis() - last_request_time > 60 * 60 * 1000){
                getEmotionData();
            }
            setEmpty();
        }
    }

    private void initWidget() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
//                if ("2".equals(mCateId) && position == 0){
//                    FrescoExtKt.setControllerDefUrlNoChangeSize((FrescoImageView) holder.getView(R.id.mIvEmotion), "https://weijun-1256805436.cos.ap-chongqing.myqcloud.com/aaaatest200.png");
//                }else {
                    FrescoExtKt.setControllerDefUrl((FrescoImageView) holder.getView(R.id.mIvEmotion), mData.get(position).getExpression_image());
//                }
                holder.setTextViewText(R.id.mTvName,mData.get(position).getExpression_name());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_chat_emotion_item;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size()) return;
                if (!HnUserControl.getInstance().chatCanSendMedia()) {
                    HnToastUtils.showCenterToast(R.string.chat_send_multimedia_message);
                    return;
                }
                if(getParentFragment() instanceof ChatEmotionFragment){
                    ((ChatEmotionFragment)getParentFragment()).sendEmotion(mData.get(position).getExpression_gif_image(),"");
                }
            }
        });
        mAdapter.setOnItemLongClickListener(new OnItemLongClickListener() {
            @Override
            public void onItemLongClick(int position,View v) {
                if (position >= mData.size()) return;
                showLookDetailPop(v,getPosLocation(position),mData.get(position));
            }
        });
    }
    protected int getPosLocation(int pos) {
        if(pos%4==0)return -1;
        if(pos%4==3)return 1;
        return 0;
    }



    private synchronized void showLookDetailPop(View view, int location, final EmojiCateEnity.DBean.ListBean item) {
        dismissLookDetailTip();
        mLookDetailPop = new TransformersTip(view, R.layout.pop_look_emotion_detail) {

            @Override
            protected void initView(View contentView) {
                FrescoExtKt.setControllerDefUrl((FrescoImageView) contentView.findViewById(R.id.mIvEmotion),item.getExpression_gif_image());
                ((TextView) contentView.findViewById(R.id.mTvEmotionName)).setText(item.getExpression_name());
            }
        }.setBgColor(Color.parseColor("#ffffffff")) // 设置背景色
                .setShadowColor(Color.parseColor("#22000000")) // 设置阴影色
                .setArrowHeightDp(6) // 设置箭头高度
                .setRadiusDp(6) // 设置浮窗圆角半径
                .setTipGravity(-1==location ? TipGravity.TO_TOP_ALIGN_START : (1==location?TipGravity.TO_TOP_ALIGN_END:TipGravity.TO_TOP_CENTER)) // 设置浮窗相对于锚点控件展示的位置
//                .setTipOffsetXDp(-1==location ?  -30 : (1==location?30:0)) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(0) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(-1==location  ? 16 : (1==location?-16:0)) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(-1==location  ?TipGravity.TO_BOTTOM_ALIGN_START : (1==location?TipGravity.TO_BOTTOM_ALIGN_END:TipGravity.TO_BOTTOM_CENTER)) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(4) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗

    }

    private void dismissLookDetailTip() {
        try {
            if (mLookDetailPop != null) {
                mLookDetailPop.dismissTip();
                mLookDetailPop = null;
            }
        } catch (Exception e) {
        }
    }
    public void getEmotionData() {
        OkGo.<EmojiCateEnity>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETEXPRESSION))
                .params("category_id",mCateId)
                .isMultipart(true)
                .execute(new JsonCallback<EmojiCateEnity>() {
                    @Override
                    public void onRequestSuccess(EmojiCateEnity model, String response) {
                        if (model.getD()!=null&&model.getD().getList() != null) {
                            Hawk.put(ChatEmotionFragment.Emotion_Cache_Data_Item+mCateId, model.getD());
                            Hawk.put(ChatEmotionFragment.Emotion_Cache_Data_Item_Time, System.currentTimeMillis());
                        }
                        if(getActivity()==null||mLoadingLayout==null)return;
                        if (mGetServerData){
                            mData.clear();
                            mData.addAll(model.getD().getList());
                            mAdapter.notifyDataSetChanged();
                            setEmpty();
                        }


                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                       if(getActivity()==null||mLoadingLayout==null)return;
                       setEmpty();
                    }
                });
    }

    private void setEmpty(){
        if(getActivity()==null||mLoadingLayout==null)return;
        if(mData.size()==0){
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty,mLoadingLayout);
        }else {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success,mLoadingLayout);
        }
    }
}
