package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/NotificationType;", "", "title", "", "icon", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "COURSE_SELECTION", "PHYSICAL_TEST", "WEEKLY_REPORT_NOTICE", "SYSTEM_NOTICE", "SPORT_REMINDER", "AI_REMINDER", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NotificationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NotificationType[] $VALUES;

    @NotNull
    private final String icon;

    @NotNull
    private final String title;
    public static final NotificationType COURSE_SELECTION = new NotificationType("COURSE_SELECTION", 0, "选课提醒", "🔔");
    public static final NotificationType PHYSICAL_TEST = new NotificationType("PHYSICAL_TEST", 1, "体测提醒", "🔔");
    public static final NotificationType WEEKLY_REPORT_NOTICE = new NotificationType("WEEKLY_REPORT_NOTICE", 2, "运动周报通知", "🔔");
    public static final NotificationType SYSTEM_NOTICE = new NotificationType("SYSTEM_NOTICE", 3, "系统通知", "🔔");
    public static final NotificationType SPORT_REMINDER = new NotificationType("SPORT_REMINDER", 4, "运动提醒", "🔔");
    public static final NotificationType AI_REMINDER = new NotificationType("AI_REMINDER", 5, "AI提醒", "🔔");

    private static final /* synthetic */ NotificationType[] $values() {
        return new NotificationType[]{COURSE_SELECTION, PHYSICAL_TEST, WEEKLY_REPORT_NOTICE, SYSTEM_NOTICE, SPORT_REMINDER, AI_REMINDER};
    }

    static {
        NotificationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private NotificationType(String str, int i, String str2, String str3) {
        this.title = str2;
        this.icon = str3;
    }

    @NotNull
    public static EnumEntries<NotificationType> getEntries() {
        return $ENTRIES;
    }

    public static NotificationType valueOf(String str) {
        return (NotificationType) Enum.valueOf(NotificationType.class, str);
    }

    public static NotificationType[] values() {
        return (NotificationType[]) $VALUES.clone();
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
