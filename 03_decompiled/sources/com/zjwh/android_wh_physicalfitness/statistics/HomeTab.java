package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/HomeTab;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "HOME_EXPOSURE", "HOME_WEEK_CLICK", "HOME_WEEK_SHARE", "HOME_WEEK_GENERATED", "HOME_WEEK_ALL_CLICK", "HOME_WEEK_UPDATE_CLICK", "HOME_BANNER_EXPOSURE", "HOME_BANNER_CLICK", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeTab[] $VALUES;

    @NotNull
    private final String modelType;
    public static final HomeTab HOME_EXPOSURE = new HomeTab("HOME_EXPOSURE", 0, "Progress_page_exposure");
    public static final HomeTab HOME_WEEK_CLICK = new HomeTab("HOME_WEEK_CLICK", 1, "Weekly_Report_Entrance");
    public static final HomeTab HOME_WEEK_SHARE = new HomeTab("HOME_WEEK_SHARE", 2, "Weekly_Report_Sharing");
    public static final HomeTab HOME_WEEK_GENERATED = new HomeTab("HOME_WEEK_GENERATED", 3, "Running_calendar_generation");
    public static final HomeTab HOME_WEEK_ALL_CLICK = new HomeTab("HOME_WEEK_ALL_CLICK", 4, "Running_Calendar_All_Buttons");
    public static final HomeTab HOME_WEEK_UPDATE_CLICK = new HomeTab("HOME_WEEK_UPDATE_CLICK", 5, "Update_running_calendar");
    public static final HomeTab HOME_BANNER_EXPOSURE = new HomeTab("HOME_BANNER_EXPOSURE", 6, "Progress_page_banner_exposure/");
    public static final HomeTab HOME_BANNER_CLICK = new HomeTab("HOME_BANNER_CLICK", 7, "Progress_page_banner_click_through_rate/");

    private static final /* synthetic */ HomeTab[] $values() {
        return new HomeTab[]{HOME_EXPOSURE, HOME_WEEK_CLICK, HOME_WEEK_SHARE, HOME_WEEK_GENERATED, HOME_WEEK_ALL_CLICK, HOME_WEEK_UPDATE_CLICK, HOME_BANNER_EXPOSURE, HOME_BANNER_CLICK};
    }

    static {
        HomeTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HomeTab(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<HomeTab> getEntries() {
        return $ENTRIES;
    }

    public static HomeTab valueOf(String str) {
        return (HomeTab) Enum.valueOf(HomeTab.class, str);
    }

    public static HomeTab[] values() {
        return (HomeTab[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
