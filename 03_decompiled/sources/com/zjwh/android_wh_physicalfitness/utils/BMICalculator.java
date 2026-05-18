package com.zjwh.android_wh_physicalfitness.utils;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004J1\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BMICalculator;", "", "()V", "calculateBMI", "", "weight", "", "height", "getBMICategory", "Lcom/zjwh/android_wh_physicalfitness/utils/BMICalculator$BMICategory;", "bmi", "getBodyConditionAnalysis", "", "getRecommendedDailyDistance", "", "getRecommendedDailyDistanceMax", "getRecommendedDailyDistanceRange", "Lkotlin/ranges/IntRange;", "getRecommendedDistanceWithSchoolConstraints", "schoolMinDistance", "schoolMaxDistance", "goalMethod", "(DILjava/lang/Integer;I)I", "getRecommendedWeeklyFrequency", "BMICategory", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BMICalculator {

    @NotNull
    public static final BMICalculator INSTANCE = new BMICalculator();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BMICalculator$BMICategory;", "", "minBMI", "", "maxBMI", "description", "", "dailyDistanceRange", "Lkotlin/ranges/IntRange;", "weeklyFrequency", "", "(Ljava/lang/String;IDDLjava/lang/String;Lkotlin/ranges/IntRange;I)V", "getDailyDistanceRange", "()Lkotlin/ranges/IntRange;", "getDescription", "()Ljava/lang/String;", "getMaxBMI", "()D", "getMinBMI", "getWeeklyFrequency", "()I", "UNDERWEIGHT", "NORMAL", "OVERWEIGHT", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BMICategory {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BMICategory[] $VALUES;

        @NotNull
        private final IntRange dailyDistanceRange;

        @NotNull
        private final String description;
        private final double maxBMI;
        private final double minBMI;
        private final int weeklyFrequency;
        public static final BMICategory UNDERWEIGHT = new BMICategory("UNDERWEIGHT", 0, 0.0d, 18.4d, "偏瘦", new IntRange(1, 3), 3);
        public static final BMICategory NORMAL = new BMICategory("NORMAL", 1, 18.5d, 23.9d, "健康", new IntRange(2, 5), 4);
        public static final BMICategory OVERWEIGHT = new BMICategory("OVERWEIGHT", 2, 24.0d, Double.MAX_VALUE, "偏胖", new IntRange(1, 3), 3);

        private static final /* synthetic */ BMICategory[] $values() {
            return new BMICategory[]{UNDERWEIGHT, NORMAL, OVERWEIGHT};
        }

        static {
            BMICategory[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BMICategory(String str, int i, double d, double d2, String str2, IntRange intRange, int i2) {
            this.minBMI = d;
            this.maxBMI = d2;
            this.description = str2;
            this.dailyDistanceRange = intRange;
            this.weeklyFrequency = i2;
        }

        @NotNull
        public static EnumEntries<BMICategory> getEntries() {
            return $ENTRIES;
        }

        public static BMICategory valueOf(String str) {
            return (BMICategory) Enum.valueOf(BMICategory.class, str);
        }

        public static BMICategory[] values() {
            return (BMICategory[]) $VALUES.clone();
        }

        @NotNull
        public final IntRange getDailyDistanceRange() {
            return this.dailyDistanceRange;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public final double getMaxBMI() {
            return this.maxBMI;
        }

        public final double getMinBMI() {
            return this.minBMI;
        }

        public final int getWeeklyFrequency() {
            return this.weeklyFrequency;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BMICategory.values().length];
            try {
                iArr[BMICategory.UNDERWEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BMICategory.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BMICategory.OVERWEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BMICalculator() {
    }

    public static /* synthetic */ int getRecommendedDistanceWithSchoolConstraints$default(BMICalculator bMICalculator, double d, int i, Integer num, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return bMICalculator.getRecommendedDistanceWithSchoolConstraints(d, i, num2, i2);
    }

    public final double calculateBMI(float weight, float height) {
        if (height <= 0.0f || weight <= 0.0f) {
            return 0.0d;
        }
        double d = height / 100.0d;
        return MathKt.roundToInt((weight / (d * d)) * 10) / 10.0d;
    }

    @NotNull
    public final BMICategory getBMICategory(double bmi) {
        return bmi <= 18.4d ? BMICategory.UNDERWEIGHT : bmi <= 23.9d ? BMICategory.NORMAL : BMICategory.OVERWEIGHT;
    }

    @NotNull
    public final String getBodyConditionAnalysis(double bmi) {
        int i = WhenMappings.$EnumSwitchMapping$0[getBMICategory(bmi).ordinal()];
        if (i == 1) {
            return "您的体重偏轻，建议适当增加运动量，循序渐进地提升跑步能力。";
        }
        if (i == 2) {
            return "您的体重在健康范围内，可以制定适中的跑步计划来保持健康。";
        }
        if (i == 3) {
            return "您的体重偏重，建议通过跑步来减脂减重，注意循序渐进。";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getRecommendedDailyDistance(double bmi) {
        int i = WhenMappings.$EnumSwitchMapping$0[getBMICategory(bmi).ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getRecommendedDailyDistanceMax(double bmi) {
        int i = WhenMappings.$EnumSwitchMapping$0[getBMICategory(bmi).ordinal()];
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 5;
        }
        if (i == 3) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final IntRange getRecommendedDailyDistanceRange(double bmi) {
        return getBMICategory(bmi).getDailyDistanceRange();
    }

    public final int getRecommendedDistanceWithSchoolConstraints(double bmi, int schoolMinDistance, @Nullable Integer schoolMaxDistance, int goalMethod) {
        IntRange recommendedDailyDistanceRange = getRecommendedDailyDistanceRange(bmi);
        int max = Math.max(schoolMinDistance, 1);
        int intValue = schoolMaxDistance != null ? schoolMaxDistance.intValue() : Integer.MAX_VALUE;
        int max2 = Math.max(recommendedDailyDistanceRange.getFirst(), max);
        int min = Math.min(recommendedDailyDistanceRange.getLast(), intValue);
        return max2 > min ? max : goalMethod != 1 ? max2 : min;
    }

    public final int getRecommendedWeeklyFrequency(double bmi) {
        return getBMICategory(bmi).getWeeklyFrequency();
    }
}
