package com.yuyin.live.room.adapter.game;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.view.SwitchButton;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRoomAddGameListModel;

import java.util.List;

public class HnRoomGameAddListAdapter extends BaseQuickAdapter<HnRoomAddGameListModel.DBean.ListBean, BaseViewHolder> {

    public static final String DELETE_CONFIG = "config";//后台配置不可删除
    public static final String DELETE_USER = "user";

    public HnRoomGameAddListAdapter(@Nullable List<HnRoomAddGameListModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_room_game_add_ist, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomAddGameListModel.DBean.ListBean item) {
        helper.setText(R.id.tvTitle,item.getRoom_game_name());
        helper.getView(R.id.tvTitle).setSelected(true);
        helper.setText(R.id.tvContent,item.getRoom_game_detail());

        helper.getView(R.id.llRoot).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null){
                    listener.onRootClick(item);
                }
            }
        });

        SwitchButton sbGameItem = helper.getView(R.id.sbGameItem);
        sbGameItem.setChecked("Y".equals(item.getSelected()));
        sbGameItem.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(SwitchButton view, boolean isChecked) {
                if (listener != null){
                    listener.onCheckedChanged(helper.getAdapterPosition(),isChecked);
                }
            }
        });

        if (DELETE_CONFIG.equals(item.getType())){
            helper.setGone(R.id.ivSelect,true);
        }else {
            helper.setGone(R.id.ivSelect,!item.isDelete());
        }

        ImageView ivSelect = helper.getView(R.id.ivSelect);
        ivSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null){
                    listener.onClick(helper.getAdapterPosition());
                }
            }
        });

        if (item.isChecked()){
            ivSelect.setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_main_color_select));
        }else {
            ivSelect.setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_main_color_unselect));
        }
    }

    private OnClickOrSelectListener listener;
    public void setListener(OnClickOrSelectListener listener) {
        this.listener = listener;
    }
    public interface OnClickOrSelectListener{
        void onClick(int adapterPosition);
        void onCheckedChanged(int adapterPosition, boolean isChecked);
        void onRootClick(HnRoomAddGameListModel.DBean.ListBean item);
    }
}
