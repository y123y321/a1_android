package com.yuyin.live.ui.skill.adapter;

import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDimenUtil;
import com.reslibrarytwo.model.HnChatSkillModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HnSkillChatShowAdapter extends BaseQuickAdapter<HnChatSkillModel.DBean.SkillListBean, BaseViewHolder> {
    public HnSkillChatShowAdapter( @Nullable List<HnChatSkillModel.DBean.SkillListBean> data) {
        super(R.layout.adapter_skill_chat_show, data);
//        addChildClickViewIds(R.id.mTvDown);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder helper, HnChatSkillModel.DBean.SkillListBean item) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) helper.getView(R.id.mRlContent).getLayoutParams();
//        if(getData().size()==1){
//            layoutParams.width= ViewGroup.LayoutParams.MATCH_PARENT;
//            layoutParams.rightMargin= HnDimenUtil.dp2px(getContext(),16);
//        }else {
//            layoutParams.width= HnDimenUtil.dp2px(getContext(),150);
//            layoutParams.rightMargin= 0;
//        }
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg),item.getSkill_icon());
        helper.setText(R.id.mTvSkillName,item.getSkill_name());
//        helper.setText(R.id.mTvSkillPrice,item.getTechnician_coin());
//        helper.setText(R.id.mTvCoinName,String.format("%1s起", HnAppConfigUtil.getDiamondName()));
//        if ("0".equals(item.getOrder_id())){
//            ((TextView)helper.getView(R.id.mTvDown)).setText("购买陪伴");
//        }else {
//            switch (item.getOrder_status()){
//                case "1":
//                    ((TextView)helper.getView(R.id.mTvDown)).setText("待接单");
//                    break;
//                case "2":
//                    ((TextView)helper.getView(R.id.mTvDown)).setText("待陪伴");
//                    break;
//                case "3":
//                    ((TextView)helper.getView(R.id.mTvDown)).setText("陪伴中");
//                    break;
//                case "4":
//                    ((TextView)helper.getView(R.id.mTvDown)).setText("待确认");
//                    break;
//                default:
//                    ((TextView)helper.getView(R.id.mTvDown)).setText("购买陪伴");
//                    break;
//            }
//        }
    }
}
