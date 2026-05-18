package com.zjwh.android_wh_physicalfitness.wearable.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "", "(Ljava/lang/String;I)V", "HEART_RATE", "STEPS", "GROUND_CONTACT_TIME", "VERTICAL_OSCILLATION", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetricType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MetricType[] $VALUES;
    public static final MetricType HEART_RATE = new MetricType("HEART_RATE", 0);
    public static final MetricType STEPS = new MetricType("STEPS", 1);
    public static final MetricType GROUND_CONTACT_TIME = new MetricType("GROUND_CONTACT_TIME", 2);
    public static final MetricType VERTICAL_OSCILLATION = new MetricType("VERTICAL_OSCILLATION", 3);

    private static final /* synthetic */ MetricType[] $values() {
        return new MetricType[]{HEART_RATE, STEPS, GROUND_CONTACT_TIME, VERTICAL_OSCILLATION};
    }

    static {
        MetricType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MetricType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MetricType> getEntries() {
        return $ENTRIES;
    }

    public static MetricType valueOf(String str) {
        return (MetricType) Enum.valueOf(MetricType.class, str);
    }

    public static MetricType[] values() {
        return (MetricType[]) $VALUES.clone();
    }
}
