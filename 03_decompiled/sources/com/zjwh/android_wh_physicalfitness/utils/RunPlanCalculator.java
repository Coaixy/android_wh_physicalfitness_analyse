package com.zjwh.android_wh_physicalfitness.utils;

import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.entity.RunPlanGoalType;
import com.zjwh.android_wh_physicalfitness.entity.config.CampusConfigModel;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001kB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJZ\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\nJA\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\n2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\n¢\u0006\u0002\u0010&J@\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J1\u0010+\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010,J&\u0010-\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J1\u0010/\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010,J\u001e\u00100\u001a\u00020\n2\u0006\u00101\u001a\u0002022\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000104J\u0018\u00105\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 J \u00106\u001a\u00020\n2\u0006\u00101\u001a\u0002022\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000104H\u0002J\u001e\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000104J$\u00109\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n04J2\u0010:\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n042\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n04J\u0016\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u0002022\u0006\u00101\u001a\u000202JF\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00042\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u0001042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010A\u001a\u0002022\u0006\u0010B\u001a\u000202J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020\n042\u0006\u0010\u000b\u001a\u00020\nJ\"\u0010D\u001a\b\u0012\u0004\u0012\u00020\n042\u0006\u0010\u000b\u001a\u00020\n2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n04J.\u0010E\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n04JR\u0010F\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n042\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\nJ \u0010G\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\nJ \u0010H\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\nJ`\u0010I\u001a\u00020J2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010K\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010L\u001a\u00020\n2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\n042\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n042\u0006\u0010\"\u001a\u00020\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\nJ\u000e\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u000202J\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020\n042\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010Q\u001a\u00020\n2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000104J\u001e\u0010R\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fJ \u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\nJ\u001a\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0V2\u0006\u0010\u0014\u001a\u00020\u000fJ\u0016\u0010W\u001a\u00020\n2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\nJ\u0016\u0010[\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0012J/\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\n2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010`J\u000e\u0010a\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000fJ\u0016\u0010b\u001a\u00020\n2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\nJ\u000e\u0010c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ(\u0010d\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J\u001e\u0010e\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\nJ\u000e\u0010f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010g\u001a\u0002022\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\nJ\u001e\u0010h\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fJ\u001e\u0010i\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010A\u001a\u0002022\u0006\u0010B\u001a\u000202J\u0016\u0010j\u001a\u00020\u00042\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u000104¨\u0006l"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/RunPlanCalculator;", "", "()V", "analyzeGoalCompletion", "", b.X, "Lcom/zjwh/android_wh_physicalfitness/entity/config/CampusConfigModel;", "semesterInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "remainingDays", "", "weeklyFrequency", "analyzeGoalCompletionWithConstraints", "calculateCalories", "distanceKm", "", "weightKg", "calculateCaloriesDouble", "", "calculateDailyDefaultValue", "bmi", "semesterTargetDaily", "isMale", "maleMinSingleDis", "femaleMinSingleDis", "mode", "", "maleDayUpper", "femaleDayUpper", "semesterGoal", "calculateDynamicRecommendedWeeklyFrequencyWithLimit", "runModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;", "dailyDistance", "maxDailyDistance", "runHistoryConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "userSex", "(Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;ILjava/lang/Integer;Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;I)I", "calculateIntersectionDistance", "bmiMin", "bmiMax", "schoolMin", "calculateNeededRunCount", "(Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;ILjava/lang/Integer;)I", "calculateRealisticCompletionCount", "availableDaysPerWeek", "calculateRecommendedWeeklyFrequency", "calculateRemainingDays", com.heytap.mcssdk.constant.b.t, "", "runDateWeek", "", "calculateRemainingGoal", "calculateSmartRemainingDays", "calculateThisWeekAvailableDays", "currentDayOfWeek", "calculateTotalRunCount", "calculateTotalRunCountWithAvailableDays", "availableWeekdays", "calculateTotalWeeks", com.heytap.mcssdk.constant.b.s, "calculateWeeklyFrequency", "totalRunCount", "totalWeeks", "maleWeekTimeUpper", "femaleWeekTimeUpper", "calculateWeeklyFrequencyDefault", "calculateWeeklyFrequencyDefaultWithAvailableDays", "canPlanAchieveGoal", "canPlanAchieveGoalWithAvailableDays", "checkWeeklyLimit", "checkWeeklyLimitWithUserInfo", "findOptimalSolution", "Lcom/zjwh/android_wh_physicalfitness/utils/RunPlanCalculator$OptimalSolution;", "remainingGoal", "currentDailyDistance", "currentWeeklyFrequency", "formatDate", "timestamp", "generateRecommendedWeekPatterns", "getAvailableDaysPerWeek", "getDailyUpper", "getLimitedRecommendedWeeklyFrequency", "dynamicRecommendedFrequency", "getRecommendedDistanceByBMI", "Lkotlin/Pair;", "getRecommendedDistanceByGoal", "goalType", "Lcom/zjwh/android_wh_physicalfitness/entity/RunPlanGoalType;", "bmiRecommended", "getRecommendedDistanceByGoalMethod", "goalMethod", "getRecommendedDistanceByGoalMethodWithSchoolConstraints", "schoolMinDistance", "schoolMaxDistance", "(IDILjava/lang/Integer;)I", "getRecommendedFrequencyByBMI", "getRecommendedFrequencyByGoal", "getRemainingDays", "getSchoolMaxDistance", "getSchoolMinDistance", "getSemesterDays", "getUserWeeklyLimit", "getWeeklyLower", "getWeeklyUpper", "isTodayInRunDateWeek", "OptimalSolution", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunPlanCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanCalculator.kt\ncom/zjwh/android_wh_physicalfitness/utils/RunPlanCalculator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1423:1\n1#2:1424\n766#3:1425\n857#3,2:1426\n*S KotlinDebug\n*F\n+ 1 RunPlanCalculator.kt\ncom/zjwh/android_wh_physicalfitness/utils/RunPlanCalculator\n*L\n434#1:1425\n434#1:1426,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanCalculator {

    @NotNull
    public static final RunPlanCalculator INSTANCE = new RunPlanCalculator();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/RunPlanCalculator$OptimalSolution;", "", "dailyDistance", "", "weeklyFrequency", "", "(ILjava/util/List;)V", "getDailyDistance", "()I", "getWeeklyFrequency", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class OptimalSolution {
        private final int dailyDistance;

        @NotNull
        private final List<Integer> weeklyFrequency;

        public OptimalSolution(int i, @NotNull List<Integer> weeklyFrequency) {
            Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
            this.dailyDistance = i;
            this.weeklyFrequency = weeklyFrequency;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OptimalSolution copy$default(OptimalSolution optimalSolution, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = optimalSolution.dailyDistance;
            }
            if ((i2 & 2) != 0) {
                list = optimalSolution.weeklyFrequency;
            }
            return optimalSolution.copy(i, list);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDailyDistance() {
            return this.dailyDistance;
        }

        @NotNull
        public final List<Integer> component2() {
            return this.weeklyFrequency;
        }

        @NotNull
        public final OptimalSolution copy(int dailyDistance, @NotNull List<Integer> weeklyFrequency) {
            Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
            return new OptimalSolution(dailyDistance, weeklyFrequency);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OptimalSolution)) {
                return false;
            }
            OptimalSolution optimalSolution = (OptimalSolution) other;
            return this.dailyDistance == optimalSolution.dailyDistance && Intrinsics.areEqual(this.weeklyFrequency, optimalSolution.weeklyFrequency);
        }

        public final int getDailyDistance() {
            return this.dailyDistance;
        }

        @NotNull
        public final List<Integer> getWeeklyFrequency() {
            return this.weeklyFrequency;
        }

        public int hashCode() {
            return (Integer.hashCode(this.dailyDistance) * 31) + this.weeklyFrequency.hashCode();
        }

        @NotNull
        public String toString() {
            return "OptimalSolution(dailyDistance=" + this.dailyDistance + ", weeklyFrequency=" + this.weeklyFrequency + ")";
        }
    }

    private RunPlanCalculator() {
    }

    private final boolean analyzeGoalCompletion(CampusConfigModel config, SemesterInfoModel semesterInfo, int remainingDays, int weeklyFrequency) {
        String mode = config.getMode();
        if (Intrinsics.areEqual(mode, "TIME")) {
            List<Integer> runDateWeek = config.getRunDateWeek();
            int i = 7;
            if (runDateWeek != null && !runDateWeek.isEmpty() && config.getRunDateWeek().size() != 7) {
                i = config.getRunDateWeek().size();
            }
            if (calculateRealisticCompletionCount(weeklyFrequency, remainingDays, i, config) < semesterInfo.getSemesterGoalCount()) {
                return false;
            }
        } else if (Intrinsics.areEqual(mode, "METER") && (Math.min(config.getMaleDayUpper(), config.getFemaleDayUpper()) / 1000.0f) * remainingDays < semesterInfo.getSemesterGoal() / 1000.0f) {
            return false;
        }
        return true;
    }

    private final float calculateIntersectionDistance(float bmiMin, float bmiMax, float schoolMin, boolean isMale, String mode, float maleDayUpper, float femaleDayUpper) {
        float schoolMaxDistance = getSchoolMaxDistance(isMale, mode, maleDayUpper, femaleDayUpper);
        return (bmiMax < schoolMin || bmiMin > schoolMaxDistance || bmiMax < schoolMaxDistance) ? bmiMax : schoolMaxDistance;
    }

    public static /* synthetic */ int calculateNeededRunCount$default(RunPlanCalculator runPlanCalculator, SemesterInfoModel semesterInfoModel, RunModel runModel, int i, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        return runPlanCalculator.calculateNeededRunCount(semesterInfoModel, runModel, i, num);
    }

    public static /* synthetic */ int calculateRecommendedWeeklyFrequency$default(RunPlanCalculator runPlanCalculator, SemesterInfoModel semesterInfoModel, RunModel runModel, int i, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        return runPlanCalculator.calculateRecommendedWeeklyFrequency(semesterInfoModel, runModel, i, num);
    }

    private final int calculateSmartRemainingDays(long endDate, List<Integer> runDateWeek) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = calendar.get(7);
        long j = ((endDate - currentTimeMillis) / 86400000) - (8 - i);
        long j2 = 7;
        return Math.max(1, (int) (calculateThisWeekAvailableDays(i, runDateWeek) + ((j / j2) * getAvailableDaysPerWeek(runDateWeek)) + Math.min(j % j2, getAvailableDaysPerWeek(runDateWeek))));
    }

    public static /* synthetic */ int getRecommendedDistanceByGoalMethodWithSchoolConstraints$default(RunPlanCalculator runPlanCalculator, int i, double d, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        return runPlanCalculator.getRecommendedDistanceByGoalMethodWithSchoolConstraints(i, d, i2, num);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (r4.equals("METER_AND_INDOOR") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r3 == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r4.equals("METER") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r4.equals("TIME") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r3 == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r4.equals("TIME_AND_INDOOR") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if (r3 == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r3 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final float getSchoolMaxDistance(boolean r3, java.lang.String r4, float r5, float r6) {
        /*
            r2 = this;
            int r0 = r4.hashCode()
            r1 = 1148846080(0x447a0000, float:1000.0)
            switch(r0) {
                case -484264307: goto L37;
                case 2575053: goto L2e;
                case 73249641: goto L22;
                case 479990897: goto L19;
                case 1277227936: goto La;
                default: goto L9;
            }
        L9:
            goto L3f
        La:
            java.lang.String r0 = "INDOORTIME"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L13
            goto L3f
        L13:
            if (r3 == 0) goto L16
            goto L17
        L16:
            r5 = r6
        L17:
            float r5 = r5 / r1
            goto L45
        L19:
            java.lang.String r0 = "METER_AND_INDOOR"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L2b
            goto L3f
        L22:
            java.lang.String r0 = "METER"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L2b
            goto L3f
        L2b:
            if (r3 == 0) goto L16
            goto L17
        L2e:
            java.lang.String r0 = "TIME"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L42
            goto L3f
        L37:
            java.lang.String r0 = "TIME_AND_INDOOR"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L42
        L3f:
            if (r3 == 0) goto L16
            goto L17
        L42:
            if (r3 == 0) goto L16
            goto L17
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator.getSchoolMaxDistance(boolean, java.lang.String, float, float):float");
    }

    public final boolean analyzeGoalCompletionWithConstraints(@NotNull CampusConfigModel config, @NotNull SemesterInfoModel semesterInfo, int remainingDays, int weeklyFrequency) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        String mode = config.getMode();
        if (Intrinsics.areEqual(mode, "TIME")) {
            List<Integer> runDateWeek = config.getRunDateWeek();
            int i = 7;
            if (runDateWeek != null && !runDateWeek.isEmpty() && config.getRunDateWeek().size() != 7) {
                i = config.getRunDateWeek().size();
            }
            if (calculateRealisticCompletionCount(weeklyFrequency, remainingDays, i, config) < semesterInfo.getSemesterGoalCount()) {
                return false;
            }
        } else if (Intrinsics.areEqual(mode, "METER") && (Math.min(config.getMaleDayUpper(), config.getFemaleDayUpper()) / 1000.0f) * remainingDays < semesterInfo.getSemesterGoal() / 1000.0f) {
            return false;
        }
        return true;
    }

    public final int calculateCalories(float distanceKm, float weightKg) {
        return (int) (distanceKm * weightKg * 1.036d);
    }

    public final double calculateCaloriesDouble(float distanceKm, float weightKg) {
        return distanceKm * weightKg * 1.036d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0053, code lost:
    
        if (r28.equals("INDOORTIME") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        r1 = calculateIntersectionDistance(r12, r13, r15, r25, r28, r29, r30);
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0086, code lost:
    
        if (r31 <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0088, code lost:
    
        if (r32 <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008a, code lost:
    
        r3 = (r31 / 1000.0f) / r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0090, code lost:
    
        if (r3 <= 0.0f) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0092, code lost:
    
        r2 = (int) (r3 + 0.99d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009c, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009d, code lost:
    
        r3 = kotlin.comparisons.ComparisonsKt.maxOf(r1, r24, 1.0f, r15, r2);
        r4 = java.lang.System.out;
        r4.println((java.lang.Object) "=== calculateDailyDefaultValue 调试信息 (距离模式) ===");
        r4.println((java.lang.Object) ("bmiMin: " + r12 + ", bmiMax: " + r13));
        r5 = new java.lang.StringBuilder();
        r5.append("schoolMinDistanceKm: ");
        r5.append(r15);
        r4.println((java.lang.Object) r5.toString());
        r4.println((java.lang.Object) ("recommendedDistance: " + r1));
        r4.println((java.lang.Object) ("semesterTargetDaily: " + r24));
        r4.println((java.lang.Object) ("dailyRequiredDistance: " + r2));
        r4.println((java.lang.Object) ("最终结果: " + r3));
        r4.println((java.lang.Object) "=== 调试信息结束 ===");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r28.equals("METER_AND_INDOOR") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r28.equals("METER") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x014a, code lost:
    
        if (r28.equals("TIME") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x015c, code lost:
    
        r2 = java.lang.Math.max(r13, r15);
        r3 = java.lang.Math.max(r2, 1.0f);
        r4 = java.lang.System.out;
        r4.println((java.lang.Object) "=== calculateDailyDefaultValue 调试信息 (次数模式) ===");
        r4.println((java.lang.Object) (r7 + r12 + r8 + r13));
        r5 = new java.lang.StringBuilder();
        r5.append(r9);
        r5.append(r15);
        r4.println((java.lang.Object) r5.toString());
        r4.println((java.lang.Object) (r10 + r2));
        r4.println((java.lang.Object) (r1 + r3));
        r4.println(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x015a, code lost:
    
        if (r28.equals("TIME_AND_INDOOR") != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float calculateDailyDefaultValue(float r23, float r24, boolean r25, float r26, float r27, @org.jetbrains.annotations.NotNull java.lang.String r28, float r29, float r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator.calculateDailyDefaultValue(float, float, boolean, float, float, java.lang.String, float, float, int, int):float");
    }

    public final int calculateDynamicRecommendedWeeklyFrequencyWithLimit(@NotNull SemesterInfoModel semesterInfo, @Nullable RunModel runModel, int dailyDistance, @Nullable Integer maxDailyDistance, @Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        return getLimitedRecommendedWeeklyFrequency(calculateRecommendedWeeklyFrequency(semesterInfo, runModel, dailyDistance, maxDailyDistance), runHistoryConfig, userSex);
    }

    public final int calculateNeededRunCount(@NotNull SemesterInfoModel semesterInfo, @Nullable RunModel runModel, int dailyDistance, @Nullable Integer maxDailyDistance) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        float calculateRemainingGoal = calculateRemainingGoal(semesterInfo, runModel);
        int goalMethod = semesterInfo.getGoalMethod();
        if (goalMethod != 0) {
            if (goalMethod != 1) {
                return 0;
            }
            return (int) calculateRemainingGoal;
        }
        if (maxDailyDistance != null) {
            dailyDistance = Math.min(dailyDistance, maxDailyDistance.intValue());
        }
        return (int) Math.ceil(calculateRemainingGoal / dailyDistance);
    }

    public final int calculateRealisticCompletionCount(int weeklyFrequency, int remainingDays, int availableDaysPerWeek, @NotNull CampusConfigModel config) {
        Intrinsics.checkNotNullParameter(config, "config");
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = calendar.get(7);
        int calculateThisWeekAvailableDays = calculateThisWeekAvailableDays(i, config.getRunDateWeek());
        int i2 = remainingDays - (8 - i);
        int min = Math.min(weeklyFrequency, calculateThisWeekAvailableDays);
        int min2 = (i2 / 7) * Math.min(weeklyFrequency, availableDaysPerWeek);
        return min + min2 + Math.min(weeklyFrequency, Math.min(i2 % 7, availableDaysPerWeek)) + (isTodayInRunDateWeek(config.getRunDateWeek()) ? 1 : 0);
    }

    public final int calculateRecommendedWeeklyFrequency(@NotNull SemesterInfoModel semesterInfo, @Nullable RunModel runModel, int dailyDistance, @Nullable Integer maxDailyDistance) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        AppExtendKt.log("calculateRecommendedWeeklyFrequency开始 - goalMethod: " + semesterInfo.getGoalMethod() + ", dailyDistance: " + dailyDistance + ", maxDailyDistance: " + maxDailyDistance);
        float calculateRemainingGoal = calculateRemainingGoal(semesterInfo, runModel);
        int remainingDays = getRemainingDays(semesterInfo);
        AppExtendKt.log("calculateRecommendedWeeklyFrequency - remainingGoal: " + calculateRemainingGoal + ", remainingDays: " + remainingDays);
        int i = (remainingDays + 6) / 7;
        StringBuilder sb = new StringBuilder();
        sb.append("calculateRecommendedWeeklyFrequency - remainingWeeks: ");
        sb.append(i);
        AppExtendKt.log(sb.toString());
        if (i <= 0) {
            AppExtendKt.log("calculateRecommendedWeeklyFrequency - remainingWeeks <= 0，返回最大值7");
            return 7;
        }
        int goalMethod = semesterInfo.getGoalMethod();
        if (goalMethod != 0) {
            if (goalMethod != 1) {
                AppExtendKt.log("calculateRecommendedWeeklyFrequency - 未知goalMethod，返回默认值1");
                return 1;
            }
            AppExtendKt.log("calculateRecommendedWeeklyFrequency - 按次数计算");
            int i2 = ((((int) calculateRemainingGoal) + i) - 1) / i;
            AppExtendKt.log("calculateRecommendedWeeklyFrequency - 按次数计算结果weeklyFrequency: " + i2);
            int coerceIn = RangesKt.coerceIn(i2, 1, 7);
            AppExtendKt.log("calculateRecommendedWeeklyFrequency - 按次数计算最终结果: " + coerceIn);
            return coerceIn;
        }
        if (maxDailyDistance != null) {
            dailyDistance = Math.min(dailyDistance, maxDailyDistance.intValue());
        }
        AppExtendKt.log("calculateRecommendedWeeklyFrequency - 按公里计算，effectiveDailyDistance: " + dailyDistance);
        float f = (float) dailyDistance;
        int ceil = (int) ((float) Math.ceil((double) (((calculateRemainingGoal + f) - ((float) 1)) / f)));
        AppExtendKt.log("calculateRecommendedWeeklyFrequency - neededRuns: " + ceil);
        int i3 = ((ceil + i) - 1) / i;
        AppExtendKt.log("calculateRecommendedWeeklyFrequency - 按公里计算结果weeklyFrequency: " + i3);
        int coerceIn2 = RangesKt.coerceIn(i3, 1, 7);
        AppExtendKt.log("calculateRecommendedWeeklyFrequency - 按公里计算最终结果: " + coerceIn2);
        return coerceIn2;
    }

    public final int calculateRemainingDays(long endDate, @Nullable List<Integer> runDateWeek) {
        return calculateSmartRemainingDays(endDate, runDateWeek);
    }

    public final float calculateRemainingGoal(@NotNull SemesterInfoModel semesterInfo, @Nullable RunModel runModel) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        int goalMethod = semesterInfo.getGoalMethod();
        if (goalMethod == 0) {
            return RangesKt.coerceAtLeast((semesterInfo.getSemesterGoal() - ((runModel != null ? (float) runModel.getValidTotalDis() : 0.0f) * 1000)) / 1000.0f, 0.0f);
        }
        if (goalMethod != 1) {
            return 0.0f;
        }
        return RangesKt.coerceAtLeast(semesterInfo.getSemesterGoalCount() - (runModel != null ? runModel.getValidTotalCount() : 0), 0);
    }

    public final int calculateThisWeekAvailableDays(int currentDayOfWeek, @Nullable List<Integer> runDateWeek) {
        if (getAvailableDaysPerWeek(runDateWeek) == 7) {
            return Math.max(0, 8 - currentDayOfWeek);
        }
        int i = 8 - currentDayOfWeek;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = (currentDayOfWeek + i3) % 7;
            if (i4 == 0) {
                i4 = 7;
            }
            if (runDateWeek != null && runDateWeek.contains(Integer.valueOf(i4))) {
                i2++;
            }
        }
        return i2;
    }

    public final int calculateTotalRunCount(@NotNull SemesterInfoModel semesterInfo, int dailyDistance, @NotNull List<Integer> weeklyFrequency) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        Calendar calendar = Calendar.getInstance();
        int i = 0;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(semesterInfo.getEndDate());
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        Object clone = calendar.clone();
        Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar3 = (Calendar) clone;
        while (true) {
            if (!calendar3.before(calendar2) && !Intrinsics.areEqual(calendar3, calendar2)) {
                return i;
            }
            int i2 = calendar3.get(7);
            if (weeklyFrequency.contains(Integer.valueOf(i2 != 1 ? i2 - 1 : 7))) {
                i++;
            }
            calendar3.add(5, 1);
        }
    }

    public final int calculateTotalRunCountWithAvailableDays(@NotNull SemesterInfoModel semesterInfo, int dailyDistance, @NotNull List<Integer> weeklyFrequency, @NotNull List<Integer> availableWeekdays) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
        if (availableWeekdays.isEmpty()) {
            return calculateTotalRunCount(semesterInfo, dailyDistance, weeklyFrequency);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : weeklyFrequency) {
            if (availableWeekdays.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        return calculateTotalRunCount(semesterInfo, dailyDistance, arrayList);
    }

    public final int calculateTotalWeeks(long startDate, long endDate) {
        return Math.max(1, (int) (((endDate - startDate) / 86400000) / 7));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r10.equals("INDOORTIME") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r8 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        r11 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r11 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return java.lang.Math.max(1, java.lang.Math.min(r6, 7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return java.lang.Math.max(1, java.lang.Math.min(r6, java.lang.Math.min((int) r11, 7)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r10.equals("METER_AND_INDOOR") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r10.equals("METER") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r10.equals("TIME") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        if (r8 == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        r11 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if (r11 != 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return java.lang.Math.max(1, java.lang.Math.min(r6, r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return java.lang.Math.max(1, java.lang.Math.min(r6, java.lang.Math.min((int) r11, r7)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        if (r10.equals("TIME_AND_INDOOR") != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int calculateWeeklyFrequency(int r6, float r7, boolean r8, @org.jetbrains.annotations.Nullable java.util.List<java.lang.Integer> r9, @org.jetbrains.annotations.NotNull java.lang.String r10, long r11, long r13) {
        /*
            r5 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r1 = 1
            r2 = 7
            if (r0 >= 0) goto L15
            float r6 = (float) r2
            float r7 = r7 * r6
            int r6 = (int) r7
            int r6 = java.lang.Math.max(r1, r6)
            return r6
        L15:
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L24
            float r6 = (float) r6
            float r6 = r6 / r7
            double r6 = (double) r6
            double r6 = java.lang.Math.ceil(r6)
            float r6 = (float) r6
            int r6 = (int) r6
            goto L25
        L24:
            r6 = r1
        L25:
            r7 = r9
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto L37
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L31
            goto L37
        L31:
            int r7 = r9.size()
            if (r7 != r2) goto L39
        L37:
            r7 = r2
            goto L3d
        L39:
            int r7 = r9.size()
        L3d:
            int r9 = r10.hashCode()
            r3 = 0
            switch(r9) {
                case -484264307: goto L8c;
                case 2575053: goto L83;
                case 73249641: goto L5b;
                case 479990897: goto L52;
                case 1277227936: goto L48;
                default: goto L46;
            }
        L46:
            goto Lb3
        L48:
            java.lang.String r7 = "INDOORTIME"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L64
            goto Lb3
        L52:
            java.lang.String r7 = "METER_AND_INDOOR"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L64
            goto Lb3
        L5b:
            java.lang.String r7 = "METER"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L64
            goto Lb3
        L64:
            if (r8 == 0) goto L67
            goto L68
        L67:
            r11 = r13
        L68:
            int r7 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r7 != 0) goto L75
            int r6 = java.lang.Math.min(r6, r2)
            int r6 = java.lang.Math.max(r1, r6)
            goto Lbb
        L75:
            int r7 = (int) r11
            int r7 = java.lang.Math.min(r7, r2)
            int r6 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r1, r6)
            goto Lbb
        L83:
            java.lang.String r9 = "TIME"
            boolean r9 = r10.equals(r9)
            if (r9 != 0) goto L94
            goto Lb3
        L8c:
            java.lang.String r9 = "TIME_AND_INDOOR"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto Lb3
        L94:
            if (r8 == 0) goto L97
            goto L98
        L97:
            r11 = r13
        L98:
            int r8 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r8 != 0) goto La5
            int r6 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r1, r6)
            goto Lbb
        La5:
            int r8 = (int) r11
            int r7 = java.lang.Math.min(r8, r7)
            int r6 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r1, r6)
            goto Lbb
        Lb3:
            int r6 = java.lang.Math.min(r6, r2)
            int r6 = java.lang.Math.max(r1, r6)
        Lbb:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator.calculateWeeklyFrequency(int, float, boolean, java.util.List, java.lang.String, long, long):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0088, code lost:
    
        return r0;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.Integer> calculateWeeklyFrequencyDefault(int r10) {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            r1 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r1 = 7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r2 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            switch(r10) {
                case 1: goto L85;
                case 2: goto L77;
                case 3: goto L69;
                case 4: goto L5b;
                case 5: goto L4d;
                case 6: goto L3d;
                case 7: goto L27;
                default: goto L26;
            }
        L26:
            goto L88
        L27:
            r10 = 6
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r5 = r7
            r7 = r10
            r8 = r1
            java.lang.Integer[] r10 = new java.lang.Integer[]{r2, r3, r4, r5, r6, r7, r8}
            java.util.List r10 = kotlin.collections.CollectionsKt.listOf(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            goto L88
        L3d:
            r5 = r6
            r6 = r1
            java.lang.Integer[] r10 = new java.lang.Integer[]{r2, r3, r4, r5, r6, r7}
            java.util.List r10 = kotlin.collections.CollectionsKt.listOf(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            goto L88
        L4d:
            java.lang.Integer[] r10 = new java.lang.Integer[]{r2, r3, r4, r6, r1}
            java.util.List r10 = kotlin.collections.CollectionsKt.listOf(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            goto L88
        L5b:
            java.lang.Integer[] r10 = new java.lang.Integer[]{r2, r4, r6, r1}
            java.util.List r10 = kotlin.collections.CollectionsKt.listOf(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            goto L88
        L69:
            java.lang.Integer[] r10 = new java.lang.Integer[]{r2, r4, r6}
            java.util.List r10 = kotlin.collections.CollectionsKt.listOf(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            goto L88
        L77:
            java.lang.Integer[] r10 = new java.lang.Integer[]{r2, r4}
            java.util.List r10 = kotlin.collections.CollectionsKt.listOf(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            goto L88
        L85:
            r0.add(r2)
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator.calculateWeeklyFrequencyDefault(int):java.util.List");
    }

    @NotNull
    public final List<Integer> calculateWeeklyFrequencyDefaultWithAvailableDays(int weeklyFrequency, @NotNull List<Integer> availableWeekdays) {
        List<Integer> listOf;
        Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
        AppExtendKt.log("calculateWeeklyFrequencyDefaultWithAvailableDays开始 - weeklyFrequency: " + weeklyFrequency + ", availableWeekdays: " + availableWeekdays);
        int size = availableWeekdays.size();
        int min = Math.min(weeklyFrequency, size);
        AppExtendKt.log("calculateWeeklyFrequencyDefaultWithAvailableDays - maxWeeklyFrequency: " + size + ", targetFrequency: " + min);
        switch (min) {
            case 1:
                listOf = CollectionsKt.listOf(availableWeekdays.get(0));
                break;
            case 2:
                listOf = CollectionsKt.listOf((Object[]) new Integer[]{availableWeekdays.get(0), availableWeekdays.get(2)});
                break;
            case 3:
                listOf = CollectionsKt.listOf((Object[]) new Integer[]{availableWeekdays.get(0), availableWeekdays.get(2), availableWeekdays.get(4)});
                break;
            case 4:
                if (availableWeekdays.size() < 4) {
                    listOf = CollectionsKt.take(availableWeekdays, 4);
                    break;
                } else {
                    listOf = CollectionsKt.listOf((Object[]) new Integer[]{availableWeekdays.get(0), availableWeekdays.get(1), availableWeekdays.get(2), availableWeekdays.get(3)});
                    break;
                }
            case 5:
                if (availableWeekdays.size() < 5) {
                    listOf = CollectionsKt.take(availableWeekdays, 5);
                    break;
                } else {
                    listOf = CollectionsKt.listOf((Object[]) new Integer[]{availableWeekdays.get(0), availableWeekdays.get(1), availableWeekdays.get(2), availableWeekdays.get(3), availableWeekdays.get(4)});
                    break;
                }
            case 6:
                if (availableWeekdays.size() < 6) {
                    listOf = CollectionsKt.take(availableWeekdays, 6);
                    break;
                } else {
                    listOf = CollectionsKt.listOf((Object[]) new Integer[]{availableWeekdays.get(0), availableWeekdays.get(1), availableWeekdays.get(2), availableWeekdays.get(3), availableWeekdays.get(4), availableWeekdays.get(5)});
                    break;
                }
            case 7:
                if (availableWeekdays.size() < 7) {
                    listOf = CollectionsKt.take(availableWeekdays, 7);
                    break;
                } else {
                    listOf = CollectionsKt.listOf((Object[]) new Integer[]{availableWeekdays.get(0), availableWeekdays.get(1), availableWeekdays.get(2), availableWeekdays.get(3), availableWeekdays.get(4), availableWeekdays.get(5), availableWeekdays.get(6)});
                    break;
                }
            default:
                listOf = CollectionsKt.take(availableWeekdays, min);
                break;
        }
        AppExtendKt.log("calculateWeeklyFrequencyDefaultWithAvailableDays - 直接从availableWeekdays选择" + min + " 天，结果: " + listOf);
        return listOf;
    }

    public final boolean canPlanAchieveGoal(@NotNull SemesterInfoModel semesterInfo, @Nullable RunModel runModel, int dailyDistance, @NotNull List<Integer> weeklyFrequency) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        float calculateRemainingGoal = calculateRemainingGoal(semesterInfo, runModel);
        int calculateTotalRunCount = calculateTotalRunCount(semesterInfo, dailyDistance, weeklyFrequency);
        int goalMethod = semesterInfo.getGoalMethod();
        if (goalMethod != 0) {
            if (goalMethod != 1 || calculateTotalRunCount < calculateRemainingGoal) {
                return false;
            }
        } else if (calculateTotalRunCount * dailyDistance < calculateRemainingGoal) {
            return false;
        }
        return true;
    }

    public final boolean canPlanAchieveGoalWithAvailableDays(@NotNull SemesterInfoModel semesterInfo, @Nullable RunModel runModel, int dailyDistance, @NotNull List<Integer> weeklyFrequency, @NotNull List<Integer> availableWeekdays, @Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
        float calculateRemainingGoal = calculateRemainingGoal(semesterInfo, runModel);
        int calculateTotalRunCountWithAvailableDays = calculateTotalRunCountWithAvailableDays(semesterInfo, dailyDistance, weeklyFrequency, availableWeekdays);
        if (!checkWeeklyLimit(weeklyFrequency.size(), runHistoryConfig, userSex)) {
            return false;
        }
        int goalMethod = semesterInfo.getGoalMethod();
        if (goalMethod != 0) {
            if (goalMethod != 1 || calculateTotalRunCountWithAvailableDays < calculateRemainingGoal) {
                return false;
            }
        } else if (calculateTotalRunCountWithAvailableDays * dailyDistance < calculateRemainingGoal) {
            return false;
        }
        return true;
    }

    public final boolean checkWeeklyLimit(int weeklyFrequency, @Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        if (runHistoryConfig == null) {
            return true;
        }
        long femaleWeekTimeUpper = userSex == 0 ? runHistoryConfig.getCampusConfigModel().getFemaleWeekTimeUpper() : runHistoryConfig.getCampusConfigModel().getMaleWeekTimeUpper();
        return femaleWeekTimeUpper <= 0 || ((long) weeklyFrequency) <= femaleWeekTimeUpper;
    }

    public final boolean checkWeeklyLimitWithUserInfo(int weeklyFrequency, @Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        long userWeeklyLimit = getUserWeeklyLimit(runHistoryConfig, userSex);
        return userWeeklyLimit <= 0 || ((long) weeklyFrequency) <= userWeeklyLimit;
    }

    @NotNull
    public final OptimalSolution findOptimalSolution(@NotNull SemesterInfoModel semesterInfo, int remainingGoal, int remainingDays, int currentDailyDistance, @NotNull List<Integer> currentWeeklyFrequency, @NotNull List<Integer> availableWeekdays, int maxDailyDistance, @Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        String str;
        String str2;
        int i = remainingDays;
        int i2 = maxDailyDistance;
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Intrinsics.checkNotNullParameter(currentWeeklyFrequency, "currentWeeklyFrequency");
        Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
        int goalMethod = semesterInfo.getGoalMethod();
        StringBuilder sb = new StringBuilder();
        sb.append("findOptimalSolution开始 - remainingGoal: ");
        sb.append(remainingGoal);
        sb.append(", remainingDays: ");
        sb.append(i);
        sb.append(", currentDailyDistance: ");
        sb.append(currentDailyDistance);
        sb.append(", currentWeeklyFrequency: ");
        sb.append(currentWeeklyFrequency);
        sb.append(", availableWeekdays: ");
        sb.append(availableWeekdays);
        sb.append(", maxDailyDistance: ");
        sb.append(i2);
        String str3 = ", goalMethod: ";
        sb.append(", goalMethod: ");
        sb.append(goalMethod);
        AppExtendKt.log(sb.toString());
        long userWeeklyLimit = getUserWeeklyLimit(runHistoryConfig, userSex);
        AppExtendKt.log("findOptimalSolution - 周上限限制: " + userWeeklyLimit);
        int i3 = currentDailyDistance;
        while (i3 <= i2) {
            int i4 = semesterInfo.getGoalMethod() != 0 ? remainingGoal : ((remainingGoal + i3) - 1) / i3;
            int i5 = (i + 6) / 7;
            AppExtendKt.log("findOptimalSolution循环 - testDailyDistance: " + i3 + ", neededRuns: " + i4 + ", availableWeeks: " + i5 + str3 + semesterInfo.getGoalMethod());
            if (i5 > 0) {
                if (userWeeklyLimit > 0) {
                    int min = Math.min((int) userWeeklyLimit, availableWeekdays.size());
                    AppExtendKt.log("findOptimalSolution - 周上限优先策略，maxPossibleFrequency: " + min);
                    while (min > 0) {
                        int calculateTotalRunCountWithAvailableDays = calculateTotalRunCountWithAvailableDays(semesterInfo, i3, calculateWeeklyFrequencyDefaultWithAvailableDays(min, availableWeekdays), availableWeekdays);
                        int goalMethod2 = semesterInfo.getGoalMethod();
                        if (goalMethod2 != 0) {
                            str2 = str3;
                            if (goalMethod2 != 1) {
                                continue;
                            } else {
                                AppExtendKt.log("findOptimalSolution - 测试周频" + min + "，按次数计算，totalRunCount: " + calculateTotalRunCountWithAvailableDays + ", remainingGoal: " + remainingGoal);
                                if (calculateTotalRunCountWithAvailableDays >= remainingGoal) {
                                    AppExtendKt.log("findOptimalSolution - 找到可行周频: " + min);
                                    return new OptimalSolution(i3, calculateWeeklyFrequencyDefaultWithAvailableDays(min, availableWeekdays));
                                }
                            }
                            min--;
                            str3 = str2;
                        } else {
                            str2 = str3;
                            int i6 = calculateTotalRunCountWithAvailableDays * i3;
                            AppExtendKt.log("findOptimalSolution - 测试周频" + min + "，按公里计算，totalRunCount: " + calculateTotalRunCountWithAvailableDays + ", totalDistance: " + i6 + ", remainingGoal: " + remainingGoal);
                            if (i6 >= remainingGoal) {
                                AppExtendKt.log("findOptimalSolution - 找到可行周频: " + min);
                                return new OptimalSolution(i3, calculateWeeklyFrequencyDefaultWithAvailableDays(min, availableWeekdays));
                            }
                            min--;
                            str3 = str2;
                        }
                    }
                    str = str3;
                } else {
                    str = str3;
                    int i7 = ((i4 + i5) - 1) / i5;
                    AppExtendKt.log("findOptimalSolution - 无周上限限制，使用时间约束，minWeeklyFrequency: " + i7);
                    if (i7 <= availableWeekdays.size()) {
                        List<Integer> calculateWeeklyFrequencyDefaultWithAvailableDays = calculateWeeklyFrequencyDefaultWithAvailableDays(RangesKt.coerceIn(i7, 1, availableWeekdays.size()), availableWeekdays);
                        AppExtendKt.log("findOptimalSolution - 计算出optimalWeeklyFrequency: " + calculateWeeklyFrequencyDefaultWithAvailableDays);
                        int calculateTotalRunCountWithAvailableDays2 = calculateTotalRunCountWithAvailableDays(semesterInfo, i3, calculateWeeklyFrequencyDefaultWithAvailableDays, availableWeekdays);
                        int goalMethod3 = semesterInfo.getGoalMethod();
                        if (goalMethod3 == 0) {
                            int i8 = calculateTotalRunCountWithAvailableDays2 * i3;
                            AppExtendKt.log("findOptimalSolution验证 - 按公里计算，totalRunCount: " + calculateTotalRunCountWithAvailableDays2 + ", totalDistance: " + i8 + ", remainingGoal: " + remainingGoal);
                            if (i8 >= remainingGoal) {
                                AppExtendKt.log("findOptimalSolution找到可行解 - dailyDistance: " + i3 + ", weeklyFrequency: " + calculateWeeklyFrequencyDefaultWithAvailableDays);
                                return new OptimalSolution(i3, calculateWeeklyFrequencyDefaultWithAvailableDays);
                            }
                        } else if (goalMethod3 == 1) {
                            AppExtendKt.log("findOptimalSolution验证 - 按次数计算，totalRunCount: " + calculateTotalRunCountWithAvailableDays2 + ", remainingGoal: " + remainingGoal);
                            if (calculateTotalRunCountWithAvailableDays2 >= remainingGoal) {
                                AppExtendKt.log("findOptimalSolution找到可行解 - dailyDistance: " + i3 + ", weeklyFrequency: " + calculateWeeklyFrequencyDefaultWithAvailableDays);
                                return new OptimalSolution(i3, calculateWeeklyFrequencyDefaultWithAvailableDays);
                            }
                        }
                    }
                }
                AppExtendKt.log("findOptimalSolution - 当前每日距离" + i3 + " 没有找到可行解，增加每日距离");
            } else {
                str = str3;
            }
            i3++;
            i = remainingDays;
            str3 = str;
        }
        AppExtendKt.log("findOptimalSolution - 未找到完全达标解，使用最大距离方案");
        int min2 = userWeeklyLimit > 0 ? (int) Math.min(availableWeekdays.size(), userWeeklyLimit) : availableWeekdays.size();
        List<Integer> calculateWeeklyFrequencyDefaultWithAvailableDays2 = calculateWeeklyFrequencyDefaultWithAvailableDays(min2, availableWeekdays);
        if (i2 <= 0) {
            i2 = Math.max(currentDailyDistance, 1);
        }
        AppExtendKt.log("findOptimalSolution返回最大距离解 - finalDailyDistance: " + i2 + ", maxDistanceWeeklyFrequency: " + calculateWeeklyFrequencyDefaultWithAvailableDays2 + ", maxAllowedFrequency: " + min2);
        return new OptimalSolution(i2, calculateWeeklyFrequencyDefaultWithAvailableDays2);
    }

    @NotNull
    public final String formatDate(long timestamp) {
        String format = new SimpleDateFormat("yyyy-MM-dd").format(new Date(timestamp));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @NotNull
    public final List<Integer> generateRecommendedWeekPatterns(int weeklyFrequency) {
        switch (weeklyFrequency) {
            case 1:
                return CollectionsKt.listOf(1);
            case 2:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 4});
            case 3:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 3, 5});
            case 4:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 4, 6});
            case 5:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 5, 7});
            case 6:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6});
            case 7:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
            default:
                return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        }
    }

    public final int getAvailableDaysPerWeek(@Nullable List<Integer> runDateWeek) {
        List<Integer> list = runDateWeek;
        if (list == null || list.isEmpty() || runDateWeek.size() == 7) {
            return 7;
        }
        return runDateWeek.size();
    }

    public final float getDailyUpper(boolean isMale, float maleDayUpper, float femaleDayUpper) {
        return isMale ? maleDayUpper : femaleDayUpper;
    }

    public final int getLimitedRecommendedWeeklyFrequency(int dynamicRecommendedFrequency, @Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        long userWeeklyLimit = getUserWeeklyLimit(runHistoryConfig, userSex);
        return userWeeklyLimit > 0 ? (int) Math.min(dynamicRecommendedFrequency, userWeeklyLimit) : dynamicRecommendedFrequency;
    }

    @NotNull
    public final Pair<Float, Float> getRecommendedDistanceByBMI(float bmi) {
        Float valueOf = Float.valueOf(3.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        if (bmi > 18.4f && bmi <= 23.9f) {
            return new Pair<>(Float.valueOf(2.0f), Float.valueOf(5.0f));
        }
        return new Pair<>(valueOf2, valueOf);
    }

    public final int getRecommendedDistanceByGoal(@NotNull RunPlanGoalType goalType, int bmiRecommended) {
        Intrinsics.checkNotNullParameter(goalType, "goalType");
        return bmiRecommended;
    }

    public final int getRecommendedDistanceByGoalMethod(int goalMethod, double bmi) {
        if (goalMethod != 0 && goalMethod == 1) {
            return BMICalculator.INSTANCE.getRecommendedDailyDistanceMax(bmi);
        }
        return BMICalculator.INSTANCE.getRecommendedDailyDistance(bmi);
    }

    public final int getRecommendedDistanceByGoalMethodWithSchoolConstraints(int goalMethod, double bmi, int schoolMinDistance, @Nullable Integer schoolMaxDistance) {
        return BMICalculator.INSTANCE.getRecommendedDistanceWithSchoolConstraints(bmi, schoolMinDistance, schoolMaxDistance, goalMethod);
    }

    public final int getRecommendedFrequencyByBMI(float bmi) {
        return 1;
    }

    public final int getRecommendedFrequencyByGoal(@NotNull RunPlanGoalType goalType, int bmiRecommended) {
        Intrinsics.checkNotNullParameter(goalType, "goalType");
        return bmiRecommended;
    }

    public final int getRemainingDays(@NotNull SemesterInfoModel semesterInfo) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(semesterInfo.getEndDate());
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return ((int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000)) + 1;
    }

    public final int getSchoolMinDistance(float femaleMinSingleDis, float maleMinSingleDis, int userSex) {
        if (userSex != 0) {
            femaleMinSingleDis = maleMinSingleDis;
        }
        if (femaleMinSingleDis <= 0.0f) {
            return 1;
        }
        return Math.max((int) Math.ceil(femaleMinSingleDis / 1000.0d), 1);
    }

    public final int getSemesterDays(@NotNull SemesterInfoModel semesterInfo) {
        Intrinsics.checkNotNullParameter(semesterInfo, "semesterInfo");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(semesterInfo.getStartDate());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(semesterInfo.getEndDate());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return ((int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000)) + 1;
    }

    public final long getUserWeeklyLimit(@Nullable RunHistoryConfig runHistoryConfig, int userSex) {
        if (runHistoryConfig != null) {
            return userSex == 0 ? runHistoryConfig.getCampusConfigModel().getFemaleWeekTimeUpper() : runHistoryConfig.getCampusConfigModel().getMaleWeekTimeUpper();
        }
        return 0L;
    }

    public final float getWeeklyLower(boolean isMale, float maleMinSingleDis, float femaleMinSingleDis) {
        return isMale ? maleMinSingleDis : femaleMinSingleDis;
    }

    public final long getWeeklyUpper(boolean isMale, long maleWeekTimeUpper, long femaleWeekTimeUpper) {
        return isMale ? maleWeekTimeUpper : femaleWeekTimeUpper;
    }

    public final boolean isTodayInRunDateWeek(@Nullable List<Integer> runDateWeek) {
        List<Integer> list = runDateWeek;
        if (list == null || list.isEmpty()) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = calendar.get(7);
        return runDateWeek.contains(Integer.valueOf(i != 1 ? i - 1 : 7));
    }
}
