package com.yuyin.live.room.utils;

import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.*;

public class HnRoomMessageBufferTest {
    @Test public void snapshotIncludesPostedUiCallbacksWithoutConsumingBusinessEvents() throws Exception {
        LinkedBlockingQueue<HnRoomMessageBuffer.MessageBundle> delivered = new LinkedBlockingQueue<>();
        HnRoomMessageBuffer buffer = new HnRoomMessageBuffer.Builder().setDelayTime(0)
                .bindListener(delivered::add).build();
        try {
            HnRoomPublicChatBean chat = new HnRoomPublicChatBean.Builder()
                    .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).build();
            HnRoomPublicChatBean gift = new HnRoomPublicChatBean.Builder()
                    .setItemType(HnRoomPublicChatBean.MSG_SEND_GIFT).build();
            buffer.addDataToBuffer(chat);
            buffer.addDataToBuffer(gift, true);
            buffer.addDataToBuffer(Arrays.asList(chat, gift));
            HnRoomMessageBuffer.MessageBundle first = delivered.poll(5, TimeUnit.SECONDS);
            HnRoomMessageBuffer.MessageBundle fastGift = delivered.poll(5, TimeUnit.SECONDS);
            HnRoomMessageBuffer.MessageBundle batch = delivered.poll(5, TimeUnit.SECONDS);
            assertNotNull(first);
            assertNotNull(fastGift);
            assertNotNull(batch);
            assertSame(chat, first.bean);
            assertSame(gift, fastGift.bean);
            List<HnRoomPublicChatBean> pending = Arrays.asList(chat, chat, gift);
            assertEquals(pending, buffer.snapshotPendingPublicMessages());
            assertEquals(pending, buffer.snapshotPendingPublicMessages());
            buffer.publicUiDelivered(first);
            buffer.publicUiDelivered(fastGift);
            assertEquals(Arrays.asList(chat, gift), buffer.snapshotPendingPublicMessages());
            buffer.publicUiDelivered(batch);
            assertTrue(buffer.snapshotPendingPublicMessages().isEmpty());
            assertTrue(delivered.isEmpty());
        } finally {
            buffer.release();
        }
        assertTrue(buffer.snapshotPendingPublicMessages().isEmpty());
    }

    @Test public void uiBatchingPreservesEverySingleAndListBusinessEventInOrder() throws Exception {
        LinkedBlockingQueue<HnRoomMessageBuffer.MessageBundle> delivered = new LinkedBlockingQueue<>();
        HnRoomMessageBuffer buffer = new HnRoomMessageBuffer.Builder().setDelayTime(0)
                .bindListener(delivered::add).build();
        try {
            List<HnRoomPublicChatBean> gifts = new ArrayList<>();
            for (int i = 0; i < 20; i++) {
                HnRoomPublicChatBean gift = new HnRoomPublicChatBean.Builder()
                        .setItemType(HnRoomPublicChatBean.MSG_SEND_GIFT).build();
                gifts.add(gift);
                buffer.addDataToBuffer(gift, true);
            }
            HnRoomPublicChatBean chat = new HnRoomPublicChatBean.Builder()
                    .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG).build();
            buffer.addDataToBuffer(chat);
            List<HnRoomPublicChatBean> originalBatch = new ArrayList<>(Arrays.asList(chat, gifts.get(0)));
            buffer.addDataToBuffer(originalBatch);
            originalBatch.clear();
            for (HnRoomPublicChatBean gift : gifts) {
                HnRoomMessageBuffer.MessageBundle event = delivered.poll(5, TimeUnit.SECONDS);
                assertNotNull(event);
                assertSame(gift, event.bean);
                assertNull(event.list);
                assertTrue(event.publicUiQueued);
            }
            HnRoomMessageBuffer.MessageBundle single = delivered.poll(5, TimeUnit.SECONDS);
            assertNotNull(single);
            assertSame(chat, single.bean);
            assertFalse(single.publicUiQueued);
            HnRoomMessageBuffer.MessageBundle batch = delivered.poll(5, TimeUnit.SECONDS);
            assertNotNull(batch);
            assertNull(batch.bean);
            assertEquals(Arrays.asList(chat, gifts.get(0)), batch.list);
            assertFalse(batch.publicUiQueued);
            assertTrue(delivered.isEmpty());
        } finally {
            buffer.release();
        }
    }
}
