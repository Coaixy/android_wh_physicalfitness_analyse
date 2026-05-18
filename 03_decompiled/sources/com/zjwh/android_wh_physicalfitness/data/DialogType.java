package com.zjwh.android_wh_physicalfitness.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/data/DialogType;", "", "title", "", "iconTile", "hasRetryButton", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "getHasRetryButton", "()Z", "getIconTile", "()Ljava/lang/String;", "getTitle", "FROZEN", "OUT_OF_AREA", "RUN_NO_GRADES", "NETWORK_ERROR", "FIVE_POINT_ERROR", "GPS_ERROR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DialogType[] $VALUES;
    private final boolean hasRetryButton;

    @NotNull
    private final String iconTile;

    @NotNull
    private final String title;
    public static final DialogType FROZEN = new DialogType("FROZEN", 0, "跑步冻结", "🚫", false);
    public static final DialogType OUT_OF_AREA = new DialogType("OUT_OF_AREA", 1, "无法开始跑步", "😿", false);
    public static final DialogType RUN_NO_GRADES = new DialogType("RUN_NO_GRADES", 2, "本次跑步不进入成绩", "⚠️", true);
    public static final DialogType NETWORK_ERROR = new DialogType("NETWORK_ERROR", 3, "网络错误", "🚫", true);
    public static final DialogType FIVE_POINT_ERROR = new DialogType("FIVE_POINT_ERROR", 4, "五个点超过次数", "🚫", true);
    public static final DialogType GPS_ERROR = new DialogType("GPS_ERROR", 5, "GPS信号异常", "⚠️", true);

    private static final /* synthetic */ DialogType[] $values() {
        return new DialogType[]{FROZEN, OUT_OF_AREA, RUN_NO_GRADES, NETWORK_ERROR, FIVE_POINT_ERROR, GPS_ERROR};
    }

    static {
        DialogType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DialogType(String str, int i, String str2, String str3, boolean z) {
        this.title = str2;
        this.iconTile = str3;
        this.hasRetryButton = z;
    }

    @NotNull
    public static EnumEntries<DialogType> getEntries() {
        return $ENTRIES;
    }

    public static DialogType valueOf(String str) {
        return (DialogType) Enum.valueOf(DialogType.class, str);
    }

    public static DialogType[] values() {
        return (DialogType[]) $VALUES.clone();
    }

    public final boolean getHasRetryButton() {
        return this.hasRetryButton;
    }

    @NotNull
    public final String getIconTile() {
        return this.iconTile;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ DialogType(String str, int i, String str2, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, str3, (i2 & 4) != 0 ? false : z);
    }
}
