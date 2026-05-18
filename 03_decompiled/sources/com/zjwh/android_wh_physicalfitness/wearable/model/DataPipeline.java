package com.zjwh.android_wh_physicalfitness.wearable.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "", "(Ljava/lang/String;I)V", "REALTIME", "SETTLEMENT", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DataPipeline {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataPipeline[] $VALUES;
    public static final DataPipeline REALTIME = new DataPipeline("REALTIME", 0);
    public static final DataPipeline SETTLEMENT = new DataPipeline("SETTLEMENT", 1);

    private static final /* synthetic */ DataPipeline[] $values() {
        return new DataPipeline[]{REALTIME, SETTLEMENT};
    }

    static {
        DataPipeline[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DataPipeline(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DataPipeline> getEntries() {
        return $ENTRIES;
    }

    public static DataPipeline valueOf(String str) {
        return (DataPipeline) Enum.valueOf(DataPipeline.class, str);
    }

    public static DataPipeline[] values() {
        return (DataPipeline[]) $VALUES.clone();
    }
}
