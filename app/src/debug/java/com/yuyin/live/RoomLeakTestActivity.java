package com.yuyin.live;

import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;

/** Empty host for room view lifecycle instrumentation tests. */
public class RoomLeakTestActivity extends Activity {
    public FrameLayout container;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        container = new FrameLayout(this);
        setContentView(container);
    }
}
