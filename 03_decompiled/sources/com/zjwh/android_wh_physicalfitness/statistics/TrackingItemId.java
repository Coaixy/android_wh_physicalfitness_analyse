package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b`\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0001J\u000e\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0001J\u000e\u0010`\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0001J\u000e\u0010a\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0001J\u000e\u0010b\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0001J\u000e\u0010c\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingItemId;", "", "()V", "ACTIVITY_DIALOG_CLICK", "", "ACTIVITY_DIALOG_EXPOSURE", "ARTICLE_BANNER_CLICK", "ARTICLE_BANNER_EXPOSURE", "ARTICLE_INTO", "ARTICLE_ITEM_CLICK", "ARTICLE_ITEM_EXPOSURE", "ARTICLE_ITEM_VIDEO_CLICK", "ARTICLE_ITEM_VIDEO_DETAIL_CLICK", "ARTICLE_ITEM_VIDEO_EXPOSURE", "ARTICLE_TAB_SWITCH", "BADGE_MEDAL_CLICK", "BADGE_MEDAL_EXPOSURE", "BADGE_MEDAL_HOME_CLICK", "CREDIT_CLICK", "DIALOG_MEDAL_CLICK", "DIALOG_MEDAL_EXPOSURE", "DUE_CLICK", "DUE_CREATION_CLICK", "FLOATING_BUTTON", "FO_DYNAMIC_CLICK", "FO_DYNAMIC_COLLECTION", "FO_DYNAMIC_COLLECTION_CLICK", "FO_DYNAMIC_EXPOSURE", "FO_DYNAMIC_FO_DYNAMIC_CLICK", "FO_DYNAMIC_PERSONALPAGE", "FO_DYNAMIC_SLIDE", "FO_DYNAMIC_TOPICDETAIL", "FO_DYNAMIC_TOPICDETAIL_CLICK", "FREEDOM_CLICK", "FREEDOM_START_CLICK", "HOME_AD_CLICK", "HOME_AD_CLICK_HOST", "HOME_AD_CLICK_REVERSE", "HOME_AD_EXPOSURE", "HOME_AD_EXPOSURE_HOST", "HOME_AD_EXPOSURE_REVERSE", "HOME_AD_REQUEST", "HOME_AD_REQUEST_HOST", "HOME_AD_REQUEST_REVERSE", "HOME_BANNER_CLICK_TOPIC", "HOME_DIALOG_CLICK", "HOME_DIALOG_EXPOSURE", "HOME_EXPOSURE", "HOME_EXPOSURE_HOST", "HOME_MESSAGE", "HOME_SWITCH_FOLLOWED", "HOME_SWITCH_RECOMMEND", "IMAGE_CLICK", "IMAGE_CLOSE", "IMAGE_EXPOSURE", "INDOOR_CLICK", "MAIN_TAB_ARTICLE", "MAIN_TAB_DYNAMIC", "MAIN_TAB_MINE", "MAIN_TAB_MOVIE", "MAIN_TAB_RUN", "MAIN_TAB_SCHOOL", "MINE_MENU_CLICK", "MINE_MESSAGE", "NAVIGATION_BUTTON", "RE_DYNAMIC_CLICK", "RE_DYNAMIC_EXPOSURE", "RE_TOPIC_CLICK", "RE_TOPIC_EXPOSURE", "RE_USER_CLICK", "RE_USER_EXPOSURE", "RUN_CLICK", "RUN_RECORD_ACTIVITY_CLICK", "RUN_RECORD_ACTIVITY_EXPOSURE", "RUN_RECORD_CLICK", "RUN_RECORD_EXPOSURE", "RUN_RECORD_REQUEST", "RUN_START_CLICK", "SPLASH_ACTIVITY_EXPOSURE", "SPLASH_ACTIVITY_HOST_EXPOSURE", "SPLASH_CLICK", "SPLASH_EXPOSURE", "SPLASH_HOST_CLICK", "SPLASH_HOST_EXPOSURE", "SPLASH_HOST_REQUEST", "SPLASH_REQUEST", "SPORT_AI_CLICK", "SPORT_BANNER_CLICK", "SPORT_COURSE", "SPORT_RECORD", "SPORT_RULE", "SPORT_RUN_KING", "SPORT_SCHOOL_CLICK", "aiSportDetail", "id", "aiSportDetailTiming", "aiSportListItem", "aiSportModeDialogCallStart", "aiSportReportShare", "aiSportStartCall", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TrackingItemId {

    @NotNull
    public static final String ACTIVITY_DIALOG_CLICK = "dialog_prize_click/run_detail_activity/";

    @NotNull
    public static final String ACTIVITY_DIALOG_EXPOSURE = "dialog_prize_exposure/run_detail_activity/";

    @NotNull
    public static final String ARTICLE_BANNER_CLICK = "banner_click/inschool/";

    @NotNull
    public static final String ARTICLE_BANNER_EXPOSURE = "banner_exposure/inschool/";

    @NotNull
    public static final String ARTICLE_INTO = "article_detail_click/anecdote/";

    @NotNull
    public static final String ARTICLE_ITEM_CLICK = "article_click/inschool/";

    @NotNull
    public static final String ARTICLE_ITEM_EXPOSURE = "article_exposure/inschool/";

    @NotNull
    public static final String ARTICLE_ITEM_VIDEO_CLICK = "article_video_click/inschool/";

    @NotNull
    public static final String ARTICLE_ITEM_VIDEO_DETAIL_CLICK = "article_video_detail_click/anecdote";

    @NotNull
    public static final String ARTICLE_ITEM_VIDEO_EXPOSURE = "article_video_exposure/inschool/";

    @NotNull
    public static final String ARTICLE_TAB_SWITCH = "article_category_switch/inschool/";

    @NotNull
    public static final String BADGE_MEDAL_CLICK = "medal_record_detail_click/";

    @NotNull
    public static final String BADGE_MEDAL_EXPOSURE = "medal_record_detail_exposure/";

    @NotNull
    public static final String BADGE_MEDAL_HOME_CLICK = "medal_image_click";

    @NotNull
    public static final String CREDIT_CLICK = "sport_score_click/home";

    @NotNull
    public static final String DIALOG_MEDAL_CLICK = "dialog_medal_click/";

    @NotNull
    public static final String DIALOG_MEDAL_EXPOSURE = "dialog_medal_exposure/";

    @NotNull
    public static final String DUE_CLICK = "sport_together_click/home";

    @NotNull
    public static final String DUE_CREATION_CLICK = "sport_together_click/run_detail";

    @NotNull
    public static final String FLOATING_BUTTON = "floating_click/home/";

    @NotNull
    public static final String FO_DYNAMIC_CLICK = "moment_click/moment_followed/";

    @NotNull
    public static final String FO_DYNAMIC_COLLECTION = "moment_exposure/mine_collect/";

    @NotNull
    public static final String FO_DYNAMIC_COLLECTION_CLICK = "moment_click/mine_collect/";

    @NotNull
    public static final String FO_DYNAMIC_EXPOSURE = "moment_exposure/moment_followed/";

    @NotNull
    public static final String FO_DYNAMIC_FO_DYNAMIC_CLICK = "moment_click/personalpage/";

    @NotNull
    public static final String FO_DYNAMIC_PERSONALPAGE = "moment_exposure/personalpage/";

    @NotNull
    public static final String FO_DYNAMIC_SLIDE = "moment_exposure/moment_detail/";

    @NotNull
    public static final String FO_DYNAMIC_TOPICDETAIL = "moment_exposure/topicdetail/";

    @NotNull
    public static final String FO_DYNAMIC_TOPICDETAIL_CLICK = "moment_click/topicdetail/";

    @NotNull
    public static final String FREEDOM_CLICK = "sport_freedom_click/home";

    @NotNull
    public static final String FREEDOM_START_CLICK = "sport_freedom_slip/run_detail";

    @NotNull
    public static final String HOME_AD_CLICK = "ad_interstitial_click/home/";

    @NotNull
    public static final String HOME_AD_CLICK_HOST = "ad_interstitial_host_click/home/";

    @NotNull
    public static final String HOME_AD_CLICK_REVERSE = "ad_interstitial_reverse_click/home/";

    @NotNull
    public static final String HOME_AD_EXPOSURE = "ad_interstitial_exposure/home/";

    @NotNull
    public static final String HOME_AD_EXPOSURE_HOST = "ad_interstitial_host_exposure/home/";

    @NotNull
    public static final String HOME_AD_EXPOSURE_REVERSE = "ad_interstitial_reverse_exposure/home/";

    @NotNull
    public static final String HOME_AD_REQUEST = "ad_interstitial_request/home/";

    @NotNull
    public static final String HOME_AD_REQUEST_HOST = "ad_interstitial_host_request/home/";

    @NotNull
    public static final String HOME_AD_REQUEST_REVERSE = "ad_interstitial_reverse_request/home/";

    @NotNull
    public static final String HOME_BANNER_CLICK_TOPIC = "banner_click/home_topic/";

    @NotNull
    public static final String HOME_DIALOG_CLICK = "dialog_global_click/home/";

    @NotNull
    public static final String HOME_DIALOG_EXPOSURE = "dialog_global_exposure/home/";

    @NotNull
    public static final String HOME_EXPOSURE = "home_exposure/home";

    @NotNull
    public static final String HOME_EXPOSURE_HOST = "home_exposure_host/home";

    @NotNull
    public static final String HOME_MESSAGE = "entry_click/home";

    @NotNull
    public static final String HOME_SWITCH_FOLLOWED = "followed_switch/home";

    @NotNull
    public static final String HOME_SWITCH_RECOMMEND = "recmd_switch/home";

    @NotNull
    public static final String IMAGE_CLICK = "image_click/launch/";

    @NotNull
    public static final String IMAGE_CLOSE = "image_close/launch/";

    @NotNull
    public static final String IMAGE_EXPOSURE = "image_exposure/launch/";

    @NotNull
    public static final String INDOOR_CLICK = "sport_indoor_click/home";

    @NotNull
    public static final TrackingItemId INSTANCE = new TrackingItemId();

    @NotNull
    public static final String MAIN_TAB_ARTICLE = "anecdote_click/tab";

    @NotNull
    public static final String MAIN_TAB_DYNAMIC = "monent_click/tab";

    @NotNull
    public static final String MAIN_TAB_MINE = "mine_click/tab";

    @NotNull
    public static final String MAIN_TAB_MOVIE = "movie_click/tab";

    @NotNull
    public static final String MAIN_TAB_RUN = "run_click/tab";

    @NotNull
    public static final String MAIN_TAB_SCHOOL = "inschool_click/tab";

    @NotNull
    public static final String MINE_MENU_CLICK = "dynamic_menu_click/mine/";

    @NotNull
    public static final String MINE_MESSAGE = "entry_click/mine";

    @NotNull
    public static final String NAVIGATION_BUTTON = "navigation_button_click/home/";

    @NotNull
    public static final String RE_DYNAMIC_CLICK = "moment_click/moment_recmd/";

    @NotNull
    public static final String RE_DYNAMIC_EXPOSURE = "moment_exposure/moment_recmd/";

    @NotNull
    public static final String RE_TOPIC_CLICK = "topic_recmd_click/moment/";

    @NotNull
    public static final String RE_TOPIC_EXPOSURE = "topic_recmd_exposure/home/";

    @NotNull
    public static final String RE_USER_CLICK = "user_click/recmd/";

    @NotNull
    public static final String RE_USER_EXPOSURE = "user_exposure/recmd/";

    @NotNull
    public static final String RUN_CLICK = "sport_run_click/home";

    @NotNull
    public static final String RUN_RECORD_ACTIVITY_CLICK = "banner_click/run_detail_activity/";

    @NotNull
    public static final String RUN_RECORD_ACTIVITY_EXPOSURE = "banner_exposure/run_detail_activity/";

    @NotNull
    public static final String RUN_RECORD_CLICK = "ad_interstitial_click/run_record_detail/";

    @NotNull
    public static final String RUN_RECORD_EXPOSURE = "ad_interstitial_exposure/run_record_detail/";

    @NotNull
    public static final String RUN_RECORD_REQUEST = "ad_interstitial_request/run_record_detail/";

    @NotNull
    public static final String RUN_START_CLICK = "sport_score_slip/run_detail";

    @NotNull
    public static final String SPLASH_ACTIVITY_EXPOSURE = "splash_activity_exposure/launch/";

    @NotNull
    public static final String SPLASH_ACTIVITY_HOST_EXPOSURE = "splash_activity_host_exposure/launch/";

    @NotNull
    public static final String SPLASH_CLICK = "ad_splash_click/launch/";

    @NotNull
    public static final String SPLASH_EXPOSURE = "ad_splash_exposure/launch/";

    @NotNull
    public static final String SPLASH_HOST_CLICK = "ad_splash_host_click/launch/";

    @NotNull
    public static final String SPLASH_HOST_EXPOSURE = "ad_splash_host_exposure/launch/";

    @NotNull
    public static final String SPLASH_HOST_REQUEST = "ad_splash_host_request/launch/";

    @NotNull
    public static final String SPLASH_REQUEST = "ad_splash_request/launch/";

    @NotNull
    public static final String SPORT_AI_CLICK = "sport_AI_click/home";

    @NotNull
    public static final String SPORT_BANNER_CLICK = "runrecord_click/home";

    @NotNull
    public static final String SPORT_COURSE = "course_click/home";

    @NotNull
    public static final String SPORT_RECORD = "sportrecord_click/home";

    @NotNull
    public static final String SPORT_RULE = "sportrule_click/home";

    @NotNull
    public static final String SPORT_RUN_KING = "ranking_click/home";

    @NotNull
    public static final String SPORT_SCHOOL_CLICK = "campus_click/home";

    private TrackingItemId() {
    }

    @NotNull
    public final String aiSportDetail(@NotNull Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "AIsport_record_click/AIsport_detail/" + id;
    }

    @NotNull
    public final String aiSportDetailTiming(@NotNull Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "AIsport_timing_click/AIsport_detail/" + id;
    }

    @NotNull
    public final String aiSportListItem(@NotNull Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "AIsport_click/AIsport_listing/" + id;
    }

    @NotNull
    public final String aiSportModeDialogCallStart(@NotNull Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "AIsport_start_click/AIsport_model_choose/" + id;
    }

    @NotNull
    public final String aiSportReportShare(@NotNull Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "AIsport_share_click/AIsport_report/" + id;
    }

    @NotNull
    public final String aiSportStartCall(@NotNull Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "AIsport_start_click/AIsport_detail/" + id;
    }
}
