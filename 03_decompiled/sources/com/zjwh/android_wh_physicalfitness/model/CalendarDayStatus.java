package com.zjwh.android_wh_physicalfitness.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayStatus;", "", "(Ljava/lang/String;I)V", "COMPLETED", "INCOMPLETE", "PLANNED", "NO_PLAN", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CalendarDayStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CalendarDayStatus[] $VALUES;
    public static final CalendarDayStatus COMPLETED = new CalendarDayStatus("COMPLETED", 0);
    public static final CalendarDayStatus INCOMPLETE = new CalendarDayStatus("INCOMPLETE", 1);
    public static final CalendarDayStatus PLANNED = new CalendarDayStatus("PLANNED", 2);
    public static final CalendarDayStatus NO_PLAN = new CalendarDayStatus("NO_PLAN", 3);

    private static final /* synthetic */ CalendarDayStatus[] $values() {
        return new CalendarDayStatus[]{COMPLETED, INCOMPLETE, PLANNED, NO_PLAN};
    }

    static {
        CalendarDayStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CalendarDayStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CalendarDayStatus> getEntries() {
        return $ENTRIES;
    }

    public static CalendarDayStatus valueOf(String str) {
        return (CalendarDayStatus) Enum.valueOf(CalendarDayStatus.class, str);
    }

    public static CalendarDayStatus[] values() {
        return (CalendarDayStatus[]) $VALUES.clone();
    }
}
