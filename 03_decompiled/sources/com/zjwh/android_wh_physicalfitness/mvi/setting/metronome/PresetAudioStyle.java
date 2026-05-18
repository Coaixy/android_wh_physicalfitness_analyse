package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetAudioStyle;", "", CommonConstant.KEY_DISPLAY_NAME, "", "resourceId", "", "(Ljava/lang/String;ILjava/lang/String;I)V", "getDisplayName", "()Ljava/lang/String;", "getResourceId", "()I", "DA", "ZHANGSHENG", "MUYU", "DI", "GUSHENG", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PresetAudioStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PresetAudioStyle[] $VALUES;

    @NotNull
    private final String displayName;
    private final int resourceId;
    public static final PresetAudioStyle DA = new PresetAudioStyle("DA", 0, "哒", R.raw.da);
    public static final PresetAudioStyle ZHANGSHENG = new PresetAudioStyle("ZHANGSHENG", 1, "掌声", R.raw.zhangsheng);
    public static final PresetAudioStyle MUYU = new PresetAudioStyle("MUYU", 2, "木鱼", R.raw.muyu);
    public static final PresetAudioStyle DI = new PresetAudioStyle("DI", 3, "滴", R.raw.di);
    public static final PresetAudioStyle GUSHENG = new PresetAudioStyle("GUSHENG", 4, "鼓声", R.raw.gusheng);

    private static final /* synthetic */ PresetAudioStyle[] $values() {
        return new PresetAudioStyle[]{DA, ZHANGSHENG, MUYU, DI, GUSHENG};
    }

    static {
        PresetAudioStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PresetAudioStyle(String str, int i, String str2, int i2) {
        this.displayName = str2;
        this.resourceId = i2;
    }

    @NotNull
    public static EnumEntries<PresetAudioStyle> getEntries() {
        return $ENTRIES;
    }

    public static PresetAudioStyle valueOf(String str) {
        return (PresetAudioStyle) Enum.valueOf(PresetAudioStyle.class, str);
    }

    public static PresetAudioStyle[] values() {
        return (PresetAudioStyle[]) $VALUES.clone();
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getResourceId() {
        return this.resourceId;
    }
}
