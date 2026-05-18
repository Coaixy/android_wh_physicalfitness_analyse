package com.zjwh.android_wh_physicalfitness.entity.sport;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/BarrageState;", "", "(Ljava/lang/String;I)V", "List", "MeList", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BarrageState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BarrageState[] $VALUES;
    public static final BarrageState List = new BarrageState("List", 0);
    public static final BarrageState MeList = new BarrageState("MeList", 1);

    private static final /* synthetic */ BarrageState[] $values() {
        return new BarrageState[]{List, MeList};
    }

    static {
        BarrageState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BarrageState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<BarrageState> getEntries() {
        return $ENTRIES;
    }

    public static BarrageState valueOf(String str) {
        return (BarrageState) Enum.valueOf(BarrageState.class, str);
    }

    public static BarrageState[] values() {
        return (BarrageState[]) $VALUES.clone();
    }
}
