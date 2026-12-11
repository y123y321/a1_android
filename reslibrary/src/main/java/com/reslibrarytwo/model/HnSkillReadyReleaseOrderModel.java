package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

public class HnSkillReadyReleaseOrderModel extends BaseResponseModel {


    /**
     * d : {"wish_tag":["幽默","可爱","会撩人","小奶狗","唱歌好听","可爱"],"gender":["女","男","都可以"],"level":[{"technician_level_level":"1","technician_level_name":"新人"},{"technician_level_level":"2","technician_level_name":"优质"},{"technician_level_level":"3","technician_level_name":"明星"},{"technician_level_level":"4","technician_level_name":"王牌"},{"technician_level_level":"5","technician_level_name":"男神/女神"}],"skill":[{"skill_id":"26","skill_name":"虚拟恋人","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"27","skill_name":"倾情语聊","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"28","skill_name":"治愈树洞","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"29","skill_name":"小闹钟","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"30","skill_name":"游戏开黑","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]}],"user_coin":"0"}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        /**
         * wish_tag : ["幽默","可爱","会撩人","小奶狗","唱歌好听","可爱"]
         * gender : ["女","男","都可以"]
         * level : [{"technician_level_level":"1","technician_level_name":"新人"},{"technician_level_level":"2","technician_level_name":"优质"},{"technician_level_level":"3","technician_level_name":"明星"},{"technician_level_level":"4","technician_level_name":"王牌"},{"technician_level_level":"5","technician_level_name":"男神/女神"}]
         * skill : [{"skill_id":"26","skill_name":"虚拟恋人","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"27","skill_name":"倾情语聊","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"28","skill_name":"治愈树洞","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"29","skill_name":"小闹钟","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]},{"skill_id":"30","skill_name":"游戏开黑","skill_accompany_type":[{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}],"skill_unit":[{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}],"skill_price":[{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]}]
         * user_coin : 0
         */

        private String user_coin;
        private List<String> wish_tag;
        private List<String> gender;
        private List<LevelBean> level;
        private List<SkillBean> skill;


        protected DBean(Parcel in) {
            user_coin = in.readString();
            wish_tag = in.createStringArrayList();
            gender = in.createStringArrayList();
            level = in.createTypedArrayList(LevelBean.CREATOR);
            skill = in.createTypedArrayList(SkillBean.CREATOR);
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(user_coin);
            dest.writeStringList(wish_tag);
            dest.writeStringList(gender);
            dest.writeTypedList(level);
            dest.writeTypedList(skill);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel in) {
                return new DBean(in);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public List<String> getWish_tag() {
            return wish_tag;
        }

        public void setWish_tag(List<String> wish_tag) {
            this.wish_tag = wish_tag;
        }

        public List<String> getGender() {
            if (gender == null){
                gender = new ArrayList<>();
            }
            return gender;
        }

        public void setGender(List<String> gender) {
            this.gender = gender;
        }

        public List<LevelBean> getLevel() {
            return level;
        }

        public void setLevel(List<LevelBean> level) {
            this.level = level;
        }

        public List<SkillBean> getSkill() {
            return skill;
        }

        public void setSkill(List<SkillBean> skill) {
            this.skill = skill;
        }

        public static class LevelBean implements Parcelable {
            /**
             * technician_level_level : 1
             * technician_level_name : 新人
             */

            private String technician_level_level;
            private String technician_level_name;
            private boolean isCheck = false;

            protected LevelBean(Parcel in) {
                technician_level_level = in.readString();
                technician_level_name = in.readString();
                isCheck = in.readByte() != 0;
            }

            public static final Creator<LevelBean> CREATOR = new Creator<LevelBean>() {
                @Override
                public LevelBean createFromParcel(Parcel in) {
                    return new LevelBean(in);
                }

                @Override
                public LevelBean[] newArray(int size) {
                    return new LevelBean[size];
                }
            };

            public boolean isCheck() {
                return isCheck;
            }

            public void setCheck(boolean check) {
                isCheck = check;
            }

            public String getTechnician_level_level() {
                return technician_level_level;
            }

            public void setTechnician_level_level(String technician_level_level) {
                this.technician_level_level = technician_level_level;
            }

            public String getTechnician_level_name() {
                return technician_level_name;
            }

            public void setTechnician_level_name(String technician_level_name) {
                this.technician_level_name = technician_level_name;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(technician_level_level);
                dest.writeString(technician_level_name);
                dest.writeByte((byte) (isCheck ? 1 : 0));
            }
        }

        public static class SkillBean implements Parcelable {
            /**
             * skill_id : 26
             * skill_name : 虚拟恋人
             * skill_accompany_type : [{"id":"0","name":"文字+语音条"},{"id":"1","name":"连麦"}]
             * skill_unit : [{"skill_unit_id":"86","skill_unit_skill_id":"26","skill_unit_name":"1小时"},{"skill_unit_id":"94","skill_unit_skill_id":"26","skill_unit_name":"一周"}]
             * skill_price : [{"skill_price_id":"1","skill_id":"26","skill_price":"6","accompany_type":"0","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"2","skill_id":"26","skill_price":"12","accompany_type":"1","skill_unit_id":"86","technician_level":"1"},{"skill_price_id":"3","skill_id":"26","skill_price":"10","accompany_type":"0","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"4","skill_id":"26","skill_price":"20","accompany_type":"1","skill_unit_id":"86","technician_level":"2"},{"skill_price_id":"5","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"6","skill_id":"26","skill_price":"60","accompany_type":"1","skill_unit_id":"86","technician_level":"3"},{"skill_price_id":"7","skill_id":"26","skill_price":"30","accompany_type":"0","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"8","skill_id":"26","skill_price":"90","accompany_type":"1","skill_unit_id":"86","technician_level":"4"},{"skill_price_id":"9","skill_id":"26","skill_price":"50","accompany_type":"0","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"10","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"86","technician_level":"5"},{"skill_price_id":"85","skill_id":"26","skill_price":"24","accompany_type":"1","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"87","skill_id":"26","skill_price":"12","accompany_type":"0","skill_unit_id":"94","technician_level":"1"},{"skill_price_id":"103","skill_id":"26","skill_price":"40","accompany_type":"1","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"106","skill_id":"26","skill_price":"20","accompany_type":"0","skill_unit_id":"94","technician_level":"2"},{"skill_price_id":"107","skill_id":"26","skill_price":"120","accompany_type":"1","skill_unit_id":"94","technician_level":"3"},{"skill_price_id":"108","skill_id":"26","skill_price":"60","accompany_type":"0","skill_unit_id":"94","technician_level":"3"}]
             */

            private String skill_id;
            private String skill_name;
            private List<SkillAccompanyTypeBean> skill_accompany_type;
            private List<SkillUnitBean> skill_unit;
            private String skill_icon_v3;
            private String skill_detail_bg_color;
            private String skill_slogan;

            protected SkillBean(Parcel in) {
                skill_id = in.readString();
                skill_name = in.readString();
                skill_icon_v3 = in.readString();
                skill_detail_bg_color = in.readString();
                skill_slogan = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(skill_id);
                dest.writeString(skill_name);
                dest.writeString(skill_icon_v3);
                dest.writeString(skill_detail_bg_color);
                dest.writeString(skill_slogan);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<SkillBean> CREATOR = new Creator<SkillBean>() {
                @Override
                public SkillBean createFromParcel(Parcel in) {
                    return new SkillBean(in);
                }

                @Override
                public SkillBean[] newArray(int size) {
                    return new SkillBean[size];
                }
            };

            public String getSkill_icon_v3() {
                return skill_icon_v3;
            }

            public void setSkill_icon_v3(String skill_icon_v2) {
                this.skill_icon_v3 = skill_icon_v2;
            }

            public String getSkill_detail_bg_color() {
                return skill_detail_bg_color;
            }

            public void setSkill_detail_bg_color(String skill_detail_bg_color) {
                this.skill_detail_bg_color = skill_detail_bg_color;
            }

            public String getSkill_slogan() {
                if (!TextUtils.isEmpty(skill_slogan)){
                    if (skill_slogan.contains("**")){
                        skill_slogan = skill_slogan.replace("**","\n");
                    }
                }
                return skill_slogan;
            }

            public void setSkill_slogan(String skill_slogan) {
                this.skill_slogan = skill_slogan;
            }

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public List<SkillAccompanyTypeBean> getSkill_accompany_type() {
                return skill_accompany_type;
            }

            public void setSkill_accompany_type(List<SkillAccompanyTypeBean> skill_accompany_type) {
                this.skill_accompany_type = skill_accompany_type;
            }

            public List<SkillUnitBean> getSkill_unit() {
                return skill_unit;
            }

            public void setSkill_unit(List<SkillUnitBean> skill_unit) {
                this.skill_unit = skill_unit;
            }

            public static class SkillAccompanyTypeBean {
                /**
                 * id : 0
                 * name : 文字+语音条
                 */

                private String id;
                private String name;

                public String getId() {
                    return id;
                }

                public void setId(String id) {
                    this.id = id;
                }

                public String getName() {
                    return name;
                }

                public void setName(String name) {
                    this.name = name;
                }
            }

            public static class SkillUnitBean {
                /**
                 * skill_unit_id : 86
                 * skill_unit_skill_id : 26
                 * skill_unit_name : 1小时
                 */

                private String skill_unit_id;
                private String skill_unit_skill_id;
                private String skill_unit_name;

                public String getSkill_unit_id() {
                    return skill_unit_id;
                }

                public void setSkill_unit_id(String skill_unit_id) {
                    this.skill_unit_id = skill_unit_id;
                }

                public String getSkill_unit_skill_id() {
                    return skill_unit_skill_id;
                }

                public void setSkill_unit_skill_id(String skill_unit_skill_id) {
                    this.skill_unit_skill_id = skill_unit_skill_id;
                }

                public String getSkill_unit_name() {
                    return skill_unit_name;
                }

                public void setSkill_unit_name(String skill_unit_name) {
                    this.skill_unit_name = skill_unit_name;
                }
            }
        }
    }
}
