package com.reslibrarytwo.model;

import java.util.List;

/**
 * 关系加速卡可使用的关系列表。
 */
public class HnIntimacyAccelerationModel extends BaseResponseModel {
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }
    }

    public static class ListBean {
        private String user_intimacy_id;
        private String intimacy_id;
        private String my_user_nickname;
        private String self_user_nickname;
        private String my_user_avatar;
        private String self_user_avatar;
        private String user_id;
        private String user_intimacy_user_id;
        private String to_user_id;
        private String user_intimacy_to_user_id;
        private String user_nickname;
        private String to_user_nickname;
        private String user_avatar;
        private String to_user_avatar;
        private String intimacy_category_name;
        private String category_name;
        private String user_level;
        private String level;
        private String level_icon;
        private String build_duration;
        private String relation_expire_time;
        private String build_day_duration;
        private String build_hour_duration;
        private String build_minute_duration;
        private String acceleration_duration;
        private String accelerate_duration;
        private String acceleration_remaining;
        private String acceleration_remaining_time;
        private String acceleration_expire_time;

        private String acceleration_day_duration;
        private String accelerate_day_duration;
        private String user_intimacy_acceleration_day_duration;
        private String acceleration_hour_duration;
        private String accelerate_hour_duration;
        private String user_intimacy_acceleration_hour_duration;
        private String acceleration_minute_duration;
        private String accelerate_minute_duration;
        private String user_intimacy_acceleration_minute_duration;
        private String acceleration_ratio;

        public String getAcceleration_expire_time() {
            return acceleration_expire_time;
        }

        public void setAcceleration_expire_time(String acceleration_expire_time) {
            this.acceleration_expire_time = acceleration_expire_time;
        }

        public String getIntimacyId() {
            return firstNotEmpty(user_intimacy_id, intimacy_id);
        }

        public String getMyUserNickname() {
            return firstNotEmpty(my_user_nickname, self_user_nickname);
        }

        public String getMyUserAvatar() {
            return firstNotEmpty(my_user_avatar, self_user_avatar);
        }

        public String getUserId() {
            return firstNotEmpty(user_id, user_intimacy_user_id);
        }

        public String getToUserId() {
            return firstNotEmpty(to_user_id, user_intimacy_to_user_id);
        }

        public String getUserNickname() {
            return firstNotEmpty(user_nickname);
        }

        public String getUserAvatar() {
            return firstNotEmpty(user_avatar);
        }

        public String getToUserNickname() {
            return firstNotEmpty(to_user_nickname);
        }

        public String getToUserAvatar() {
            return firstNotEmpty(to_user_avatar);
        }

        public String getCategoryName() {
            return firstNotEmpty(intimacy_category_name, category_name);
        }

        public String getLevel() {
            return firstNotEmpty(user_level, level);
        }

        public String getLevelIcon() {
            return level_icon;
        }

        public String getBuildDuration() {
            if (build_duration != null && !build_duration.isEmpty()) {
                return build_duration;
            }
            return joinDuration(build_day_duration, build_hour_duration, build_minute_duration);
        }

        public String getRelationExpireTime() {
            return relation_expire_time;
        }

        public String getAccelerationDuration() {
            String duration = firstNotEmpty(
                    acceleration_duration,
                    accelerate_duration,
                    acceleration_remaining,
                    acceleration_remaining_time
            );
            if (!duration.isEmpty()) {
                return duration;
            }
            return joinDuration(
                    firstNotEmpty(
                            acceleration_day_duration,
                            accelerate_day_duration,
                            user_intimacy_acceleration_day_duration
                    ),
                    firstNotEmpty(
                            acceleration_hour_duration,
                            accelerate_hour_duration,
                            user_intimacy_acceleration_hour_duration
                    ),
                    firstNotEmpty(
                            acceleration_minute_duration,
                            accelerate_minute_duration,
                            user_intimacy_acceleration_minute_duration
                    )
            );
        }

        public String getAccelerationRatio() {
            return acceleration_ratio;
        }

        private String firstNotEmpty(String... values) {
            for (String value : values) {
                if (value != null && !value.isEmpty()) return value;
            }
            return "";
        }

        private String joinDuration(String day, String hour, String minute) {
            StringBuilder builder = new StringBuilder();
            if (day != null && !day.isEmpty()) builder.append(day).append("天");
            if (hour != null && !hour.isEmpty()) builder.append(hour).append("时");
            if (minute != null && !minute.isEmpty()) builder.append(minute).append("分");
            return builder.toString();
        }
    }
}
