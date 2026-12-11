package com.yuyin.live.ui.account.adapter;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.skill.activity.HnOrderRefundDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderReceivingDetailActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import java.util.List;

/**
 */

public class HnGiftDotLogAdapter extends BaseQuickAdapter<HnDotEaringLogModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnGiftDotLogAdapter(@Nullable List<HnDotEaringLogModel.DBean.ListBean> data) {
        super(R.layout.adapter_gift_dot_log, data);
        addChildClickViewIds(R.id.mIvState);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnDotEaringLogModel.DBean.ListBean item) {
        //'1(提现)', '2(聊天室收礼)', '3(私聊收礼)', '4(动态收礼)', '5(兑换金币)', '6(提现退回)',7补单  8守护  9 订单
        if ("1".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_withdraw);
        } else if ("2".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_room);
        } else if ("3".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_send_gift);
        } else if ("4".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_community);
        } else if ("5".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_invite_earning_excharge);
        } else if ("6".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_withdraw_fail);
        } else if ("7".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_budan);
        } else if ("8".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_room_graud);
        } else if ("9".equals(item.getCategory_id())) {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_order);
        } else {
            helper.setImageResource(R.id.mIvType, R.drawable.icon_gift_earning_room);
        }
        helper.setText(R.id.mTvName, item.getCategory_name());
        helper.setText(R.id.mTvDot, HnUtils.setTwoPoint(item.getDot()));
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));


        if(!"Y".equals(item.getShow_detail_flg())){
            helper.setVisible(R.id.mIvState,false);
        }else {
            helper.setVisible(R.id.mIvState,true);
            if(item.isExpand()&&item.getmDetail()!=null&&item.getmDetail().size()>0){
                helper.setImageResource(R.id.mIvState,R.drawable.icon_water_log_off);
                helper.setGone(R.id.mLlDetail,false);
                HnMeaRecyclerView mRecycler=helper.getView(R.id.mRecycler);
                mRecycler.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL,false));
                mRecycler.setHasFixedSize(true);
                mRecycler.setAdapter(new CommRecyclerAdapter() {
                    @Override
                    protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                        if(position>=item.getmDetail().size())return;
                        holder.setTextViewText(R.id.mTvLeft,item.getmDetail().get(position).getTitle());
                        ((TextView)holder.getView(R.id.mTvLook)).setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_main));
                        if(TextUtils.isEmpty(item.getmDetail().get(position).getTarget_type())
                                ||TextUtils.isEmpty(item.getmDetail().get(position).getTarget_param())){
                            holder.getView(R.id.mTvLook).setVisibility(View.INVISIBLE);
                        }else {
                            holder.getView(R.id.mTvLook).setVisibility(View.VISIBLE);
                            holder.getView(R.id.mTvLook).setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    //'room(房间)', 'profile(个人信息)', 'technician_order(陪玩订单)'
                                    switch (item.getmDetail().get(position).getTarget_type()){
                                        case "room":
                                            HnRoomEnterActivity.luncher((Activity) getContext(), item.getmDetail().get(position).getTarget_param(), false, "0", null);
                                            break;
                                        case "profile":
                                            HnUserHomeActivity.luncher((Activity) getContext(),item.getmDetail().get(position).getTarget_param());
                                            break;
                                        case "technician_order":
                                            if (HnSkillConstans.isRefund(item.getmDetail().get(position).getOrder_status())) {
                                                HnOrderRefundDetailActivity.luncher((Activity) getContext(),
                                                        item.getmDetail().get(position).getTarget_param(),false);
                                            }  else {
                                                HnSkillOrderReceivingDetailActivity.luncher((Activity) getContext(),
                                                        item.getmDetail().get(position).getTarget_param(),"");
                                            }
                                            break;
                                    }
                                }
                            });
                        }

                    }

                    @Override
                    protected int getLayoutID(int position) {
                        return R.layout.adapter_coin_bill_log_detail;
                    }

                    @Override
                    public int getItemCount() {
                        return item.getmDetail().size();
                    }
                });
            }else {
                helper.setImageResource(R.id.mIvState,R.drawable.icon_water_log_on);
                helper.setGone(R.id.mLlDetail,true);
            }
        }
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
