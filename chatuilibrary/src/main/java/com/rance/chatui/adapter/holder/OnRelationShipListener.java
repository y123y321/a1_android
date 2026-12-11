package com.rance.chatui.adapter.holder;

import com.rance.chatui.enity.IMMessageImpl;

public interface OnRelationShipListener {
    void onRefuse(IMMessageImpl intimacy_log_id, int adapterPosition);
    void onAccept(IMMessageImpl intimacy_log_id, int adapterPosition);
}
