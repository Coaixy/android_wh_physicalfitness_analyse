package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.huawei.hms.hihealth.data.Field;
import com.huawei.openalliance.ad.constant.br;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed;", "Ljava/io/Serializable;", "()V", "NoMall", "OnlyTime", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed$NoMall;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed$OnlyTime;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class AiSportReportSealed implements Serializable {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed$NoMall;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed;", br.f.h, "", "source", "sportTime", "speed", Field.NUTRIENTS_FACTS_CALORIES, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCalories", "()Ljava/lang/String;", "getEndTime", "getSource", "getSpeed", "getSportTime", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class NoMall extends AiSportReportSealed {

        @NotNull
        private final String calories;

        @NotNull
        private final String endTime;

        @NotNull
        private final String source;

        @NotNull
        private final String speed;

        @NotNull
        private final String sportTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoMall(@NotNull String endTime, @NotNull String source, @NotNull String sportTime, @NotNull String speed, @NotNull String calories) {
            super(null);
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sportTime, "sportTime");
            Intrinsics.checkNotNullParameter(speed, "speed");
            Intrinsics.checkNotNullParameter(calories, "calories");
            this.endTime = endTime;
            this.source = source;
            this.sportTime = sportTime;
            this.speed = speed;
            this.calories = calories;
        }

        @NotNull
        public final String getCalories() {
            return this.calories;
        }

        @NotNull
        public final String getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final String getSource() {
            return this.source;
        }

        @NotNull
        public final String getSpeed() {
            return this.speed;
        }

        @NotNull
        public final String getSportTime() {
            return this.sportTime;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed$OnlyTime;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportReportSealed;", br.f.h, "", "source", "sportTime", "effectivePercent", Field.NUTRIENTS_FACTS_CALORIES, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCalories", "()Ljava/lang/String;", "getEffectivePercent", "getEndTime", "getSource", "getSportTime", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class OnlyTime extends AiSportReportSealed {

        @NotNull
        private final String calories;

        @NotNull
        private final String effectivePercent;

        @NotNull
        private final String endTime;

        @NotNull
        private final String source;

        @NotNull
        private final String sportTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnlyTime(@NotNull String endTime, @NotNull String source, @NotNull String sportTime, @NotNull String effectivePercent, @NotNull String calories) {
            super(null);
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sportTime, "sportTime");
            Intrinsics.checkNotNullParameter(effectivePercent, "effectivePercent");
            Intrinsics.checkNotNullParameter(calories, "calories");
            this.endTime = endTime;
            this.source = source;
            this.sportTime = sportTime;
            this.effectivePercent = effectivePercent;
            this.calories = calories;
        }

        @NotNull
        public final String getCalories() {
            return this.calories;
        }

        @NotNull
        public final String getEffectivePercent() {
            return this.effectivePercent;
        }

        @NotNull
        public final String getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final String getSource() {
            return this.source;
        }

        @NotNull
        public final String getSportTime() {
            return this.sportTime;
        }
    }

    public /* synthetic */ AiSportReportSealed(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AiSportReportSealed() {
    }
}
