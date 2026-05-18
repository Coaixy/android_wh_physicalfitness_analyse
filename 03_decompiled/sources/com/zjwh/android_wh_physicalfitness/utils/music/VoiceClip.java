package com.zjwh.android_wh_physicalfitness.utils.music;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "", "stem", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStem$sportsword_1_3_release", "()Ljava/lang/String;", "RUN_START", "RUN_PAUSE", "RUN_PAUSE_FACE", "RUN_RESUME", "RUN_OUT_AREA", "RUN_FINISH", "KM_1", "KM_2", "KM_3", "KM_4", "KM_5", "KM_6", "KM_7", "KM_8", "KM_9", "KM_10", "CALORIES_300", "CALORIES_600", "GOAL_ONE_THIRD", "GOAL_TWO_THIRDS", "GOAL_LAST_1KM", "GOAL_LAST_500M", "GOAL_ACHIEVED", "PACE_TOO_SLOW", "PACE_TOO_FAST", "CAMPUS_POINT_1", "CAMPUS_POINT_2", "CAMPUS_POINT_3", "CAMPUS_POINT_4", "CAMPUS_POINT_MUST", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoiceClip {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VoiceClip[] $VALUES;

    @NotNull
    private final String stem;
    public static final VoiceClip RUN_START = new VoiceClip("RUN_START", 0, "p1_run_start");
    public static final VoiceClip RUN_PAUSE = new VoiceClip("RUN_PAUSE", 1, "p1_run_pause");
    public static final VoiceClip RUN_PAUSE_FACE = new VoiceClip("RUN_PAUSE_FACE", 2, "p1_run_pause_face");
    public static final VoiceClip RUN_RESUME = new VoiceClip("RUN_RESUME", 3, "p1_run_resume");
    public static final VoiceClip RUN_OUT_AREA = new VoiceClip("RUN_OUT_AREA", 4, "p1_run_out_area");
    public static final VoiceClip RUN_FINISH = new VoiceClip("RUN_FINISH", 5, "p1_run_finish");
    public static final VoiceClip KM_1 = new VoiceClip("KM_1", 6, "p4_km_1");
    public static final VoiceClip KM_2 = new VoiceClip("KM_2", 7, "p4_km_2");
    public static final VoiceClip KM_3 = new VoiceClip("KM_3", 8, "p4_km_3");
    public static final VoiceClip KM_4 = new VoiceClip("KM_4", 9, "p4_km_4");
    public static final VoiceClip KM_5 = new VoiceClip("KM_5", 10, "p4_km_5");
    public static final VoiceClip KM_6 = new VoiceClip("KM_6", 11, "p4_km_6");
    public static final VoiceClip KM_7 = new VoiceClip("KM_7", 12, "p4_km_7");
    public static final VoiceClip KM_8 = new VoiceClip("KM_8", 13, "p4_km_8");
    public static final VoiceClip KM_9 = new VoiceClip("KM_9", 14, "p4_km_9");
    public static final VoiceClip KM_10 = new VoiceClip("KM_10", 15, "p4_km_10");
    public static final VoiceClip CALORIES_300 = new VoiceClip("CALORIES_300", 16, "p6_calories_300");
    public static final VoiceClip CALORIES_600 = new VoiceClip("CALORIES_600", 17, "p6_calories_600");
    public static final VoiceClip GOAL_ONE_THIRD = new VoiceClip("GOAL_ONE_THIRD", 18, "p3_goal_one_third");
    public static final VoiceClip GOAL_TWO_THIRDS = new VoiceClip("GOAL_TWO_THIRDS", 19, "p3_goal_two_thirds");
    public static final VoiceClip GOAL_LAST_1KM = new VoiceClip("GOAL_LAST_1KM", 20, "p3_goal_last_1km");
    public static final VoiceClip GOAL_LAST_500M = new VoiceClip("GOAL_LAST_500M", 21, "p3_goal_last_500m");
    public static final VoiceClip GOAL_ACHIEVED = new VoiceClip("GOAL_ACHIEVED", 22, "p3_goal_achieved");
    public static final VoiceClip PACE_TOO_SLOW = new VoiceClip("PACE_TOO_SLOW", 23, "p5_pace_too_slow");
    public static final VoiceClip PACE_TOO_FAST = new VoiceClip("PACE_TOO_FAST", 24, "p5_pace_too_fast");
    public static final VoiceClip CAMPUS_POINT_1 = new VoiceClip("CAMPUS_POINT_1", 25, "p2_campus_point_1");
    public static final VoiceClip CAMPUS_POINT_2 = new VoiceClip("CAMPUS_POINT_2", 26, "p2_campus_point_2");
    public static final VoiceClip CAMPUS_POINT_3 = new VoiceClip("CAMPUS_POINT_3", 27, "p2_campus_point_3");
    public static final VoiceClip CAMPUS_POINT_4 = new VoiceClip("CAMPUS_POINT_4", 28, "p2_campus_point_4");
    public static final VoiceClip CAMPUS_POINT_MUST = new VoiceClip("CAMPUS_POINT_MUST", 29, "p2_campus_point_must");

    private static final /* synthetic */ VoiceClip[] $values() {
        return new VoiceClip[]{RUN_START, RUN_PAUSE, RUN_PAUSE_FACE, RUN_RESUME, RUN_OUT_AREA, RUN_FINISH, KM_1, KM_2, KM_3, KM_4, KM_5, KM_6, KM_7, KM_8, KM_9, KM_10, CALORIES_300, CALORIES_600, GOAL_ONE_THIRD, GOAL_TWO_THIRDS, GOAL_LAST_1KM, GOAL_LAST_500M, GOAL_ACHIEVED, PACE_TOO_SLOW, PACE_TOO_FAST, CAMPUS_POINT_1, CAMPUS_POINT_2, CAMPUS_POINT_3, CAMPUS_POINT_4, CAMPUS_POINT_MUST};
    }

    static {
        VoiceClip[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VoiceClip(String str, int i, String str2) {
        this.stem = str2;
    }

    @NotNull
    public static EnumEntries<VoiceClip> getEntries() {
        return $ENTRIES;
    }

    public static VoiceClip valueOf(String str) {
        return (VoiceClip) Enum.valueOf(VoiceClip.class, str);
    }

    public static VoiceClip[] values() {
        return (VoiceClip[]) $VALUES.clone();
    }

    @NotNull
    /* renamed from: getStem$sportsword_1_3_release, reason: from getter */
    public final String getStem() {
        return this.stem;
    }
}
