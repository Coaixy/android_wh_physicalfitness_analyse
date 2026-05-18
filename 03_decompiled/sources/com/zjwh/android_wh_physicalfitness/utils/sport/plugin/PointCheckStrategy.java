package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/PointCheckStrategy;", "", "(Ljava/lang/String;I)V", "RANDOM", "SEQUENTIAL", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PointCheckStrategy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PointCheckStrategy[] $VALUES;
    public static final PointCheckStrategy RANDOM = new PointCheckStrategy("RANDOM", 0);
    public static final PointCheckStrategy SEQUENTIAL = new PointCheckStrategy("SEQUENTIAL", 1);

    private static final /* synthetic */ PointCheckStrategy[] $values() {
        return new PointCheckStrategy[]{RANDOM, SEQUENTIAL};
    }

    static {
        PointCheckStrategy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PointCheckStrategy(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PointCheckStrategy> getEntries() {
        return $ENTRIES;
    }

    public static PointCheckStrategy valueOf(String str) {
        return (PointCheckStrategy) Enum.valueOf(PointCheckStrategy.class, str);
    }

    public static PointCheckStrategy[] values() {
        return (PointCheckStrategy[]) $VALUES.clone();
    }
}
