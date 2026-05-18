package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/AiSport;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "AI_SPORT_LIST_ITEM", "AI_SPORT_DETAIL_TIMING", "AI_SPORT_DETAIL_COUNT", "AI_SPORT_DETAIL_UNLIMITED", "AI_SPORT_DETAIL_START", "AI_SPORT_REPORT_SHARE", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSport {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiSport[] $VALUES;

    @NotNull
    private final String modelType;
    public static final AiSport AI_SPORT_LIST_ITEM = new AiSport("AI_SPORT_LIST_ITEM", 0, "AIsport_click/AIsport_listing/");
    public static final AiSport AI_SPORT_DETAIL_TIMING = new AiSport("AI_SPORT_DETAIL_TIMING", 1, "AIsport_timing_click/AIsport_detail/");
    public static final AiSport AI_SPORT_DETAIL_COUNT = new AiSport("AI_SPORT_DETAIL_COUNT", 2, "AIsport_count_click/AIsport_detail/");
    public static final AiSport AI_SPORT_DETAIL_UNLIMITED = new AiSport("AI_SPORT_DETAIL_UNLIMITED", 3, "AIsport_unlimited_click/AIsport_detail/");
    public static final AiSport AI_SPORT_DETAIL_START = new AiSport("AI_SPORT_DETAIL_START", 4, "AIsport_start_click/AIsport_detail/");
    public static final AiSport AI_SPORT_REPORT_SHARE = new AiSport("AI_SPORT_REPORT_SHARE", 5, "AIsport_share_click/AIsport_report/");

    private static final /* synthetic */ AiSport[] $values() {
        return new AiSport[]{AI_SPORT_LIST_ITEM, AI_SPORT_DETAIL_TIMING, AI_SPORT_DETAIL_COUNT, AI_SPORT_DETAIL_UNLIMITED, AI_SPORT_DETAIL_START, AI_SPORT_REPORT_SHARE};
    }

    static {
        AiSport[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiSport(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<AiSport> getEntries() {
        return $ENTRIES;
    }

    public static AiSport valueOf(String str) {
        return (AiSport) Enum.valueOf(AiSport.class, str);
    }

    public static AiSport[] values() {
        return (AiSport[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
