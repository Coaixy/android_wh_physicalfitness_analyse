package com.zjwh.android_wh_physicalfitness.utils;

import com.zjwh.android_wh_physicalfitness.entity.RunPlanGoalType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ,\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\u0010\u0010\u0015\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\r¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/RunPlanValidator;", "", "()V", "validateDailyDistance", "Lcom/zjwh/android_wh_physicalfitness/utils/RunPlanValidator$ValidationResult;", "distance", "", "minDistance", "validateGoalType", "goalType", "Lcom/zjwh/android_wh_physicalfitness/entity/RunPlanGoalType;", "validateHeight", "height", "", "validateStepOne", "weight", "validateStepThree", "dailyDistance", "weeklyFrequency", "", "minFrequency", "validateStepTwo", "validateWeeklyFrequency", "frequency", "validateWeight", "ValidationResult", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanValidator {

    @NotNull
    public static final RunPlanValidator INSTANCE = new RunPlanValidator();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/RunPlanValidator$ValidationResult;", "", "isValid", "", "message", "", "(ZLjava/lang/String;)V", "()Z", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ValidationResult {
        private final boolean isValid;

        @NotNull
        private final String message;

        public ValidationResult(boolean z, @NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.isValid = z;
            this.message = message;
        }

        public static /* synthetic */ ValidationResult copy$default(ValidationResult validationResult, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = validationResult.isValid;
            }
            if ((i & 2) != 0) {
                str = validationResult.message;
            }
            return validationResult.copy(z, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsValid() {
            return this.isValid;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ValidationResult copy(boolean isValid, @NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ValidationResult(isValid, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationResult)) {
                return false;
            }
            ValidationResult validationResult = (ValidationResult) other;
            return this.isValid == validationResult.isValid && Intrinsics.areEqual(this.message, validationResult.message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isValid) * 31) + this.message.hashCode();
        }

        public final boolean isValid() {
            return this.isValid;
        }

        @NotNull
        public String toString() {
            return "ValidationResult(isValid=" + this.isValid + ", message=" + this.message + ")";
        }
    }

    private RunPlanValidator() {
    }

    @NotNull
    public final ValidationResult validateDailyDistance(int distance, int minDistance) {
        if (distance >= minDistance) {
            return distance > 100 ? new ValidationResult(false, "每日目标不能大于100km") : new ValidationResult(true, "");
        }
        return new ValidationResult(false, "每日目标不能小于" + minDistance + "km");
    }

    @NotNull
    public final ValidationResult validateGoalType(@Nullable RunPlanGoalType goalType) {
        return goalType == null ? new ValidationResult(false, "请选择目标类型") : new ValidationResult(true, "");
    }

    @NotNull
    public final ValidationResult validateHeight(float height) {
        return height <= 0.0f ? new ValidationResult(false, "身高必须大于0") : height < 100.0f ? new ValidationResult(false, "身高不能小于100cm") : height > 250.0f ? new ValidationResult(false, "身高不能大于250cm") : new ValidationResult(true, "");
    }

    @NotNull
    public final ValidationResult validateStepOne(float height, float weight) {
        ValidationResult validateHeight = validateHeight(height);
        if (!validateHeight.isValid()) {
            return validateHeight;
        }
        ValidationResult validateWeight = validateWeight(weight);
        return !validateWeight.isValid() ? validateWeight : new ValidationResult(true, "");
    }

    @NotNull
    public final ValidationResult validateStepThree(int dailyDistance, @NotNull List<Integer> weeklyFrequency, int minDistance, int minFrequency) {
        Intrinsics.checkNotNullParameter(weeklyFrequency, "weeklyFrequency");
        ValidationResult validateDailyDistance = validateDailyDistance(dailyDistance, minDistance);
        if (!validateDailyDistance.isValid()) {
            return validateDailyDistance;
        }
        ValidationResult validateWeeklyFrequency = validateWeeklyFrequency(weeklyFrequency.size(), minFrequency);
        return !validateWeeklyFrequency.isValid() ? validateWeeklyFrequency : new ValidationResult(true, "");
    }

    @NotNull
    public final ValidationResult validateStepTwo(@Nullable RunPlanGoalType goalType) {
        return validateGoalType(goalType);
    }

    @NotNull
    public final ValidationResult validateWeeklyFrequency(int frequency, int minFrequency) {
        if (frequency >= minFrequency) {
            return frequency > 7 ? new ValidationResult(false, "每周频次不能超过7次") : new ValidationResult(true, "");
        }
        return new ValidationResult(false, "每周频次不能少于" + minFrequency + "次");
    }

    @NotNull
    public final ValidationResult validateWeight(float weight) {
        return weight <= 0.0f ? new ValidationResult(false, "体重必须大于0") : weight < 30.0f ? new ValidationResult(false, "体重不能小于30kg") : weight > 200.0f ? new ValidationResult(false, "体重不能大于200kg") : new ValidationResult(true, "");
    }
}
