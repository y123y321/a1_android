package com.yuramax.module_debug.dialog;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;

import com.hjq.xtoast.OnClickListener;
import com.hjq.xtoast.XToast;
import com.yuramax.module_debug.ChooseWindowManager;
import com.yuramax.module_debug.PushWindowManager;
import com.yuramax.module_debug.R;
import com.yuramax.module_debug.ScreenUtils;
import com.yuramax.module_debug.adapter.ChooseAdapter;

import java.util.Arrays;
import java.util.List;

/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/10/25
 * desc   :
 * version: 1.0
 */
public class ChooseWindow extends XToast{

    public ChooseWindow(Activity activity) {
        super(activity.getApplication());
        setView(R.layout.logcat_window_choose);
        setGravity(Gravity.CENTER);
        removeWindowFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        ImageView ivExpand = (ImageView) findViewById(R.id.ivExpand);
        ivExpand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChooseWindowManager.cancel();
                PushWindowManager.show(activity);
            }
        });
    }

    @Override
    public XToast setHeight(int height) {
        return super.setHeight(200);
    }

}