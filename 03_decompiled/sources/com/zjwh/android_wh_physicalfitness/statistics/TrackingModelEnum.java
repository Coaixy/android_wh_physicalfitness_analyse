package com.zjwh.android_wh_physicalfitness.statistics;

import com.igexin.sdk.PushConsts;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModelEnum;", "", "modelId", "", "items", "", "", "(Ljava/lang/String;IILjava/util/List;)V", "getItems", "()Ljava/util/List;", "getModelId", "()I", "BOTTOM_TAB", "SPORT_TYPE", "SPORT", "BADGE", "BARRAGE", "BANNER", "DIALOG", "MESSAGE", "SCHOOL_MENU", "TOPIC", "DYNAMIC", "ARTICLE", "ME", "AI_SPORT", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TrackingModelEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrackingModelEnum[] $VALUES;

    @NotNull
    private final List<String> items;
    private final int modelId;
    public static final TrackingModelEnum BOTTOM_TAB = new TrackingModelEnum("BOTTOM_TAB", 0, 10008, CollectionsKt.listOf((Object[]) new String[]{BottomTab.TAB_SPORT.getModelType(), BottomTab.TAB_PROGRESS_CLICK.getModelType(), BottomTab.TAB_ME.getModelType()}));
    public static final TrackingModelEnum SPORT_TYPE = new TrackingModelEnum("SPORT_TYPE", 1, 10001, CollectionsKt.emptyList());
    public static final TrackingModelEnum SPORT = new TrackingModelEnum("SPORT", 2, 10013, CollectionsKt.emptyList());
    public static final TrackingModelEnum BADGE = new TrackingModelEnum("BADGE", 3, 10014, CollectionsKt.emptyList());
    public static final TrackingModelEnum BARRAGE = new TrackingModelEnum("BARRAGE", 4, PushConsts.ACTION_POPUP_SHOW, CollectionsKt.emptyList());
    public static final TrackingModelEnum BANNER = new TrackingModelEnum("BANNER", 5, 10002, CollectionsKt.listOf((Object[]) new String[]{SchoolTab.SCHOOL_BANNER_EXPOSURE.getModelType(), SchoolTab.SCHOOL_BANNER_CLICK.getModelType()}));
    public static final TrackingModelEnum DIALOG = new TrackingModelEnum("DIALOG", 6, 10006, CollectionsKt.emptyList());
    public static final TrackingModelEnum MESSAGE = new TrackingModelEnum("MESSAGE", 7, 10007, CollectionsKt.listOf((Object[]) new String[]{SchoolTab.SCHOOL_MESSAGE.getModelType(), MeTab.MINE_MESSAGE.getModelType()}));
    public static final TrackingModelEnum SCHOOL_MENU = new TrackingModelEnum("SCHOOL_MENU", 8, TrackingModelId.SCHOOL_MENU, CollectionsKt.listOf((Object[]) new String[]{SchoolTab.SCHOOL_MENU.getModelType(), SchoolTab.SCHOOL_MENU_CLICK.getModelType()}));
    public static final TrackingModelEnum TOPIC = new TrackingModelEnum("TOPIC", 9, 10004, CollectionsKt.listOf((Object[]) new String[]{SchoolTab.RE_TOPIC_EXPOSURE.getModelType(), SchoolTab.RE_TOPIC_CLICK.getModelType(), MeTab.ME_DYNAMIC_TOP_COLLECTION_EXPOSURE.getModelType(), MeTab.ME_DYNAMIC_TOP_COLLECTION_CLICK.getModelType()}));
    public static final TrackingModelEnum DYNAMIC = new TrackingModelEnum("DYNAMIC", 10, 10005, CollectionsKt.listOf((Object[]) new String[]{SchoolTab.HOME_SWITCH_RECOMMEND.getModelType(), SchoolTab.HOME_SWITCH_FOLLOWED.getModelType(), SchoolTab.RE_DYNAMIC_EXPOSURE.getModelType(), SchoolTab.RE_DYNAMIC_CLICK.getModelType(), SchoolTab.FO_DYNAMIC_EXPOSURE.getModelType(), SchoolTab.FO_DYNAMIC_CLICK.getModelType(), SchoolTab.RE_USER_EXPOSURE.getModelType(), SchoolTab.RE_USER_CLICK.getModelType(), SchoolTab.MOMENT_SEND.getModelType(), MeTab.FO_DYNAMIC_PERSONALPAGE.getModelType(), MeTab.FO_DYNAMIC_FO_DYNAMIC_CLICK.getModelType(), MeTab.FO_DYNAMIC_COLLECTION_CLICK.getModelType(), MeTab.FO_DYNAMIC_TOPICDETAIL_CLICK.getModelType(), MeTab.FO_DYNAMIC_COLLECTION.getModelType(), MeTab.FO_DYNAMIC_TOPICDETAIL.getModelType()}));
    public static final TrackingModelEnum ARTICLE = new TrackingModelEnum("ARTICLE", 11, 10003, CollectionsKt.listOf((Object[]) new String[]{SchoolTab.SCHOOL_ARTICLE_SWITCH.getModelType(), SchoolTab.ARTICLE_TAB_SWITCH.getModelType(), SchoolTab.ARTICLE_ITEM_EXPOSURE.getModelType(), SchoolTab.ARTICLE_ITEM_CLICK.getModelType(), SchoolTab.ARTICLE_ITEM_VIDEO_CLICK.getModelType(), SchoolTab.ARTICLE_ITEM_VIDEO_EXPOSURE.getModelType(), SchoolTab.ARTICLE_INTO.getModelType(), SchoolTab.ARTICLE_ITEM_VIDEO_DETAIL_CLICK.getModelType(), MeTab.ME_DYNAMIC_TOPICDETAIL_EXPOSURE.getModelType(), MeTab.ME_DYNAMIC_TOPICDETAIL_CLICK.getModelType()}));
    public static final TrackingModelEnum ME = new TrackingModelEnum("ME", 12, TrackingModelId.ME, CollectionsKt.listOf((Object[]) new String[]{MeTab.ME_QRCODE.getModelType(), MeTab.ME_SETTING.getModelType(), MeTab.ME_SCAN_CODE.getModelType(), MeTab.ME_CHAR_ACTOR_DOWN.getModelType(), MeTab.ME_AVATAR_CLICK.getModelType(), MeTab.ME_SIGN_CLICK.getModelType(), MeTab.ME_FANS_NUM_CLICK.getModelType(), MeTab.ME_FOLLOW_CLICK.getModelType(), MeTab.ME_EDIT_USER_CLICK.getModelType(), MeTab.ME_SPORT_RECORD_CLICK.getModelType(), MeTab.ME_DYNAMIC_LICK.getModelType(), MeTab.ME_COLLECT_DYNAMIC_CLICK.getModelType(), MeTab.ME_DETAL_CLICK.getModelType(), MeTab.VIP_ENTRANCE_CLICK.getModelType(), MeTab.ME_VIP_ENTRANCE_CLICK.getModelType()}));
    public static final TrackingModelEnum AI_SPORT = new TrackingModelEnum("AI_SPORT", 13, 10012, CollectionsKt.listOf((Object[]) new String[]{AiSport.AI_SPORT_LIST_ITEM.getModelType(), AiSport.AI_SPORT_DETAIL_TIMING.getModelType(), AiSport.AI_SPORT_DETAIL_COUNT.getModelType(), AiSport.AI_SPORT_DETAIL_UNLIMITED.getModelType(), AiSport.AI_SPORT_DETAIL_START.getModelType(), AiSport.AI_SPORT_REPORT_SHARE.getModelType()}));

    private static final /* synthetic */ TrackingModelEnum[] $values() {
        return new TrackingModelEnum[]{BOTTOM_TAB, SPORT_TYPE, SPORT, BADGE, BARRAGE, BANNER, DIALOG, MESSAGE, SCHOOL_MENU, TOPIC, DYNAMIC, ARTICLE, ME, AI_SPORT};
    }

    static {
        TrackingModelEnum[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TrackingModelEnum(String str, int i, int i2, List list) {
        this.modelId = i2;
        this.items = list;
    }

    @NotNull
    public static EnumEntries<TrackingModelEnum> getEntries() {
        return $ENTRIES;
    }

    public static TrackingModelEnum valueOf(String str) {
        return (TrackingModelEnum) Enum.valueOf(TrackingModelEnum.class, str);
    }

    public static TrackingModelEnum[] values() {
        return (TrackingModelEnum[]) $VALUES.clone();
    }

    @NotNull
    public final List<String> getItems() {
        return this.items;
    }

    public final int getModelId() {
        return this.modelId;
    }
}
