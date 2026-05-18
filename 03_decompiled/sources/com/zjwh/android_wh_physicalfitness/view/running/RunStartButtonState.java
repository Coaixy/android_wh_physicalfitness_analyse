package com.zjwh.android_wh_physicalfitness.view.running;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/running/RunStartButtonState;", "", "(Ljava/lang/String;I)V", "NORMAL", "LOADING", "DISABLED", "OUT_OF_AREA", "OUT_OF_TIME", "FROZEN", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunStartButtonState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RunStartButtonState[] $VALUES;
    public static final RunStartButtonState NORMAL = new RunStartButtonState("NORMAL", 0);
    public static final RunStartButtonState LOADING = new RunStartButtonState("LOADING", 1);
    public static final RunStartButtonState DISABLED = new RunStartButtonState("DISABLED", 2);
    public static final RunStartButtonState OUT_OF_AREA = new RunStartButtonState("OUT_OF_AREA", 3);
    public static final RunStartButtonState OUT_OF_TIME = new RunStartButtonState("OUT_OF_TIME", 4);
    public static final RunStartButtonState FROZEN = new RunStartButtonState("FROZEN", 5);

    private static final /* synthetic */ RunStartButtonState[] $values() {
        return new RunStartButtonState[]{NORMAL, LOADING, DISABLED, OUT_OF_AREA, OUT_OF_TIME, FROZEN};
    }

    static {
        RunStartButtonState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RunStartButtonState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RunStartButtonState> getEntries() {
        return $ENTRIES;
    }

    public static RunStartButtonState valueOf(String str) {
        return (RunStartButtonState) Enum.valueOf(RunStartButtonState.class, str);
    }

    public static RunStartButtonState[] values() {
        return (RunStartButtonState[]) $VALUES.clone();
    }
}
