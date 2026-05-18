package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\u0004\u001a\u00020\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\u0018J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/Score;", "", "finishCount", "", "goalCount", "model", "sportName", "", "sportId", "(IIILjava/lang/String;I)V", "getFinishCount", "()I", "getGoalCount", "getModel", "getSportId", "getSportName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "isStandard", "isTimeModel", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Score {
    private final int finishCount;
    private final int goalCount;
    private final int model;
    private final int sportId;

    @NotNull
    private final String sportName;

    public Score(int i, int i2, int i3, @NotNull String sportName, int i4) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        this.finishCount = i;
        this.goalCount = i2;
        this.model = i3;
        this.sportName = sportName;
        this.sportId = i4;
    }

    public static /* synthetic */ Score copy$default(Score score, int i, int i2, int i3, String str, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = score.finishCount;
        }
        if ((i5 & 2) != 0) {
            i2 = score.goalCount;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = score.model;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            str = score.sportName;
        }
        String str2 = str;
        if ((i5 & 16) != 0) {
            i4 = score.sportId;
        }
        return score.copy(i, i6, i7, str2, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFinishCount() {
        return this.finishCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getGoalCount() {
        return this.goalCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getModel() {
        return this.model;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSportId() {
        return this.sportId;
    }

    @NotNull
    public final Score copy(int finishCount, int goalCount, int model, @NotNull String sportName, int sportId) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        return new Score(finishCount, goalCount, model, sportName, sportId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Score)) {
            return false;
        }
        Score score = (Score) other;
        return this.finishCount == score.finishCount && this.goalCount == score.goalCount && this.model == score.model && Intrinsics.areEqual(this.sportName, score.sportName) && this.sportId == score.sportId;
    }

    public final int finishCount() {
        return ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(this.finishCount / 1000), Integer.valueOf(this.finishCount)), isTimeModel())).intValue();
    }

    public final int getFinishCount() {
        return this.finishCount;
    }

    public final int getGoalCount() {
        return this.goalCount;
    }

    public final int getModel() {
        return this.model;
    }

    public final int getSportId() {
        return this.sportId;
    }

    @NotNull
    public final String getSportName() {
        return this.sportName;
    }

    public final int goalCount() {
        return ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(this.goalCount * 60), Integer.valueOf(this.goalCount)), isTimeModel())).intValue();
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.finishCount) * 31) + Integer.hashCode(this.goalCount)) * 31) + Integer.hashCode(this.model)) * 31) + this.sportName.hashCode()) * 31) + Integer.hashCode(this.sportId);
    }

    public final boolean isStandard() {
        return finishCount() >= goalCount();
    }

    public final boolean isTimeModel() {
        return this.model == 1;
    }

    @NotNull
    public String toString() {
        return "Score(finishCount=" + this.finishCount + ", goalCount=" + this.goalCount + ", model=" + this.model + ", sportName=" + this.sportName + ", sportId=" + this.sportId + ")";
    }
}
