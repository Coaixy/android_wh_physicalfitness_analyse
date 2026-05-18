package com.zjwh.android_wh_physicalfitness.wearable.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "", "(Ljava/lang/String;I)V", "XIAOMI", "HUAWEI", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VendorId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VendorId[] $VALUES;
    public static final VendorId XIAOMI = new VendorId("XIAOMI", 0);
    public static final VendorId HUAWEI = new VendorId("HUAWEI", 1);

    private static final /* synthetic */ VendorId[] $values() {
        return new VendorId[]{XIAOMI, HUAWEI};
    }

    static {
        VendorId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VendorId(String str, int i) {
    }

    @NotNull
    public static EnumEntries<VendorId> getEntries() {
        return $ENTRIES;
    }

    public static VendorId valueOf(String str) {
        return (VendorId) Enum.valueOf(VendorId.class, str);
    }

    public static VendorId[] values() {
        return (VendorId[]) $VALUES.clone();
    }
}
