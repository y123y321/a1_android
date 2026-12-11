package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnOrderListModel;
import com.yuyin.live.R;
import com.hn.library.config.HnSkillConstans;

import java.util.List;

/**
 */

public class HnSkillOrderLogAdapter extends BaseQuickAdapter<HnOrderListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private boolean mIsReceivingOrder ;

    public HnSkillOrderLogAdapter(@Nullable List<HnOrderListModel.DBean.ListBean> data, boolean mIsReceivingOrder) {
        super(R.layout.adapter_skill_order_receiving_log, data);
        this.mIsReceivingOrder = mIsReceivingOrder;
        addChildClickViewIds(R.id.mTvRight,R.id.mTvLeft,R.id.mLlClick,R.id.mIvHead);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnOrderListModel.DBean.ListBean item) {
        helper.setText(R.id.mTvUserName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvSkillName, item.getSkill_name());
        helper.setText(R.id.mTvAccompanyTime, item.getOrder_skill_unit());
        helper.setText(R.id.mTvAccompanyType, item.getOrder_accompany_type());
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvSkillTime, HnDateUtils.dateFormat(item.getOrder_create_time(), "yyyy-MM-dd HH:mm"));

        helper.setText(R.id.mTvState, HnSkillConstans.getOrderList(item.getOrder_status(), !mIsReceivingOrder));
        helper.setText(R.id.tvOrderNum, item.getOrder_count() + "");

        helper.setGone(R.id.mTvLeft,true);
        helper.setGone(R.id.mTvRight,true);
        helper.setGone(R.id.mLlFun,true);
        helper.setBackgroundResource(R.id.mTvRight,R.drawable.shape_main_max);
        switch (item.getOrder_status()) {
            case HnSkillConstans.ORDER_WaitPay:
                helper.setGone(R.id.mTvRight,false);
                helper.setGone(R.id.mLlFun,false);
                helper.setText(R.id.mTvRight,"确认付款");
                break;
            case HnSkillConstans.ORDER_WaitTake:
                helper.setGone(R.id.mTvRight,false);
                helper.setGone(R.id.mLlFun,false);
                if(mIsReceivingOrder){
                    helper.setText(R.id.mTvRight,"接单");
                }else {
                    helper.setText(R.id.mTvRight,"取消订单");
                }
                break;
            case HnSkillConstans.ORDER_WaitServe:
            case HnSkillConstans.ORDER_AdvancedApply:

                helper.setGone(R.id.mLlFun,false);
                if(mIsReceivingOrder){
                    helper.setGone(R.id.mTvRight,false);
                    helper.setText(R.id.mTvRight,"开始陪伴");
                }else {
//                    helper.setText(R.id.mTvRight,"取消订单");
                }
               break;
            case HnSkillConstans.ORDER_Running:
                if(mIsReceivingOrder){
                    helper.setGone(R.id.mTvRight,false);
                    helper.setGone(R.id.mLlFun,false);
                    helper.setText(R.id.mTvRight,"陪伴结束");
                }
                break;
            case HnSkillConstans.ORDER_CheckReject:
            case HnSkillConstans.ORDER_WaitUserSure:
                if(!mIsReceivingOrder){
                    helper.setGone(R.id.mTvRight,false);
                    helper.setGone(R.id.mLlFun,false);
                    helper.setText(R.id.mTvRight,"确认完成");
                }
                break;

            case HnSkillConstans.ORDER_Cancel:
            case HnSkillConstans.ORDER_Refuse:

            case HnSkillConstans.ORDER_Refunding:
            case HnSkillConstans.ORDER_RefuseRefund:
            case HnSkillConstans.ORDER_Appealing:
            case HnSkillConstans.ORDER_RefundFinish:
            break;
            case HnSkillConstans.ORDER_WaitComment:
                helper.setGone(R.id.mTvRight,false);
                helper.setGone(R.id.mLlFun,false);
                if(mIsReceivingOrder){
                    helper.setText(R.id.mTvRight,"暂无评价");
                }else {
                    helper.setGone(R.id.mTvLeft,false);
                    helper.setText(R.id.mTvLeft,"再来一单");
                    helper.setText(R.id.mTvRight,"评价");
                }
                break;
            case HnSkillConstans.ORDER_Finish:
            default:
                helper.setGone(R.id.mTvRight,false);
                helper.setGone(R.id.mLlFun,false);
                if(mIsReceivingOrder){
                    helper.setText(R.id.mTvRight,R.string.look_comm);
                }else {
                    helper.setGone(R.id.mTvLeft,false);
                    helper.setText(R.id.mTvLeft,"再来一单");
                    helper.setText(R.id.mTvRight,R.string.look_comm);
                }
                break;
        }
    }
}
