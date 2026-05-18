package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/EvaluationCriteria;", "", "minDays", "", "maxDays", "score", "(Ljava/lang/Integer;Ljava/lang/Integer;I)V", "getMaxDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinDays", "getScore", "()I", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;I)Lcom/zjwh/android_wh_physicalfitness/entity/EvaluationCriteria;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class EvaluationCriteria {

    @Nullable
    private final Integer maxDays;

    @Nullable
    private final Integer minDays;
    private final int score;

    public EvaluationCriteria(@Nullable Integer num, @Nullable Integer num2, int i) {
        this.minDays = num;
        this.maxDays = num2;
        this.score = i;
    }

    public static /* synthetic */ EvaluationCriteria copy$default(EvaluationCriteria evaluationCriteria, Integer num, Integer num2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = evaluationCriteria.minDays;
        }
        if ((i2 & 2) != 0) {
            num2 = evaluationCriteria.maxDays;
        }
        if ((i2 & 4) != 0) {
            i = evaluationCriteria.score;
        }
        return evaluationCriteria.copy(num, num2, i);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getMinDays() {
        return this.minDays;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getMaxDays() {
        return this.maxDays;
    }

    /* renamed from: component3, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    @NotNull
    public final EvaluationCriteria copy(@Nullable Integer minDays, @Nullable Integer maxDays, int score) {
        return new EvaluationCriteria(minDays, maxDays, score);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluationCriteria)) {
            return false;
        }
        EvaluationCriteria evaluationCriteria = (EvaluationCriteria) other;
        return Intrinsics.areEqual(this.minDays, evaluationCriteria.minDays) && Intrinsics.areEqual(this.maxDays, evaluationCriteria.maxDays) && this.score == evaluationCriteria.score;
    }

    @Nullable
    public final Integer getMaxDays() {
        return this.maxDays;
    }

    @Nullable
    public final Integer getMinDays() {
        return this.minDays;
    }

    public final int getScore() {
        return this.score;
    }

    public int hashCode() {
        Integer num = this.minDays;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.maxDays;
        return ((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.score);
    }

    @NotNull
    public String toString() {
        return "EvaluationCriteria(minDays=" + this.minDays + ", maxDays=" + this.maxDays + ", score=" + this.score + ")";
    }
}
