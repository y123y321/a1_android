package com.hn.library;

import android.app.Activity;

import com.alibaba.android.arouter.facade.template.IProvider;

public interface MainModule extends IProvider {
    void openGamePage(String roomId,String gameName, String gameId, String code,String showRate,  Object url);
}
