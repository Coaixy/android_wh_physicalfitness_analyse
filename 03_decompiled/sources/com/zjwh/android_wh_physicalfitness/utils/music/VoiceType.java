package com.zjwh.android_wh_physicalfitness.utils.music;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceType;", "", RemoteMessageConst.Notification.PRIORITY, "", "(Ljava/lang/String;II)V", "getPriority", "()I", "START_STOP", "CAMPUS_POINT", "GOAL_TRACKING", "MILESTONE", "PACE_ADJUST", "CALORIES", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoiceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VoiceType[] $VALUES;
    private final int priority;
    public static final VoiceType START_STOP = new VoiceType("START_STOP", 0, 1);
    public static final VoiceType CAMPUS_POINT = new VoiceType("CAMPUS_POINT", 1, 2);
    public static final VoiceType GOAL_TRACKING = new VoiceType("GOAL_TRACKING", 2, 3);
    public static final VoiceType MILESTONE = new VoiceType("MILESTONE", 3, 4);
    public static final VoiceType PACE_ADJUST = new VoiceType("PACE_ADJUST", 4, 5);
    public static final VoiceType CALORIES = new VoiceType("CALORIES", 5, 6);

    private static final /* synthetic */ VoiceType[] $values() {
        return new VoiceType[]{START_STOP, CAMPUS_POINT, GOAL_TRACKING, MILESTONE, PACE_ADJUST, CALORIES};
    }

    static {
        VoiceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VoiceType(String str, int i, int i2) {
        this.priority = i2;
    }

    @NotNull
    public static EnumEntries<VoiceType> getEntries() {
        return $ENTRIES;
    }

    public static VoiceType valueOf(String str) {
        return (VoiceType) Enum.valueOf(VoiceType.class, str);
    }

    public static VoiceType[] values() {
        return (VoiceType[]) $VALUES.clone();
    }

    public final int getPriority() {
        return this.priority;
    }
}
