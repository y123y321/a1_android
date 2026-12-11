package com.yuyin.live;

import android.content.Intent;
import android.widget.FrameLayout;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import com.yuyin.live.ui.gift.biganim.BigGiftChannel;
import org.greenrobot.eventbus.EventBus;
import org.junit.Test;
import org.junit.runner.RunWith;
import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class BigGiftChannelLifecycleTest {
    @Test public void unusedGiftChannelUnregistersAndCanReattach() {
        android.app.Instrumentation instrumentation = InstrumentationRegistry.getInstrumentation();
        RoomLeakTestActivity activity = (RoomLeakTestActivity) instrumentation.startActivitySync(
                new Intent(instrumentation.getTargetContext(), RoomLeakTestActivity.class)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        try {
            instrumentation.runOnMainSync(() -> {
                BigGiftChannel view = new BigGiftChannel(activity);
                EventBus bus = EventBus.getDefault();
                assertFalse(bus.isRegistered(view));
                for (int i = 0; i < 20; i++) {
                    activity.container.addView(view, new FrameLayout.LayoutParams(100, 100));
                    assertTrue(bus.isRegistered(view));
                    activity.container.removeView(view);
                    assertFalse(bus.isRegistered(view));
                }
                view.unregisterEventBus();
                assertFalse(bus.isRegistered(view));
            });
        } finally {
            instrumentation.runOnMainSync(activity::finish);
        }
    }
}
