package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/SportTab;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "SPORT_EXPOSURE", "SPORT_BANNER_EXPOSURE", "SPORT_BANNER_CLICK", "SPORT_FREE_RUN_START", "SPORT_RUN_START", "SPORT_DETAIL_BANNER_EXPOSURE", "SPORT_DETAIL_BANNER_CLICK", "HOME_DIALOG_EXPOSURE", "HOME_DIALOG_CLICK", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportTab[] $VALUES;

    @NotNull
    private final String modelType;
    public static final SportTab SPORT_EXPOSURE = new SportTab("SPORT_EXPOSURE", 0, "Sports_page_exposure");
    public static final SportTab SPORT_BANNER_EXPOSURE = new SportTab("SPORT_BANNER_EXPOSURE", 1, "Exposure_of_sports_page_banner/");
    public static final SportTab SPORT_BANNER_CLICK = new SportTab("SPORT_BANNER_CLICK", 2, "Click_volume_of_sports_page_banner/");
    public static final SportTab SPORT_FREE_RUN_START = new SportTab("SPORT_FREE_RUN_START", 3, "Click_volume_of_the_start_button_for_Free_Run");
    public static final SportTab SPORT_RUN_START = new SportTab("SPORT_RUN_START", 4, "Click_volume_of_the_start_button_for_scoring_run");
    public static final SportTab SPORT_DETAIL_BANNER_EXPOSURE = new SportTab("SPORT_DETAIL_BANNER_EXPOSURE", 5, "Banner_exposure_on_the_end_of_sports_page/");
    public static final SportTab SPORT_DETAIL_BANNER_CLICK = new SportTab("SPORT_DETAIL_BANNER_CLICK", 6, "Click_volume_of_banner_on_the_end_of_exercise_page/");
    public static final SportTab HOME_DIALOG_EXPOSURE = new SportTab("HOME_DIALOG_EXPOSURE", 7, TrackingItemId.HOME_DIALOG_EXPOSURE);
    public static final SportTab HOME_DIALOG_CLICK = new SportTab("HOME_DIALOG_CLICK", 8, TrackingItemId.HOME_DIALOG_CLICK);

    private static final /* synthetic */ SportTab[] $values() {
        return new SportTab[]{SPORT_EXPOSURE, SPORT_BANNER_EXPOSURE, SPORT_BANNER_CLICK, SPORT_FREE_RUN_START, SPORT_RUN_START, SPORT_DETAIL_BANNER_EXPOSURE, SPORT_DETAIL_BANNER_CLICK, HOME_DIALOG_EXPOSURE, HOME_DIALOG_CLICK};
    }

    static {
        SportTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SportTab(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<SportTab> getEntries() {
        return $ENTRIES;
    }

    public static SportTab valueOf(String str) {
        return (SportTab) Enum.valueOf(SportTab.class, str);
    }

    public static SportTab[] values() {
        return (SportTab[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
