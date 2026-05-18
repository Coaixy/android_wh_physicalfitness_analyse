package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/SportPrepare;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "CREDIT_CLICK", "FREEDOM_CLICK", "SOCIAL_CLICK", "DUE_CLICK", "DUE_CREATION_CLICK", "RUN_START_CLICK", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportPrepare {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportPrepare[] $VALUES;

    @NotNull
    private final String modelType;
    public static final SportPrepare CREDIT_CLICK = new SportPrepare("CREDIT_CLICK", 0, TrackingItemId.CREDIT_CLICK);
    public static final SportPrepare FREEDOM_CLICK = new SportPrepare("FREEDOM_CLICK", 1, TrackingItemId.FREEDOM_CLICK);
    public static final SportPrepare SOCIAL_CLICK = new SportPrepare("SOCIAL_CLICK", 2, "sport_together_button_click/home");
    public static final SportPrepare DUE_CLICK = new SportPrepare("DUE_CLICK", 3, TrackingItemId.DUE_CLICK);
    public static final SportPrepare DUE_CREATION_CLICK = new SportPrepare("DUE_CREATION_CLICK", 4, TrackingItemId.DUE_CREATION_CLICK);
    public static final SportPrepare RUN_START_CLICK = new SportPrepare("RUN_START_CLICK", 5, TrackingItemId.RUN_START_CLICK);

    private static final /* synthetic */ SportPrepare[] $values() {
        return new SportPrepare[]{CREDIT_CLICK, FREEDOM_CLICK, SOCIAL_CLICK, DUE_CLICK, DUE_CREATION_CLICK, RUN_START_CLICK};
    }

    static {
        SportPrepare[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SportPrepare(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<SportPrepare> getEntries() {
        return $ENTRIES;
    }

    public static SportPrepare valueOf(String str) {
        return (SportPrepare) Enum.valueOf(SportPrepare.class, str);
    }

    public static SportPrepare[] values() {
        return (SportPrepare[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
