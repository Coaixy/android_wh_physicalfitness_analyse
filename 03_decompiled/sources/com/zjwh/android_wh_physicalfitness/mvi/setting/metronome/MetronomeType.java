package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeType;", "", CommonConstant.KEY_DISPLAY_NAME, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "PRESET", "CUSTOM", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetronomeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MetronomeType[] $VALUES;

    @NotNull
    private final String displayName;
    public static final MetronomeType PRESET = new MetronomeType("PRESET", 0, "预设");
    public static final MetronomeType CUSTOM = new MetronomeType("CUSTOM", 1, "自定义");

    private static final /* synthetic */ MetronomeType[] $values() {
        return new MetronomeType[]{PRESET, CUSTOM};
    }

    static {
        MetronomeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MetronomeType(String str, int i, String str2) {
        this.displayName = str2;
    }

    @NotNull
    public static EnumEntries<MetronomeType> getEntries() {
        return $ENTRIES;
    }

    public static MetronomeType valueOf(String str) {
        return (MetronomeType) Enum.valueOf(MetronomeType.class, str);
    }

    public static MetronomeType[] values() {
        return (MetronomeType[]) $VALUES.clone();
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }
}
