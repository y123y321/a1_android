package com.rance.chatui.adapter.holder;

import com.rance.chatui.enity.IMMessageImpl;

public interface OnRelationShipSplitListener {
    void onSplitRefuse(IMMessageImpl intimacy_log_id, int adapterPosition);

    void onSplitAccept(IMMessageImpl intimacy_log_id, int adapterPosition);
}
