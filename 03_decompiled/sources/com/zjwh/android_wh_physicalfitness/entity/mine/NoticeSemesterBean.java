package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0001\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0001\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0001HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0006HÆ\u0003J\t\u0010C\u001a\u00020\u0016HÆ\u0003J\t\u0010D\u001a\u00020\u0001HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003Jì\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u0003HÖ\u0001J\u0006\u0010V\u001a\u00020SJ\u0006\u0010W\u001a\u00020SJ\t\u0010X\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0017\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001dR\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006Y"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/NoticeSemesterBean;", "", "configRunAndMorning", "", "daysGoal", "daysGoalStandardMeter", "", "goalMethod", "morningGoalMethod", "morningProportion", "morningRunScore", "morningSemesterGoal", "morningSemesterGoalCount", "morningValidTotalCount", "morningValidTotalDis", "proportion", "runCount", "runScore", "semesterGoal", "semesterGoalCount", "semesterRunLength", "sname", "", "totalRunScore", "validTotalCount", "validTotalDis", "reachStandardDays", "(IIDIIILjava/lang/Integer;IIIDIILjava/lang/Object;IIDLjava/lang/String;Ljava/lang/Object;IDI)V", "getConfigRunAndMorning", "()I", "getDaysGoal", "getDaysGoalStandardMeter", "()D", "getGoalMethod", "getMorningGoalMethod", "getMorningProportion", "getMorningRunScore", "()Ljava/lang/Integer;", "setMorningRunScore", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMorningSemesterGoal", "getMorningSemesterGoalCount", "getMorningValidTotalCount", "getMorningValidTotalDis", "getProportion", "getReachStandardDays", "getRunCount", "getRunScore", "()Ljava/lang/Object;", "getSemesterGoal", "getSemesterGoalCount", "getSemesterRunLength", "getSname", "()Ljava/lang/String;", "getTotalRunScore", "getValidTotalCount", "getValidTotalDis", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IIDIIILjava/lang/Integer;IIIDIILjava/lang/Object;IIDLjava/lang/String;Ljava/lang/Object;IDI)Lcom/zjwh/android_wh_physicalfitness/entity/mine/NoticeSemesterBean;", "equals", "", "other", "hashCode", "isOpenMorningRun", "isOpenRun", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class NoticeSemesterBean {
    private final int configRunAndMorning;
    private final int daysGoal;
    private final double daysGoalStandardMeter;
    private final int goalMethod;
    private final int morningGoalMethod;
    private final int morningProportion;

    @Nullable
    private Integer morningRunScore;
    private final int morningSemesterGoal;
    private final int morningSemesterGoalCount;
    private final int morningValidTotalCount;
    private final double morningValidTotalDis;
    private final int proportion;
    private final int reachStandardDays;
    private final int runCount;

    @NotNull
    private final Object runScore;
    private final int semesterGoal;
    private final int semesterGoalCount;
    private final double semesterRunLength;

    @NotNull
    private final String sname;

    @NotNull
    private final Object totalRunScore;
    private final int validTotalCount;
    private final double validTotalDis;

    public NoticeSemesterBean(int i, int i2, double d, int i3, int i4, int i5, @Nullable Integer num, int i6, int i7, int i8, double d2, int i9, int i10, @NotNull Object runScore, int i11, int i12, double d3, @NotNull String sname, @NotNull Object totalRunScore, int i13, double d4, int i14) {
        Intrinsics.checkNotNullParameter(runScore, "runScore");
        Intrinsics.checkNotNullParameter(sname, "sname");
        Intrinsics.checkNotNullParameter(totalRunScore, "totalRunScore");
        this.configRunAndMorning = i;
        this.daysGoal = i2;
        this.daysGoalStandardMeter = d;
        this.goalMethod = i3;
        this.morningGoalMethod = i4;
        this.morningProportion = i5;
        this.morningRunScore = num;
        this.morningSemesterGoal = i6;
        this.morningSemesterGoalCount = i7;
        this.morningValidTotalCount = i8;
        this.morningValidTotalDis = d2;
        this.proportion = i9;
        this.runCount = i10;
        this.runScore = runScore;
        this.semesterGoal = i11;
        this.semesterGoalCount = i12;
        this.semesterRunLength = d3;
        this.sname = sname;
        this.totalRunScore = totalRunScore;
        this.validTotalCount = i13;
        this.validTotalDis = d4;
        this.reachStandardDays = i14;
    }

    public static /* synthetic */ NoticeSemesterBean copy$default(NoticeSemesterBean noticeSemesterBean, int i, int i2, double d, int i3, int i4, int i5, Integer num, int i6, int i7, int i8, double d2, int i9, int i10, Object obj, int i11, int i12, double d3, String str, Object obj2, int i13, double d4, int i14, int i15, Object obj3) {
        int i16 = (i15 & 1) != 0 ? noticeSemesterBean.configRunAndMorning : i;
        int i17 = (i15 & 2) != 0 ? noticeSemesterBean.daysGoal : i2;
        double d5 = (i15 & 4) != 0 ? noticeSemesterBean.daysGoalStandardMeter : d;
        int i18 = (i15 & 8) != 0 ? noticeSemesterBean.goalMethod : i3;
        int i19 = (i15 & 16) != 0 ? noticeSemesterBean.morningGoalMethod : i4;
        int i20 = (i15 & 32) != 0 ? noticeSemesterBean.morningProportion : i5;
        Integer num2 = (i15 & 64) != 0 ? noticeSemesterBean.morningRunScore : num;
        int i21 = (i15 & 128) != 0 ? noticeSemesterBean.morningSemesterGoal : i6;
        int i22 = (i15 & 256) != 0 ? noticeSemesterBean.morningSemesterGoalCount : i7;
        int i23 = (i15 & 512) != 0 ? noticeSemesterBean.morningValidTotalCount : i8;
        double d6 = (i15 & 1024) != 0 ? noticeSemesterBean.morningValidTotalDis : d2;
        return noticeSemesterBean.copy(i16, i17, d5, i18, i19, i20, num2, i21, i22, i23, d6, (i15 & 2048) != 0 ? noticeSemesterBean.proportion : i9, (i15 & 4096) != 0 ? noticeSemesterBean.runCount : i10, (i15 & 8192) != 0 ? noticeSemesterBean.runScore : obj, (i15 & 16384) != 0 ? noticeSemesterBean.semesterGoal : i11, (i15 & 32768) != 0 ? noticeSemesterBean.semesterGoalCount : i12, (i15 & 65536) != 0 ? noticeSemesterBean.semesterRunLength : d3, (i15 & 131072) != 0 ? noticeSemesterBean.sname : str, (262144 & i15) != 0 ? noticeSemesterBean.totalRunScore : obj2, (i15 & 524288) != 0 ? noticeSemesterBean.validTotalCount : i13, (i15 & 1048576) != 0 ? noticeSemesterBean.validTotalDis : d4, (i15 & 2097152) != 0 ? noticeSemesterBean.reachStandardDays : i14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getConfigRunAndMorning() {
        return this.configRunAndMorning;
    }

    /* renamed from: component10, reason: from getter */
    public final int getMorningValidTotalCount() {
        return this.morningValidTotalCount;
    }

    /* renamed from: component11, reason: from getter */
    public final double getMorningValidTotalDis() {
        return this.morningValidTotalDis;
    }

    /* renamed from: component12, reason: from getter */
    public final int getProportion() {
        return this.proportion;
    }

    /* renamed from: component13, reason: from getter */
    public final int getRunCount() {
        return this.runCount;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final Object getRunScore() {
        return this.runScore;
    }

    /* renamed from: component15, reason: from getter */
    public final int getSemesterGoal() {
        return this.semesterGoal;
    }

    /* renamed from: component16, reason: from getter */
    public final int getSemesterGoalCount() {
        return this.semesterGoalCount;
    }

    /* renamed from: component17, reason: from getter */
    public final double getSemesterRunLength() {
        return this.semesterRunLength;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final String getSname() {
        return this.sname;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final Object getTotalRunScore() {
        return this.totalRunScore;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDaysGoal() {
        return this.daysGoal;
    }

    /* renamed from: component20, reason: from getter */
    public final int getValidTotalCount() {
        return this.validTotalCount;
    }

    /* renamed from: component21, reason: from getter */
    public final double getValidTotalDis() {
        return this.validTotalDis;
    }

    /* renamed from: component22, reason: from getter */
    public final int getReachStandardDays() {
        return this.reachStandardDays;
    }

    /* renamed from: component3, reason: from getter */
    public final double getDaysGoalStandardMeter() {
        return this.daysGoalStandardMeter;
    }

    /* renamed from: component4, reason: from getter */
    public final int getGoalMethod() {
        return this.goalMethod;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMorningGoalMethod() {
        return this.morningGoalMethod;
    }

    /* renamed from: component6, reason: from getter */
    public final int getMorningProportion() {
        return this.morningProportion;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getMorningRunScore() {
        return this.morningRunScore;
    }

    /* renamed from: component8, reason: from getter */
    public final int getMorningSemesterGoal() {
        return this.morningSemesterGoal;
    }

    /* renamed from: component9, reason: from getter */
    public final int getMorningSemesterGoalCount() {
        return this.morningSemesterGoalCount;
    }

    @NotNull
    public final NoticeSemesterBean copy(int configRunAndMorning, int daysGoal, double daysGoalStandardMeter, int goalMethod, int morningGoalMethod, int morningProportion, @Nullable Integer morningRunScore, int morningSemesterGoal, int morningSemesterGoalCount, int morningValidTotalCount, double morningValidTotalDis, int proportion, int runCount, @NotNull Object runScore, int semesterGoal, int semesterGoalCount, double semesterRunLength, @NotNull String sname, @NotNull Object totalRunScore, int validTotalCount, double validTotalDis, int reachStandardDays) {
        Intrinsics.checkNotNullParameter(runScore, "runScore");
        Intrinsics.checkNotNullParameter(sname, "sname");
        Intrinsics.checkNotNullParameter(totalRunScore, "totalRunScore");
        return new NoticeSemesterBean(configRunAndMorning, daysGoal, daysGoalStandardMeter, goalMethod, morningGoalMethod, morningProportion, morningRunScore, morningSemesterGoal, morningSemesterGoalCount, morningValidTotalCount, morningValidTotalDis, proportion, runCount, runScore, semesterGoal, semesterGoalCount, semesterRunLength, sname, totalRunScore, validTotalCount, validTotalDis, reachStandardDays);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeSemesterBean)) {
            return false;
        }
        NoticeSemesterBean noticeSemesterBean = (NoticeSemesterBean) other;
        return this.configRunAndMorning == noticeSemesterBean.configRunAndMorning && this.daysGoal == noticeSemesterBean.daysGoal && Double.compare(this.daysGoalStandardMeter, noticeSemesterBean.daysGoalStandardMeter) == 0 && this.goalMethod == noticeSemesterBean.goalMethod && this.morningGoalMethod == noticeSemesterBean.morningGoalMethod && this.morningProportion == noticeSemesterBean.morningProportion && Intrinsics.areEqual(this.morningRunScore, noticeSemesterBean.morningRunScore) && this.morningSemesterGoal == noticeSemesterBean.morningSemesterGoal && this.morningSemesterGoalCount == noticeSemesterBean.morningSemesterGoalCount && this.morningValidTotalCount == noticeSemesterBean.morningValidTotalCount && Double.compare(this.morningValidTotalDis, noticeSemesterBean.morningValidTotalDis) == 0 && this.proportion == noticeSemesterBean.proportion && this.runCount == noticeSemesterBean.runCount && Intrinsics.areEqual(this.runScore, noticeSemesterBean.runScore) && this.semesterGoal == noticeSemesterBean.semesterGoal && this.semesterGoalCount == noticeSemesterBean.semesterGoalCount && Double.compare(this.semesterRunLength, noticeSemesterBean.semesterRunLength) == 0 && Intrinsics.areEqual(this.sname, noticeSemesterBean.sname) && Intrinsics.areEqual(this.totalRunScore, noticeSemesterBean.totalRunScore) && this.validTotalCount == noticeSemesterBean.validTotalCount && Double.compare(this.validTotalDis, noticeSemesterBean.validTotalDis) == 0 && this.reachStandardDays == noticeSemesterBean.reachStandardDays;
    }

    public final int getConfigRunAndMorning() {
        return this.configRunAndMorning;
    }

    public final int getDaysGoal() {
        return this.daysGoal;
    }

    public final double getDaysGoalStandardMeter() {
        return this.daysGoalStandardMeter;
    }

    public final int getGoalMethod() {
        return this.goalMethod;
    }

    public final int getMorningGoalMethod() {
        return this.morningGoalMethod;
    }

    public final int getMorningProportion() {
        return this.morningProportion;
    }

    @Nullable
    public final Integer getMorningRunScore() {
        return this.morningRunScore;
    }

    public final int getMorningSemesterGoal() {
        return this.morningSemesterGoal;
    }

    public final int getMorningSemesterGoalCount() {
        return this.morningSemesterGoalCount;
    }

    public final int getMorningValidTotalCount() {
        return this.morningValidTotalCount;
    }

    public final double getMorningValidTotalDis() {
        return this.morningValidTotalDis;
    }

    public final int getProportion() {
        return this.proportion;
    }

    public final int getReachStandardDays() {
        return this.reachStandardDays;
    }

    public final int getRunCount() {
        return this.runCount;
    }

    @NotNull
    public final Object getRunScore() {
        return this.runScore;
    }

    public final int getSemesterGoal() {
        return this.semesterGoal;
    }

    public final int getSemesterGoalCount() {
        return this.semesterGoalCount;
    }

    public final double getSemesterRunLength() {
        return this.semesterRunLength;
    }

    @NotNull
    public final String getSname() {
        return this.sname;
    }

    @NotNull
    public final Object getTotalRunScore() {
        return this.totalRunScore;
    }

    public final int getValidTotalCount() {
        return this.validTotalCount;
    }

    public final double getValidTotalDis() {
        return this.validTotalDis;
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.configRunAndMorning) * 31) + Integer.hashCode(this.daysGoal)) * 31) + Double.hashCode(this.daysGoalStandardMeter)) * 31) + Integer.hashCode(this.goalMethod)) * 31) + Integer.hashCode(this.morningGoalMethod)) * 31) + Integer.hashCode(this.morningProportion)) * 31;
        Integer num = this.morningRunScore;
        return ((((((((((((((((((((((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.morningSemesterGoal)) * 31) + Integer.hashCode(this.morningSemesterGoalCount)) * 31) + Integer.hashCode(this.morningValidTotalCount)) * 31) + Double.hashCode(this.morningValidTotalDis)) * 31) + Integer.hashCode(this.proportion)) * 31) + Integer.hashCode(this.runCount)) * 31) + this.runScore.hashCode()) * 31) + Integer.hashCode(this.semesterGoal)) * 31) + Integer.hashCode(this.semesterGoalCount)) * 31) + Double.hashCode(this.semesterRunLength)) * 31) + this.sname.hashCode()) * 31) + this.totalRunScore.hashCode()) * 31) + Integer.hashCode(this.validTotalCount)) * 31) + Double.hashCode(this.validTotalDis)) * 31) + Integer.hashCode(this.reachStandardDays);
    }

    public final boolean isOpenMorningRun() {
        int i = this.morningGoalMethod;
        return i == 0 || i == 1;
    }

    public final boolean isOpenRun() {
        int i = this.goalMethod;
        return i == 0 || i == 1;
    }

    public final void setMorningRunScore(@Nullable Integer num) {
        this.morningRunScore = num;
    }

    @NotNull
    public String toString() {
        return "NoticeSemesterBean(configRunAndMorning=" + this.configRunAndMorning + ", daysGoal=" + this.daysGoal + ", daysGoalStandardMeter=" + this.daysGoalStandardMeter + ", goalMethod=" + this.goalMethod + ", morningGoalMethod=" + this.morningGoalMethod + ", morningProportion=" + this.morningProportion + ", morningRunScore=" + this.morningRunScore + ", morningSemesterGoal=" + this.morningSemesterGoal + ", morningSemesterGoalCount=" + this.morningSemesterGoalCount + ", morningValidTotalCount=" + this.morningValidTotalCount + ", morningValidTotalDis=" + this.morningValidTotalDis + ", proportion=" + this.proportion + ", runCount=" + this.runCount + ", runScore=" + this.runScore + ", semesterGoal=" + this.semesterGoal + ", semesterGoalCount=" + this.semesterGoalCount + ", semesterRunLength=" + this.semesterRunLength + ", sname=" + this.sname + ", totalRunScore=" + this.totalRunScore + ", validTotalCount=" + this.validTotalCount + ", validTotalDis=" + this.validTotalDis + ", reachStandardDays=" + this.reachStandardDays + ")";
    }

    public /* synthetic */ NoticeSemesterBean(int i, int i2, double d, int i3, int i4, int i5, Integer num, int i6, int i7, int i8, double d2, int i9, int i10, Object obj, int i11, int i12, double d3, String str, Object obj2, int i13, double d4, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, d, i3, i4, i5, (i15 & 64) != 0 ? 0 : num, i6, i7, i8, d2, i9, i10, obj, i11, i12, d3, str, obj2, i13, d4, i14);
    }
}
