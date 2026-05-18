package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/MeTab;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "ME_EXPOSURE", "ME_BANNER_EXPOSURE", "ME_BANNER_CLICK", "ME_AVATAR_CLICK", "ME_USER_INFO_CLICK", "ME_VIP_ENTRANCE_CLICK", "ME_USER_INFO_SIGNATURE_CLICK", "ME_QRCODE", "ME_SETTING", "ME_SCAN_CODE", "MINE_MESSAGE", "ME_CHAR_ACTOR_DOWN", "ME_SIGN_CLICK", "ME_FANS_NUM_CLICK", "ME_FOLLOW_CLICK", "ME_VITALITY_CLICK", "ME_EDIT_USER_CLICK", "ME_SPORT_RECORD_CLICK", "ME_DYNAMIC_LICK", "ME_COLLECT_DYNAMIC_CLICK", "FO_DYNAMIC_PERSONALPAGE", "FO_DYNAMIC_FO_DYNAMIC_CLICK", "FO_DYNAMIC_COLLECTION_CLICK", "FO_DYNAMIC_TOPICDETAIL_CLICK", "FO_DYNAMIC_COLLECTION", "FO_DYNAMIC_TOPICDETAIL", "ME_DYNAMIC_TOP_COLLECTION_EXPOSURE", "ME_DYNAMIC_TOP_COLLECTION_CLICK", "ME_DYNAMIC_TOPICDETAIL_EXPOSURE", "ME_DYNAMIC_TOPICDETAIL_CLICK", "ME_DETAL_CLICK", "VIP_ENTRANCE_CLICK", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MeTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MeTab[] $VALUES;

    @NotNull
    private final String modelType;
    public static final MeTab ME_EXPOSURE = new MeTab("ME_EXPOSURE", 0, "My_page_exposure");
    public static final MeTab ME_BANNER_EXPOSURE = new MeTab("ME_BANNER_EXPOSURE", 1, "Exposure_of_sports_page_banner/");
    public static final MeTab ME_BANNER_CLICK = new MeTab("ME_BANNER_CLICK", 2, "Click_volume_of_sports_page_banner/");
    public static final MeTab ME_AVATAR_CLICK = new MeTab("ME_AVATAR_CLICK", 3, "Click_volume_of_My_page_avatar");
    public static final MeTab ME_USER_INFO_CLICK = new MeTab("ME_USER_INFO_CLICK", 4, "Click_volume_of_My_page_Personal_Homepage");
    public static final MeTab ME_VIP_ENTRANCE_CLICK = new MeTab("ME_VIP_ENTRANCE_CLICK", 5, "Click_volume_of_My_page_VIP");
    public static final MeTab ME_USER_INFO_SIGNATURE_CLICK = new MeTab("ME_USER_INFO_SIGNATURE_CLICK", 6, "Click_volume_of_My_page_Signature");
    public static final MeTab ME_QRCODE = new MeTab("ME_QRCODE", 7, "QRcode_click/mine");
    public static final MeTab ME_SETTING = new MeTab("ME_SETTING", 8, "QRcode_click/mine");
    public static final MeTab ME_SCAN_CODE = new MeTab("ME_SCAN_CODE", 9, "QRcode_scan/mine");
    public static final MeTab MINE_MESSAGE = new MeTab("MINE_MESSAGE", 10, TrackingItemId.MINE_MESSAGE);
    public static final MeTab ME_CHAR_ACTOR_DOWN = new MeTab("ME_CHAR_ACTOR_DOWN", 11, "charactor_slip/mine");
    public static final MeTab ME_SIGN_CLICK = new MeTab("ME_SIGN_CLICK", 12, "whatsup_click/mine");
    public static final MeTab ME_FANS_NUM_CLICK = new MeTab("ME_FANS_NUM_CLICK", 13, "followed_count_click/mine");
    public static final MeTab ME_FOLLOW_CLICK = new MeTab("ME_FOLLOW_CLICK", 14, "follow_count_click/mine");
    public static final MeTab ME_VITALITY_CLICK = new MeTab("ME_VITALITY_CLICK", 15, "vitality_click/mine");
    public static final MeTab ME_EDIT_USER_CLICK = new MeTab("ME_EDIT_USER_CLICK", 16, "edit_profile_click/mine");
    public static final MeTab ME_SPORT_RECORD_CLICK = new MeTab("ME_SPORT_RECORD_CLICK", 17, "sport_record_click/mine");
    public static final MeTab ME_DYNAMIC_LICK = new MeTab("ME_DYNAMIC_LICK", 18, "moment_click/mine");
    public static final MeTab ME_COLLECT_DYNAMIC_CLICK = new MeTab("ME_COLLECT_DYNAMIC_CLICK", 19, "collect_click/mine");
    public static final MeTab FO_DYNAMIC_PERSONALPAGE = new MeTab("FO_DYNAMIC_PERSONALPAGE", 20, TrackingItemId.FO_DYNAMIC_PERSONALPAGE);
    public static final MeTab FO_DYNAMIC_FO_DYNAMIC_CLICK = new MeTab("FO_DYNAMIC_FO_DYNAMIC_CLICK", 21, TrackingItemId.FO_DYNAMIC_FO_DYNAMIC_CLICK);
    public static final MeTab FO_DYNAMIC_COLLECTION_CLICK = new MeTab("FO_DYNAMIC_COLLECTION_CLICK", 22, TrackingItemId.FO_DYNAMIC_COLLECTION_CLICK);
    public static final MeTab FO_DYNAMIC_TOPICDETAIL_CLICK = new MeTab("FO_DYNAMIC_TOPICDETAIL_CLICK", 23, TrackingItemId.FO_DYNAMIC_TOPICDETAIL_CLICK);
    public static final MeTab FO_DYNAMIC_COLLECTION = new MeTab("FO_DYNAMIC_COLLECTION", 24, TrackingItemId.FO_DYNAMIC_COLLECTION);
    public static final MeTab FO_DYNAMIC_TOPICDETAIL = new MeTab("FO_DYNAMIC_TOPICDETAIL", 25, TrackingItemId.FO_DYNAMIC_TOPICDETAIL);
    public static final MeTab ME_DYNAMIC_TOP_COLLECTION_EXPOSURE = new MeTab("ME_DYNAMIC_TOP_COLLECTION_EXPOSURE", 26, "topic_exposure/mine_collect/");
    public static final MeTab ME_DYNAMIC_TOP_COLLECTION_CLICK = new MeTab("ME_DYNAMIC_TOP_COLLECTION_CLICK", 27, "topic_exposure/mine_collect/");
    public static final MeTab ME_DYNAMIC_TOPICDETAIL_EXPOSURE = new MeTab("ME_DYNAMIC_TOPICDETAIL_EXPOSURE", 28, "article_exposure/mine_collect/");
    public static final MeTab ME_DYNAMIC_TOPICDETAIL_CLICK = new MeTab("ME_DYNAMIC_TOPICDETAIL_CLICK", 29, "article_click/mine_collect");
    public static final MeTab ME_DETAL_CLICK = new MeTab("ME_DETAL_CLICK", 30, "medal_click/mine");
    public static final MeTab VIP_ENTRANCE_CLICK = new MeTab("VIP_ENTRANCE_CLICK", 31, "VIP_entrance_click/customize");

    private static final /* synthetic */ MeTab[] $values() {
        return new MeTab[]{ME_EXPOSURE, ME_BANNER_EXPOSURE, ME_BANNER_CLICK, ME_AVATAR_CLICK, ME_USER_INFO_CLICK, ME_VIP_ENTRANCE_CLICK, ME_USER_INFO_SIGNATURE_CLICK, ME_QRCODE, ME_SETTING, ME_SCAN_CODE, MINE_MESSAGE, ME_CHAR_ACTOR_DOWN, ME_SIGN_CLICK, ME_FANS_NUM_CLICK, ME_FOLLOW_CLICK, ME_VITALITY_CLICK, ME_EDIT_USER_CLICK, ME_SPORT_RECORD_CLICK, ME_DYNAMIC_LICK, ME_COLLECT_DYNAMIC_CLICK, FO_DYNAMIC_PERSONALPAGE, FO_DYNAMIC_FO_DYNAMIC_CLICK, FO_DYNAMIC_COLLECTION_CLICK, FO_DYNAMIC_TOPICDETAIL_CLICK, FO_DYNAMIC_COLLECTION, FO_DYNAMIC_TOPICDETAIL, ME_DYNAMIC_TOP_COLLECTION_EXPOSURE, ME_DYNAMIC_TOP_COLLECTION_CLICK, ME_DYNAMIC_TOPICDETAIL_EXPOSURE, ME_DYNAMIC_TOPICDETAIL_CLICK, ME_DETAL_CLICK, VIP_ENTRANCE_CLICK};
    }

    static {
        MeTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MeTab(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<MeTab> getEntries() {
        return $ENTRIES;
    }

    public static MeTab valueOf(String str) {
        return (MeTab) Enum.valueOf(MeTab.class, str);
    }

    public static MeTab[] values() {
        return (MeTab[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
