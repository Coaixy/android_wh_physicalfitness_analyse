package com.zjwh.android_wh_physicalfitness.statistics;

import android.content.Context;
import android.util.ArrayMap;
import com.getui.gs.sdk.GsManager;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class UMengHelper {

    public interface UMengEventId {
        public static final String ACTIVITY = "activity";
        public static final String ADVERT = "mobile_advert";
        public static final String AI_VIDEO_COMPRESS = "ai_video_compress";
        public static final String APP_AD_SPLASH = "app_ad_splash";
        public static final String APP_DSP_AD = "APP_DSP_ad";
        public static final String APP_START = "APP_start";
        public static final String ARTICLE = "article";
        public static final String CLICK_GO_BUTTON = "Click_go_button";
        public static final String CLICK_LOCATION_BUTTON = "Click_location_button";
        public static final String CLICK_REFRESH_BUTTON = "Click_refresh_button";
        public static final String CLICK_RUN_SHARE = "Click_run_share";
        public static final String CLICK_TARGET_BUTTON = "Click_target_button";
        public static final String CLICK_WARMUP_BUTTON = "Click_warmup_button";
        public static final String DTRECORD = "dtrecord";
        public static final String DWREWARD = "dwreward";
        public static final String FBicon = "FBicon";
        public static final String FLOATING_CLICK = "Floating_click";
        public static final String FLOATING_IMAGE = "Floating_image";
        public static final String MYREWARD = "myreward";
        public static final String PBJLbanner = "PBJLbanner";
        public static final String REWARDBUTTON = "rewardbutton";
        public static final String SHANP = "shanp";
        public static final String SPORTS_COURSE = "sports_course";
        public static final String SPORT_ERROR = "sport_error";
        public static final String SQ_BANNER = "SQbanner";
        public static final String STAY_TIME_STATISTICS = "stay_time_statistics";
        public static final String SYLive = "SYLive";
        public static final String SYPromote = "SYPromote";
        public static final String SYWelfare = "SYWelfare";
        public static final String SYactivity = "SYactivity";
        public static final String SYbanner = "SYbanner";
        public static final String SYtopic = "SYtopic";
        public static final String TANK = "tank";
        public static final String TOPIC = "topic";
    }

    public interface UMengKey {
        public static final String AD = "ad";
        public static final String APP_SHANP_JUMP = "APP_shanp_jump";
        public static final String APP_START = "app_start";
        public static final String APP_START_INPUT = "APP_start_input";
        public static final String ARTICLE = "article";
        public static final String CHANNEL = "channel";
        public static final String CITY_LOCATION = "city_location";
        public static final String CLICK_PLACE = "clickplace";
        public static final String COLD_START = "cold_start";
        public static final String HOT_START = "hot_start";
        public static final String INFORMATION_START = "information_start";
        public static final String INTERNET_COLD_START = "Internet_cold_start";
        public static final String OTHER = "other";
        public static final String PB = "PB";
        public static final String QR_CODE = "qr_code";
        public static final String RUN_MODEL = "run_mode";
        public static final String SQ = "SQ";
        public static final String SY = "SY";
        public static final String TEMPLATE_ID = "template_id";
        public static final String WD = "WD";
    }

    public interface UMengRunShareChannel {
        public static final String LOCAL = "local";
        public static final String QQ = "qq";
        public static final String QQ_ZONE = "qq_zone";
        public static final String WECHAT = "wechat";
        public static final String WECHAT_MOMENTS = "wechat_moments";
    }

    public interface UMengValue {
        public static final String AD_HOT = "Ad_hot";
        public static final String APP_COLD = "App_cold";
        public static final String APP_COLD_START = "ad_cold_start";
        public static final String APP_HOT = "App_hot";
        public static final String APP_HOT_START = "ad_hot_start";
        public static final String BUTTON_EXPOSURE_FALSE = "Button_exposure_NO";
        public static final String BUTTON_EXPOSURE_OK = "Button_exposure_OK";
        public static final String CLICK = "click";
        public static final String CLOSE = "close";
        public static final String COLD_START = "cold_start";
        public static final String EXPOSURE = "exposure";
        public static final String IMAGE_ID_FALSE = "image_ID_FALSE";
        public static final String IMAGE_ID_OK = "image_ID_OK";
        public static final String JUMP = "jump";
        public static final String PB_BANNER = "PB_banner_";
        public static final String PB_TANK = "PB_tank_";
        public static final String RANK_BANNER = "rank_banner_";
        public static final String RBUTTON = "rbutton";
        public static final String REQUEST = "request";
        public static final String SQ_DT = "SQ_DT_";
        public static final String SQ_HT = "SQ_HT_";
        public static final String SQ_HT_DT = "SQ_HT_DT_";
        public static final String SQ_WZ = "SQ_WZ_";
        public static final String START = "start";
        public static final String SY_TANK = "SY_tank_";
        public static final String WD_DT = "WD_DT_";
        public static final String WD_PB_BANNER = "WD_PB_banner_";
    }

    public static JSONObject getJsonObject(String key, Object type) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(key, type);
        return jSONObject;
    }

    private static Map<String, String> getMap(String key, String type) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(key, type);
        return arrayMap;
    }

    public static void uMengEvent(Context context, String eventId, String value) {
        uMengEvent(context, eventId, UMengKey.CLICK_PLACE, value);
    }

    public static void uMengEvent(Context context, String eventId, String key, String value) {
        if (((Boolean) SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE)).booleanValue()) {
            try {
                GsManager.getInstance().onEvent(eventId, getJsonObject(key, value));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static void uMengEvent(Context context, String eventId, String key, int value) {
        if (((Boolean) SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE)).booleanValue()) {
            try {
                GsManager.getInstance().onEvent(eventId, getJsonObject(key, Integer.valueOf(value)));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static void uMengEvent(Context context, String eventId, JSONObject jsonObject) {
        if (((Boolean) SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE)).booleanValue()) {
            GsManager.getInstance().onEvent(eventId, jsonObject);
        }
    }
}
