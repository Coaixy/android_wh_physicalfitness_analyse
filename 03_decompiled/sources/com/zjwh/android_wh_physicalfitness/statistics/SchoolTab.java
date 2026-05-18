package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/SchoolTab;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "SCHOOL_MESSAGE", "SCHOOL_BANNER_EXPOSURE", "SCHOOL_BANNER_CLICK", "SCHOOL_MENU", "SCHOOL_MENU_CLICK", "RE_TOPIC_EXPOSURE", "RE_TOPIC_CLICK", "HOME_SWITCH_RECOMMEND", "HOME_SWITCH_FOLLOWED", "SCHOOL_ARTICLE_SWITCH", "RE_DYNAMIC_EXPOSURE", "RE_DYNAMIC_CLICK", "FO_DYNAMIC_EXPOSURE", "FO_DYNAMIC_CLICK", "RE_USER_EXPOSURE", "RE_USER_CLICK", "ARTICLE_TAB_SWITCH", "ARTICLE_ITEM_EXPOSURE", "ARTICLE_ITEM_CLICK", "ARTICLE_ITEM_VIDEO_CLICK", "ARTICLE_ITEM_VIDEO_EXPOSURE", "ARTICLE_INTO", "ARTICLE_ITEM_VIDEO_DETAIL_CLICK", "MOMENT_SEND", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SchoolTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SchoolTab[] $VALUES;

    @NotNull
    private final String modelType;
    public static final SchoolTab SCHOOL_MESSAGE = new SchoolTab("SCHOOL_MESSAGE", 0, "message_button_click/inschool");
    public static final SchoolTab SCHOOL_BANNER_EXPOSURE = new SchoolTab("SCHOOL_BANNER_EXPOSURE", 1, TrackingItemId.ARTICLE_BANNER_EXPOSURE);
    public static final SchoolTab SCHOOL_BANNER_CLICK = new SchoolTab("SCHOOL_BANNER_CLICK", 2, TrackingItemId.ARTICLE_BANNER_CLICK);
    public static final SchoolTab SCHOOL_MENU = new SchoolTab("SCHOOL_MENU", 3, "quicklink_category_switch/inschool/");
    public static final SchoolTab SCHOOL_MENU_CLICK = new SchoolTab("SCHOOL_MENU_CLICK", 4, "quicklink_more_click/inschool/");
    public static final SchoolTab RE_TOPIC_EXPOSURE = new SchoolTab("RE_TOPIC_EXPOSURE", 5, TrackingItemId.RE_TOPIC_EXPOSURE);
    public static final SchoolTab RE_TOPIC_CLICK = new SchoolTab("RE_TOPIC_CLICK", 6, TrackingItemId.RE_TOPIC_CLICK);
    public static final SchoolTab HOME_SWITCH_RECOMMEND = new SchoolTab("HOME_SWITCH_RECOMMEND", 7, TrackingItemId.HOME_SWITCH_RECOMMEND);
    public static final SchoolTab HOME_SWITCH_FOLLOWED = new SchoolTab("HOME_SWITCH_FOLLOWED", 8, TrackingItemId.HOME_SWITCH_FOLLOWED);
    public static final SchoolTab SCHOOL_ARTICLE_SWITCH = new SchoolTab("SCHOOL_ARTICLE_SWITCH", 9, "article_button_click/inschool");
    public static final SchoolTab RE_DYNAMIC_EXPOSURE = new SchoolTab("RE_DYNAMIC_EXPOSURE", 10, TrackingItemId.RE_DYNAMIC_EXPOSURE);
    public static final SchoolTab RE_DYNAMIC_CLICK = new SchoolTab("RE_DYNAMIC_CLICK", 11, TrackingItemId.RE_DYNAMIC_CLICK);
    public static final SchoolTab FO_DYNAMIC_EXPOSURE = new SchoolTab("FO_DYNAMIC_EXPOSURE", 12, TrackingItemId.FO_DYNAMIC_EXPOSURE);
    public static final SchoolTab FO_DYNAMIC_CLICK = new SchoolTab("FO_DYNAMIC_CLICK", 13, TrackingItemId.FO_DYNAMIC_CLICK);
    public static final SchoolTab RE_USER_EXPOSURE = new SchoolTab("RE_USER_EXPOSURE", 14, TrackingItemId.RE_USER_EXPOSURE);
    public static final SchoolTab RE_USER_CLICK = new SchoolTab("RE_USER_CLICK", 15, TrackingItemId.RE_USER_CLICK);
    public static final SchoolTab ARTICLE_TAB_SWITCH = new SchoolTab("ARTICLE_TAB_SWITCH", 16, TrackingItemId.ARTICLE_TAB_SWITCH);
    public static final SchoolTab ARTICLE_ITEM_EXPOSURE = new SchoolTab("ARTICLE_ITEM_EXPOSURE", 17, TrackingItemId.ARTICLE_ITEM_EXPOSURE);
    public static final SchoolTab ARTICLE_ITEM_CLICK = new SchoolTab("ARTICLE_ITEM_CLICK", 18, TrackingItemId.ARTICLE_ITEM_CLICK);
    public static final SchoolTab ARTICLE_ITEM_VIDEO_CLICK = new SchoolTab("ARTICLE_ITEM_VIDEO_CLICK", 19, TrackingItemId.ARTICLE_ITEM_VIDEO_CLICK);
    public static final SchoolTab ARTICLE_ITEM_VIDEO_EXPOSURE = new SchoolTab("ARTICLE_ITEM_VIDEO_EXPOSURE", 20, TrackingItemId.ARTICLE_ITEM_VIDEO_EXPOSURE);
    public static final SchoolTab ARTICLE_INTO = new SchoolTab("ARTICLE_INTO", 21, TrackingItemId.ARTICLE_INTO);
    public static final SchoolTab ARTICLE_ITEM_VIDEO_DETAIL_CLICK = new SchoolTab("ARTICLE_ITEM_VIDEO_DETAIL_CLICK", 22, "article_video_detail_click/anecdote/");
    public static final SchoolTab MOMENT_SEND = new SchoolTab("MOMENT_SEND", 23, "moment_send_click/inschool");

    private static final /* synthetic */ SchoolTab[] $values() {
        return new SchoolTab[]{SCHOOL_MESSAGE, SCHOOL_BANNER_EXPOSURE, SCHOOL_BANNER_CLICK, SCHOOL_MENU, SCHOOL_MENU_CLICK, RE_TOPIC_EXPOSURE, RE_TOPIC_CLICK, HOME_SWITCH_RECOMMEND, HOME_SWITCH_FOLLOWED, SCHOOL_ARTICLE_SWITCH, RE_DYNAMIC_EXPOSURE, RE_DYNAMIC_CLICK, FO_DYNAMIC_EXPOSURE, FO_DYNAMIC_CLICK, RE_USER_EXPOSURE, RE_USER_CLICK, ARTICLE_TAB_SWITCH, ARTICLE_ITEM_EXPOSURE, ARTICLE_ITEM_CLICK, ARTICLE_ITEM_VIDEO_CLICK, ARTICLE_ITEM_VIDEO_EXPOSURE, ARTICLE_INTO, ARTICLE_ITEM_VIDEO_DETAIL_CLICK, MOMENT_SEND};
    }

    static {
        SchoolTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SchoolTab(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<SchoolTab> getEntries() {
        return $ENTRIES;
    }

    public static SchoolTab valueOf(String str) {
        return (SchoolTab) Enum.valueOf(SchoolTab.class, str);
    }

    public static SchoolTab[] values() {
        return (SchoolTab[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
