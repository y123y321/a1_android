package com.yuyin.live.room.utils;

import com.yuyin.live.room.entity.HnRoomPublicChatBean;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class HnRoomPublicChatUtilsTest {
    private final HnRoomPublicChatUtils cache = HnRoomPublicChatUtils.getInstance();

    @Before public void setUp() { cache.clearPublicData(); }
    @After public void tearDown() { cache.clearPublicData(); }

    @Test public void restoresChatAndGiftsAlongWithSelectedTab() {
        HnRoomPublicChatBean chat = message(HnRoomPublicChatBean.MSG_NOMAL_MSG);
        HnRoomPublicChatBean gift = message(HnRoomPublicChatBean.MSG_SEND_GIFT);
        List<HnRoomPublicChatBean> history = new ArrayList<>(Arrays.asList(chat, gift));
        cache.saveRoomSnapshot("room-a", history, 2);
        history.clear();
        assertEquals(Arrays.asList(chat, gift), cache.getPublicData("room-a"));
        assertEquals(2, cache.getShowType("room-a"));
        cache.getPublicData("room-a").clear();
        assertEquals(2, cache.getPublicData("room-a").size());
    }

    @Test public void anotherRoomCannotRestorePreviousRoomMessagesOrTab() {
        cache.saveRoomSnapshot("room-a", Arrays.asList(message(HnRoomPublicChatBean.MSG_SEND_GIFT)), 2);
        assertTrue(cache.getPublicData("room-b").isEmpty());
        assertEquals(1, cache.getShowType("room-b"));
        cache.clearPublicData();
        assertTrue(cache.getPublicData("room-a").isEmpty());
        assertEquals(1, cache.getShowType("room-a"));
    }

    @Test public void messagesReceivedInFloatWindowRemainInSnapshot() {
        HnRoomPublicChatBean first = message(HnRoomPublicChatBean.MSG_SEND_GIFT);
        HnRoomPublicChatBean next = message(HnRoomPublicChatBean.MSG_NOMAL_MSG);
        cache.saveRoomSnapshot("room-a", Arrays.asList(first), 0);
        cache.addPublicData(next);
        assertEquals(Arrays.asList(first, next), cache.getPublicData("room-a"));
        assertEquals(0, cache.getShowType("room-a"));
    }

    private static HnRoomPublicChatBean message(int type) {
        return new HnRoomPublicChatBean.Builder().setItemType(type).build();
    }
}
