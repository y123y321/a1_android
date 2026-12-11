package com.yuyin.live.ui.user.adapter;

import android.text.TextUtils;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnMinePhotoAlbunModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnUploadMineAlbumAdapter extends BaseQuickAdapter<HnMinePhotoAlbunModel.DBean.ListBean, BaseViewHolder> {

    private boolean isEdit = false;

    public HnUploadMineAlbumAdapter(@Nullable List<HnMinePhotoAlbunModel.DBean.ListBean> data) {
        super(R.layout.adapter_upload_mine_album, data);
        addChildClickViewIds(R.id.mIvSelect);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMinePhotoAlbunModel.DBean.ListBean item) {
        if (TextUtils.isEmpty(item.getUser_image_id())){
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvPhoto), R.drawable.icon_album_photo_add);
        }else {
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvPhoto), item.getUser_image_url());
            //'C(审核中)', 'Y(审核通过)', 'N(审核失败)'

            switch (item.getUser_image_check_flg()) {
                case "C":
                    helper.setBackgroundColor(R.id.mViewBg, ContextCompat.getColor(getContext(), R.color.message_auditing_tra));
                    helper.setBackgroundColor(R.id.mTvState, ContextCompat.getColor(getContext(), R.color.message_auditing));
                    helper.setGone(R.id.mViewBg, false);
                    helper.setGone(R.id.mTvState, false);
                    helper.setText(R.id.mTvState, "审核中");

                    break;
                case "N":
                    helper.setBackgroundColor(R.id.mViewBg, ContextCompat.getColor(getContext(), R.color.message_audit_nopass_tra));
                    helper.setBackgroundColor(R.id.mTvState, ContextCompat.getColor(getContext(), R.color.message_audit_nopass));
                    helper.setGone(R.id.mViewBg, false);
                    helper.setGone(R.id.mTvState, false);
                    helper.setText(R.id.mTvState, "审核不通过");
                    break;
                case "Y":
                default:
                    helper.setGone(R.id.mViewBg, true);
                    helper.setGone(R.id.mTvState, true);
                    break;
            }

            helper.setGone(R.id.mIvSelect, !isEdit);
            helper.getView(R.id.mIvSelect).setSelected(item.isSelect());
        }
    }

    public void setEdit(boolean edit) {
        this.isEdit = edit;
        notifyDataSetChanged();
    }
}
