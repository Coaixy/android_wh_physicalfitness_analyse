package com.zjwh.android_wh_physicalfitness.statistics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/BottomTab;", "", "modelType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getModelType", "()Ljava/lang/String;", "TAB_PROGRESS_CLICK", "TAB_SPORT", "TAB_ME", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BottomTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BottomTab[] $VALUES;

    @NotNull
    private final String modelType;
    public static final BottomTab TAB_PROGRESS_CLICK = new BottomTab("TAB_PROGRESS_CLICK", 0, "Progress_tab_Click");
    public static final BottomTab TAB_SPORT = new BottomTab("TAB_SPORT", 1, "Sports_tab_Click");
    public static final BottomTab TAB_ME = new BottomTab("TAB_ME", 2, "My_tab_Click");

    private static final /* synthetic */ BottomTab[] $values() {
        return new BottomTab[]{TAB_PROGRESS_CLICK, TAB_SPORT, TAB_ME};
    }

    static {
        BottomTab[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BottomTab(String str, int i, String str2) {
        this.modelType = str2;
    }

    @NotNull
    public static EnumEntries<BottomTab> getEntries() {
        return $ENTRIES;
    }

    public static BottomTab valueOf(String str) {
        return (BottomTab) Enum.valueOf(BottomTab.class, str);
    }

    public static BottomTab[] values() {
        return (BottomTab[]) $VALUES.clone();
    }

    @NotNull
    public final String getModelType() {
        return this.modelType;
    }
}
