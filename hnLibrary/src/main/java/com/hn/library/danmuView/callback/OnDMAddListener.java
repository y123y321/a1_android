package com.hn.library.danmuView.callback;


import com.hn.library.danmuView.entity.BaseDmEntity;

public interface OnDMAddListener {
    void added(BaseDmEntity dmEntity);
    void addedAll();
    void sizeMinFive();
}
