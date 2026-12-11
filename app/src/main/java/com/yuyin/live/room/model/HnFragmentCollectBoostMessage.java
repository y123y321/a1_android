package com.yuyin.live.room.model;

/**
 * 碎片集换兔子限时加成 IM 自定义消息。
 *
 * <p>该消息独立于房间系统通知，时间字段均为 Unix 秒时间戳。</p>
 */
public class HnFragmentCollectBoostMessage {
    private String type;
    private String msg;
    private long time;
    private DataBean data;

    public String getType() {
        return type;
    }

    public String getMsg() {
        return msg;
    }

    public DataBean getData() {
        return data;
    }

    public long getTime() {
        return time;
    }

    public static class DataBean {
        private String event;
        private String channel;
        private int activity_id;
        private String activity_code;
        private String activity_name;
        private long boost_event_id;
        private String boost_name;
        private long room_id;
        private long start_time;
        private long end_time;
        private long rabbit_start_time;
        private long rabbit_end_time;
        private long remaining_seconds;
        private double multiplier;
        private String progress_title;
        private String content;

        public String getEvent() {
            return event;
        }

        public String getChannel() {
            return channel;
        }

        public int getActivityId() {
            return activity_id;
        }

        public String getActivityCode() {
            return activity_code;
        }

        public String getActivityName() {
            return activity_name;
        }

        public long getBoostEventId() {
            return boost_event_id;
        }

        public long getRoomId() {
            return room_id;
        }

        public long getStartTime() {
            return start_time;
        }

        public long getEndTime() {
            return end_time;
        }

        public long getRabbitStartTime() {
            return rabbit_start_time;
        }

        public long getRabbit_start_time() {
            return rabbit_start_time;
        }

        public long getRabbitEndTime() {
            return rabbit_end_time;
        }

        public long getRabbit_end_time() {
            return rabbit_end_time;
        }

        public long getRemainingSeconds() {
            return remaining_seconds;
        }

        public double getMultiplier() {
            return multiplier;
        }

        public String getProgressTitle() {
            return progress_title;
        }

        public String getContent() {
            return content;
        }
    }
}
