package com.zjwh.android_wh_physicalfitness.utils;

import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001:\u00011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J-\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\"2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010$\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010%\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004J\u001c\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010*\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010+\u001a\u0004\u0018\u00010\u00102\u0006\u0010,\u001a\u00020\u0004J\u001e\u0010-\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004J\u0016\u0010.\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0004J\u0015\u00100\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore;", "", "()V", "GOALS_TYPE_CALORIE", "", "GOALS_TYPE_DISTANCE", "GOALS_TYPE_DURATION", "GOALS_TYPE_PACE", "TYPE_DISTANCE", "", "TYPE_DURATION", "TYPE_PACE", "TYPE_PACE_CALORIE", "clear", "", "runType", "Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore$RunType;", "computeGoalProgressPercent", "currentDistanceMeters", "", "currentTimeSeconds", "", "currentConsumptionKcal", "(Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore$RunType;DJD)Ljava/lang/Integer;", "computeRemainingDisplay", "currentUserId", "formatGoalForDisplay", "goalsType", "goalsValue", "getGid", "(Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore$RunType;)Ljava/lang/Integer;", "getGidSpKey", "getLastGoalDisplay", "getLastGoalLabelAndValue", "Lkotlin/Pair;", "getLastGoalTitleLine", "getSpKey", "gidKey", "goalTitleLineFromApi", "goalType", "goalValue", "load", "runGoalKey", "runTypeFromSportType", WebViewActivity.SPORT_TYPE, "save", "saveGid", "gid", "takeGid", "RunType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyRunningGoalStore {
    public static final int GOALS_TYPE_CALORIE = 4;
    public static final int GOALS_TYPE_DISTANCE = 1;
    public static final int GOALS_TYPE_DURATION = 2;
    public static final int GOALS_TYPE_PACE = 3;

    @NotNull
    public static final MyRunningGoalStore INSTANCE = new MyRunningGoalStore();

    @NotNull
    public static final String TYPE_DISTANCE = "distance";

    @NotNull
    public static final String TYPE_DURATION = "duration";

    @NotNull
    public static final String TYPE_PACE = "pace";

    @NotNull
    public static final String TYPE_PACE_CALORIE = "calorie";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore$RunType;", "", "(Ljava/lang/String;I)V", "CREDIT", "FREE", "OUTDOOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class RunType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RunType[] $VALUES;
        public static final RunType CREDIT = new RunType("CREDIT", 0);
        public static final RunType FREE = new RunType("FREE", 1);
        public static final RunType OUTDOOR = new RunType("OUTDOOR", 2);

        private static final /* synthetic */ RunType[] $values() {
            return new RunType[]{CREDIT, FREE, OUTDOOR};
        }

        static {
            RunType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RunType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<RunType> getEntries() {
            return $ENTRIES;
        }

        public static RunType valueOf(String str) {
            return (RunType) Enum.valueOf(RunType.class, str);
        }

        public static RunType[] values() {
            return (RunType[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RunType.values().length];
            try {
                iArr[RunType.CREDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RunType.FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RunType.OUTDOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MyRunningGoalStore() {
    }

    private final int currentUserId() {
        return UserManager.getInstance().getUId();
    }

    private final String formatGoalForDisplay(int goalsType, int goalsValue) {
        if (goalsType == 1) {
            double d = goalsValue / 1000.0d;
            long j = (long) d;
            if (d == j) {
                return j + "公里";
            }
            return d + "公里";
        }
        if (goalsType == 2) {
            String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(goalsValue / 3600), Integer.valueOf((goalsValue % 3600) / 60), Integer.valueOf(goalsValue % 60)}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        if (goalsType != 3) {
            return goalsValue + "千卡";
        }
        String format2 = String.format((goalsValue / 60) + "'%02d''", Arrays.copyOf(new Object[]{Integer.valueOf(goalsValue % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return format2;
    }

    private final String getGidSpKey(RunType runType) {
        return gidKey(runType) + BundleUtil.UNDERLINE_TAG + currentUserId();
    }

    private final String gidKey(RunType runType) {
        int i = WhenMappings.$EnumSwitchMapping$0[runType.ordinal()];
        if (i == 1) {
            return SpKey.MY_RUN_GOAL_GID_CREDIT;
        }
        if (i == 2) {
            return SpKey.MY_RUN_GOAL_GID_FREE;
        }
        if (i == 3) {
            return SpKey.MY_RUN_GOAL_GID_OUTDOOR;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String runGoalKey(RunType runType) {
        int i = WhenMappings.$EnumSwitchMapping$0[runType.ordinal()];
        if (i == 1) {
            return SpKey.MY_RUN_GOAL_CREDIT;
        }
        if (i == 2) {
            return SpKey.MY_RUN_GOAL_FREE;
        }
        if (i == 3) {
            return SpKey.MY_RUN_GOAL_OUTDOOR;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void clear(@NotNull RunType runType) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        SPUtils.removeParam(getSpKey(runType));
        SPUtils.removeParam(getGidSpKey(runType));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        if (r6 > 0) goto L19;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer computeGoalProgressPercent(@org.jetbrains.annotations.NotNull com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore.RunType r6, double r7, long r9, double r11) {
        /*
            r5 = this;
            java.lang.String r0 = "runType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Pair r6 = r5.load(r6)
            r0 = 0
            if (r6 != 0) goto Ld
            return r0
        Ld:
            java.lang.Object r1 = r6.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r6 = r6.component2()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r2 = 1
            r3 = 100
            r4 = 0
            if (r1 == r2) goto L44
            r7 = 2
            if (r1 == r7) goto L3b
            r7 = 3
            if (r1 == r7) goto L39
            r7 = 4
            if (r1 == r7) goto L31
            return r0
        L31:
            if (r6 <= 0) goto L39
            double r6 = (double) r6
            double r11 = r11 / r6
            double r6 = (double) r3
            double r11 = r11 * r6
            int r6 = (int) r11
            goto L47
        L39:
            r6 = r4
            goto L47
        L3b:
            if (r6 <= 0) goto L39
            double r7 = (double) r9
        L3e:
            double r9 = (double) r6
            double r7 = r7 / r9
            double r9 = (double) r3
            double r7 = r7 * r9
            int r6 = (int) r7
            goto L47
        L44:
            if (r6 <= 0) goto L39
            goto L3e
        L47:
            int r6 = kotlin.ranges.RangesKt.coerceIn(r6, r4, r3)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore.computeGoalProgressPercent(com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore$RunType, double, long, double):java.lang.Integer");
    }

    @Nullable
    public final String computeRemainingDisplay(@NotNull RunType runType, double currentDistanceMeters, long currentTimeSeconds, int currentConsumptionKcal) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        Pair<Integer, Integer> load = load(runType);
        if (load == null) {
            return null;
        }
        int intValue = load.component1().intValue();
        int intValue2 = load.component2().intValue();
        if (intValue == 1) {
            String format = String.format("剩余%.2f公里", Arrays.copyOf(new Object[]{Double.valueOf(RangesKt.coerceAtLeast(intValue2 - currentDistanceMeters, 0.0d) / 1000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        if (intValue == 2) {
            long coerceAtLeast = RangesKt.coerceAtLeast(intValue2 - currentTimeSeconds, 0L);
            long j = 3600;
            long j2 = 60;
            String format2 = String.format("剩余%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (coerceAtLeast / j)), Integer.valueOf((int) ((coerceAtLeast % j) / j2)), Integer.valueOf((int) (coerceAtLeast % j2))}, 3));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            return format2;
        }
        if (intValue == 3 || intValue != 4) {
            return null;
        }
        return "剩余" + RangesKt.coerceAtLeast(intValue2 - currentConsumptionKcal, 0) + "千卡";
    }

    @Nullable
    public final Integer getGid(@NotNull RunType runType) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        int i = -1;
        Object param = SPUtils.getParam(getGidSpKey(runType), -1);
        if (param instanceof Integer) {
            Intrinsics.checkNotNull(param);
            i = ((Number) param).intValue();
        } else if (param instanceof Number) {
            i = ((Number) param).intValue();
        } else if (param instanceof String) {
            Intrinsics.checkNotNull(param);
            Integer intOrNull = StringsKt.toIntOrNull((String) param);
            if (intOrNull != null) {
                i = intOrNull.intValue();
            }
        }
        if (i <= 0) {
            return null;
        }
        return Integer.valueOf(i);
    }

    @Nullable
    public final String getLastGoalDisplay(@NotNull RunType runType) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        Pair<Integer, Integer> load = load(runType);
        if (load == null) {
            return null;
        }
        return formatGoalForDisplay(load.getFirst().intValue(), load.getSecond().intValue());
    }

    @Nullable
    public final Pair<String, String> getLastGoalLabelAndValue(@NotNull RunType runType) {
        String str;
        Intrinsics.checkNotNullParameter(runType, "runType");
        Pair<Integer, Integer> load = load(runType);
        if (load == null) {
            return null;
        }
        int intValue = load.getFirst().intValue();
        if (intValue == 1) {
            str = "目标距离";
        } else if (intValue == 2) {
            str = "目标时长";
        } else if (intValue == 3) {
            str = "目标配速";
        } else {
            if (intValue != 4) {
                return null;
            }
            str = "目标消耗";
        }
        return TuplesKt.to(str, formatGoalForDisplay(load.getFirst().intValue(), load.getSecond().intValue()));
    }

    @Nullable
    public final String getLastGoalTitleLine(@NotNull RunType runType) {
        String str;
        Intrinsics.checkNotNullParameter(runType, "runType");
        Pair<Integer, Integer> load = load(runType);
        if (load == null) {
            return null;
        }
        int intValue = load.getFirst().intValue();
        if (intValue == 1) {
            str = "个人目标距离";
        } else if (intValue == 2) {
            str = "个人目标时长";
        } else if (intValue == 3) {
            str = "个人目标配速";
        } else {
            if (intValue != 4) {
                return null;
            }
            str = "个人目标消耗";
        }
        return str + "：" + formatGoalForDisplay(load.getFirst().intValue(), load.getSecond().intValue());
    }

    @NotNull
    public final String getSpKey(@NotNull RunType runType) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        return runGoalKey(runType) + BundleUtil.UNDERLINE_TAG + currentUserId();
    }

    @NotNull
    public final String goalTitleLineFromApi(int goalType, int goalValue) {
        String str;
        if (goalType == 1) {
            str = "个人目标距离";
        } else if (goalType == 2) {
            str = "个人目标时长";
        } else if (goalType == 3) {
            str = "个人目标配速";
        } else {
            if (goalType != 4) {
                return "";
            }
            str = "个人目标消耗";
        }
        return str + "：" + formatGoalForDisplay(goalType, goalValue);
    }

    @Nullable
    public final Pair<Integer, Integer> load(@NotNull RunType runType) {
        int indexOf$default;
        Intrinsics.checkNotNullParameter(runType, "runType");
        Object param = SPUtils.getParam(getSpKey(runType), "");
        String str = param instanceof String ? (String) param : null;
        if (str == null || StringsKt.isBlank(str) || (indexOf$default = StringsKt.indexOf$default((CharSequence) str, '|', 0, false, 6, (Object) null)) <= 0) {
            return null;
        }
        String substring = str.substring(0, indexOf$default);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(substring);
        if (intOrNull != null) {
            String substring2 = str.substring(indexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            Integer intOrNull2 = StringsKt.toIntOrNull(substring2);
            if (intOrNull2 != null) {
                return TuplesKt.to(intOrNull, intOrNull2);
            }
        }
        return null;
    }

    @Nullable
    public final RunType runTypeFromSportType(int sportType) {
        if (sportType == 1) {
            return RunType.CREDIT;
        }
        if (sportType == 4) {
            return RunType.FREE;
        }
        if (sportType != 6) {
            return null;
        }
        return RunType.OUTDOOR;
    }

    public final void save(@NotNull RunType runType, int goalsType, int goalsValue) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        SPUtils.setParam(getSpKey(runType), goalsType + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + goalsValue);
    }

    public final void saveGid(@NotNull RunType runType, int gid) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        SPUtils.setParam(getGidSpKey(runType), Integer.valueOf(gid));
    }

    @Nullable
    public final Integer takeGid(@NotNull RunType runType) {
        Intrinsics.checkNotNullParameter(runType, "runType");
        String gidSpKey = getGidSpKey(runType);
        int i = -1;
        Object param = SPUtils.getParam(gidSpKey, -1);
        if (param instanceof Integer) {
            Intrinsics.checkNotNull(param);
            i = ((Number) param).intValue();
        } else if (param instanceof Number) {
            i = ((Number) param).intValue();
        } else if (param instanceof String) {
            Intrinsics.checkNotNull(param);
            Integer intOrNull = StringsKt.toIntOrNull((String) param);
            if (intOrNull != null) {
                i = intOrNull.intValue();
            }
        }
        if (i <= 0) {
            return null;
        }
        SPUtils.removeParam(gidSpKey);
        return Integer.valueOf(i);
    }
}
