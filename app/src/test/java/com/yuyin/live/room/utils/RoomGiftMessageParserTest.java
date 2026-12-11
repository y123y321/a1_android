package com.yuyin.live.room.utils;

import org.junit.Test;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.Assert.*;

public class RoomGiftMessageParserTest {
    private static String gift(String id) {
        return "{\"type\":\"send_gift\",\"data\":{\"gift_id\":\"" + id + "\"}}";
    }

    @Test public void parserHandsOffToWorkerThenDeliversInOrder() {
        Queue<Runnable> work = new ArrayDeque<>();
        Queue<Runnable> main = new ArrayDeque<>();
        List<String> results = new ArrayList<>();
        RoomGiftMessageParser parser = new RoomGiftMessageParser(work::add, main::add,
                value -> results.add(value.getData().getGift_id()));
        parser.parse(gift("first"));
        parser.parse(gift("second"));
        assertTrue(results.isEmpty());
        assertTrue(main.isEmpty());
        drain(work);
        assertTrue(results.isEmpty());
        drain(main);
        assertEquals(Arrays.asList("first", "second"), results);
    }

    @Test public void backgroundExecutorDoesNotInvokeUiCallbackDirectly() throws Exception {
        Thread caller = Thread.currentThread();
        AtomicReference<Thread> decodingThread = new AtomicReference<>();
        AtomicReference<Thread> callbackThread = new AtomicReference<>();
        LinkedBlockingQueue<Runnable> main = new LinkedBlockingQueue<>();
        ExecutorService background = Executors.newSingleThreadExecutor();
        try {
            Executor worker = task -> background.execute(() -> {
                decodingThread.set(Thread.currentThread());
                task.run();
            });
            RoomGiftMessageParser parser = new RoomGiftMessageParser(worker, main::add,
                    value -> callbackThread.set(Thread.currentThread()));
            parser.parse(gift("one"));
            Runnable delivery = main.poll(5, TimeUnit.SECONDS);
            assertNotNull(delivery);
            assertNotSame(caller, decodingThread.get());
            assertNull(callbackThread.get());
            delivery.run();
            assertSame(caller, callbackThread.get());
        } finally {
            background.shutdownNow();
        }
    }

    @Test public void burstUsesOneMainDrainAndYieldsBetweenBatches() {
        Queue<Runnable> work = new ArrayDeque<>();
        Queue<Runnable> main = new ArrayDeque<>();
        List<String> results = new ArrayList<>();
        RoomGiftMessageParser parser = new RoomGiftMessageParser(work::add, main::add,
                value -> results.add(value.getData().getGift_id()));

        for (int i = 0; i < 20; i++) {
            parser.parse(gift(String.valueOf(i)));
        }
        drain(work);

        assertEquals(1, main.size());
        main.remove().run();
        assertEquals(4, results.size());
        assertEquals(1, main.size());
        drain(main);
        assertEquals(20, results.size());
    }

    @Test public void cancellationDropsBothQueuedAndParsedMessages() {
        Queue<Runnable> work = new ArrayDeque<>();
        Queue<Runnable> main = new ArrayDeque<>();
        List<String> results = new ArrayList<>();
        RoomGiftMessageParser parser = new RoomGiftMessageParser(work::add, main::add,
                value -> results.add(value.getData().getGift_id()));
        parser.parse(gift("parsed"));
        drain(work);
        parser.parse(gift("queued"));
        parser.cancelPending();
        drain(work);
        drain(main);
        assertTrue(results.isEmpty());
        parser.parse(gift("new-view"));
        drain(work);
        drain(main);
        assertEquals(Arrays.asList("new-view"), results);
    }

    @Test public void malformedAndEmptyMessagesDoNotBlockFollowingGift() {
        Queue<Runnable> work = new ArrayDeque<>();
        Queue<Runnable> main = new ArrayDeque<>();
        List<String> results = new ArrayList<>();
        RoomGiftMessageParser parser = new RoomGiftMessageParser(work::add, main::add,
                value -> results.add(value.getData().getGift_id()));
        parser.parse("{");
        parser.parse("null");
        parser.parse("{\"type\":\"send_gift\"}");
        parser.parse(gift("valid"));
        drain(work);
        drain(main);
        assertEquals(Arrays.asList("valid"), results);
    }

    @Test public void typeReaderHandlesFieldOrderAndNestedType() throws Exception {
        assertEquals("send_gift", RoomGiftMessageParser.readMessageType(gift("one")));
        assertEquals("send_gift", RoomGiftMessageParser.readMessageType(
                "{\"data\":{\"type\":\"nested\",\"items\":[{},{}]},\"type\":\"send_gift\"}"));
        assertEquals("send_gift", RoomGiftMessageParser.readMessageType(
                "{\"type\":\"send_\\u0067ift\",\"data\":{}}"));
        assertNull(RoomGiftMessageParser.readMessageType("{\"data\":{}}"));
    }

    private static void drain(Queue<Runnable> queue) {
        while (!queue.isEmpty()) queue.remove().run();
    }
}
