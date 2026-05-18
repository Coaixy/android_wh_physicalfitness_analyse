package com.zjwh.android_wh_physicalfitness.entity.reduction;

import com.huawei.openalliance.ad.views.PPSLabelView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jm\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\u0006\u0010+\u001a\u00020\u0003J\b\u0010,\u001a\u00020\u0003H\u0002J\u0006\u0010-\u001a\u00020'J\u0006\u0010.\u001a\u00020'J\u0006\u0010/\u001a\u00020'J\u0006\u00100\u001a\u00020'J\u0006\u00101\u001a\u00020\u0003J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0006\u00102\u001a\u00020\u0003J\b\u0010\f\u001a\u00020\u0003H\u0002J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionApplyEntity;", "", "semeterName", "", "morningRunGoal", "", "morningRunReduced", "outRunGoal", "outRunReduced", "indoorGoal", "indoorReduced", "morningRunUnit", "outRunUnit", "indoorUnit", "(Ljava/lang/String;JJJJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIndoorGoal", "()J", "getIndoorReduced", "getIndoorUnit", "()Ljava/lang/String;", "getMorningRunGoal", "getMorningRunReduced", "getMorningRunUnit", "getOutRunGoal", "getOutRunReduced", "getOutRunUnit", "getSemeterName", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "indoorReducedDes", "indoorReducedUnit", "isReductionAll", "isShowIndoorReduced", "isShowMorningRun", "isShowOutRun", "morningRunDes", "outRunDes", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ReductionApplyEntity {
    private final long indoorGoal;
    private final long indoorReduced;

    @NotNull
    private final String indoorUnit;
    private final long morningRunGoal;
    private final long morningRunReduced;

    @NotNull
    private final String morningRunUnit;
    private final long outRunGoal;
    private final long outRunReduced;

    @NotNull
    private final String outRunUnit;

    @NotNull
    private final String semeterName;

    public ReductionApplyEntity(@NotNull String semeterName, long j, long j2, long j3, long j4, long j5, long j6, @NotNull String morningRunUnit, @NotNull String outRunUnit, @NotNull String indoorUnit) {
        Intrinsics.checkNotNullParameter(semeterName, "semeterName");
        Intrinsics.checkNotNullParameter(morningRunUnit, "morningRunUnit");
        Intrinsics.checkNotNullParameter(outRunUnit, "outRunUnit");
        Intrinsics.checkNotNullParameter(indoorUnit, "indoorUnit");
        this.semeterName = semeterName;
        this.morningRunGoal = j;
        this.morningRunReduced = j2;
        this.outRunGoal = j3;
        this.outRunReduced = j4;
        this.indoorGoal = j5;
        this.indoorReduced = j6;
        this.morningRunUnit = morningRunUnit;
        this.outRunUnit = outRunUnit;
        this.indoorUnit = indoorUnit;
    }

    private final String indoorReducedUnit() {
        String str = this.indoorUnit;
        return Intrinsics.areEqual(str, "METER") ? "公里" : Intrinsics.areEqual(str, "TIME") ? "次" : "";
    }

    private final String morningRunUnit() {
        String str = this.morningRunUnit;
        return Intrinsics.areEqual(str, "METER") ? "公里" : Intrinsics.areEqual(str, "TIME") ? "次" : "";
    }

    private final String outRunUnit() {
        String str = this.outRunUnit;
        return Intrinsics.areEqual(str, "METER") ? "公里" : Intrinsics.areEqual(str, "TIME") ? "次" : "";
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSemeterName() {
        return this.semeterName;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getIndoorUnit() {
        return this.indoorUnit;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMorningRunGoal() {
        return this.morningRunGoal;
    }

    /* renamed from: component3, reason: from getter */
    public final long getMorningRunReduced() {
        return this.morningRunReduced;
    }

    /* renamed from: component4, reason: from getter */
    public final long getOutRunGoal() {
        return this.outRunGoal;
    }

    /* renamed from: component5, reason: from getter */
    public final long getOutRunReduced() {
        return this.outRunReduced;
    }

    /* renamed from: component6, reason: from getter */
    public final long getIndoorGoal() {
        return this.indoorGoal;
    }

    /* renamed from: component7, reason: from getter */
    public final long getIndoorReduced() {
        return this.indoorReduced;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getMorningRunUnit() {
        return this.morningRunUnit;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getOutRunUnit() {
        return this.outRunUnit;
    }

    @NotNull
    public final ReductionApplyEntity copy(@NotNull String semeterName, long morningRunGoal, long morningRunReduced, long outRunGoal, long outRunReduced, long indoorGoal, long indoorReduced, @NotNull String morningRunUnit, @NotNull String outRunUnit, @NotNull String indoorUnit) {
        Intrinsics.checkNotNullParameter(semeterName, "semeterName");
        Intrinsics.checkNotNullParameter(morningRunUnit, "morningRunUnit");
        Intrinsics.checkNotNullParameter(outRunUnit, "outRunUnit");
        Intrinsics.checkNotNullParameter(indoorUnit, "indoorUnit");
        return new ReductionApplyEntity(semeterName, morningRunGoal, morningRunReduced, outRunGoal, outRunReduced, indoorGoal, indoorReduced, morningRunUnit, outRunUnit, indoorUnit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReductionApplyEntity)) {
            return false;
        }
        ReductionApplyEntity reductionApplyEntity = (ReductionApplyEntity) other;
        return Intrinsics.areEqual(this.semeterName, reductionApplyEntity.semeterName) && this.morningRunGoal == reductionApplyEntity.morningRunGoal && this.morningRunReduced == reductionApplyEntity.morningRunReduced && this.outRunGoal == reductionApplyEntity.outRunGoal && this.outRunReduced == reductionApplyEntity.outRunReduced && this.indoorGoal == reductionApplyEntity.indoorGoal && this.indoorReduced == reductionApplyEntity.indoorReduced && Intrinsics.areEqual(this.morningRunUnit, reductionApplyEntity.morningRunUnit) && Intrinsics.areEqual(this.outRunUnit, reductionApplyEntity.outRunUnit) && Intrinsics.areEqual(this.indoorUnit, reductionApplyEntity.indoorUnit);
    }

    public final long getIndoorGoal() {
        return this.indoorGoal;
    }

    public final long getIndoorReduced() {
        return this.indoorReduced;
    }

    @NotNull
    public final String getIndoorUnit() {
        return this.indoorUnit;
    }

    public final long getMorningRunGoal() {
        return this.morningRunGoal;
    }

    public final long getMorningRunReduced() {
        return this.morningRunReduced;
    }

    @NotNull
    public final String getMorningRunUnit() {
        return this.morningRunUnit;
    }

    public final long getOutRunGoal() {
        return this.outRunGoal;
    }

    public final long getOutRunReduced() {
        return this.outRunReduced;
    }

    @NotNull
    public final String getOutRunUnit() {
        return this.outRunUnit;
    }

    @NotNull
    public final String getSemeterName() {
        return this.semeterName;
    }

    public int hashCode() {
        return (((((((((((((((((this.semeterName.hashCode() * 31) + Long.hashCode(this.morningRunGoal)) * 31) + Long.hashCode(this.morningRunReduced)) * 31) + Long.hashCode(this.outRunGoal)) * 31) + Long.hashCode(this.outRunReduced)) * 31) + Long.hashCode(this.indoorGoal)) * 31) + Long.hashCode(this.indoorReduced)) * 31) + this.morningRunUnit.hashCode()) * 31) + this.outRunUnit.hashCode()) * 31) + this.indoorUnit.hashCode();
    }

    @NotNull
    public final String indoorReducedDes() {
        boolean areEqual = Intrinsics.areEqual(this.indoorUnit, "METER");
        long j = this.indoorGoal;
        return "室内锻炼：目标 " + (areEqual ? Float.valueOf(j / 1000.0f) : Long.valueOf(j)) + "  " + indoorReducedUnit() + " ，" + (this.indoorReduced > 0 ? "已减免" : "已增加") + PPSLabelView.Code + (Intrinsics.areEqual(this.indoorUnit, "METER") ? Float.valueOf(Math.abs(this.indoorReduced / 1000.0f)) : Long.valueOf(Math.abs(this.indoorReduced))) + PPSLabelView.Code + indoorReducedUnit();
    }

    public final boolean isReductionAll() {
        return this.morningRunGoal == this.morningRunReduced && this.outRunGoal == this.outRunReduced && this.indoorGoal == this.indoorReduced;
    }

    public final boolean isShowIndoorReduced() {
        long j = this.indoorGoal;
        return (j == -1 || j == 0) ? false : true;
    }

    public final boolean isShowMorningRun() {
        return this.morningRunGoal != -1;
    }

    public final boolean isShowOutRun() {
        long j = this.outRunGoal;
        return (j == -1 || j == 0) ? false : true;
    }

    @NotNull
    public final String morningRunDes() {
        boolean areEqual = Intrinsics.areEqual(this.morningRunUnit, "METER");
        long j = this.morningRunGoal;
        return "晨跑：目标 " + (areEqual ? Float.valueOf(j / 1000.0f) : Long.valueOf(j)) + PPSLabelView.Code + morningRunUnit() + "，" + (this.morningRunReduced > 0 ? "已减免" : "已增加") + PPSLabelView.Code + (Intrinsics.areEqual(this.morningRunUnit, "METER") ? Float.valueOf(Math.abs(this.morningRunReduced / 1000.0f)) : Long.valueOf(Math.abs(this.morningRunReduced))) + PPSLabelView.Code + morningRunUnit();
    }

    @NotNull
    public final String outRunDes() {
        boolean areEqual = Intrinsics.areEqual(this.outRunUnit, "METER");
        long j = this.outRunGoal;
        return "课外锻炼跑：目标 " + (areEqual ? Float.valueOf(j / 1000.0f) : Long.valueOf(j)) + PPSLabelView.Code + outRunUnit() + " ，" + (this.outRunReduced > 0 ? "已减免" : "已增加") + "  " + (Intrinsics.areEqual(this.outRunUnit, "METER") ? Float.valueOf(Math.abs(this.outRunReduced / 1000.0f)) : Long.valueOf(Math.abs(this.outRunReduced))) + PPSLabelView.Code + outRunUnit();
    }

    @NotNull
    public String toString() {
        return "ReductionApplyEntity(semeterName=" + this.semeterName + ", morningRunGoal=" + this.morningRunGoal + ", morningRunReduced=" + this.morningRunReduced + ", outRunGoal=" + this.outRunGoal + ", outRunReduced=" + this.outRunReduced + ", indoorGoal=" + this.indoorGoal + ", indoorReduced=" + this.indoorReduced + ", morningRunUnit=" + this.morningRunUnit + ", outRunUnit=" + this.outRunUnit + ", indoorUnit=" + this.indoorUnit + ")";
    }
}
