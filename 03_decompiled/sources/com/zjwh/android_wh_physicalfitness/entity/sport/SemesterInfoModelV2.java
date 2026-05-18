package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.heytap.mcssdk.constant.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003JQ\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010¨\u0006/"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/SemesterInfoModelV2;", "", "sid", "", "sname", "", b.s, "", b.t, "semesterGoal", "semesterValid", "goalMethod", "(ILjava/lang/String;JJIII)V", "getEndDate", "()J", "setEndDate", "(J)V", "getGoalMethod", "()I", "setGoalMethod", "(I)V", "getSemesterGoal", "setSemesterGoal", "getSemesterValid", "setSemesterValid", "getSid", "setSid", "getSname", "()Ljava/lang/String;", "setSname", "(Ljava/lang/String;)V", "getStartDate", "setStartDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SemesterInfoModelV2 {
    public static final int MODE_EXERCISE = 5;

    @NotNull
    public static final String SP_KEY_EXERCISE = "sp_key_exercise_semester";
    private long endDate;
    private int goalMethod;
    private int semesterGoal;
    private int semesterValid;
    private int sid;

    @Nullable
    private String sname;
    private long startDate;

    public SemesterInfoModelV2() {
        this(0, null, 0L, 0L, 0, 0, 0, 127, null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSid() {
        return this.sid;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getSname() {
        return this.sname;
    }

    /* renamed from: component3, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSemesterGoal() {
        return this.semesterGoal;
    }

    /* renamed from: component6, reason: from getter */
    public final int getSemesterValid() {
        return this.semesterValid;
    }

    /* renamed from: component7, reason: from getter */
    public final int getGoalMethod() {
        return this.goalMethod;
    }

    @NotNull
    public final SemesterInfoModelV2 copy(int sid, @Nullable String sname, long startDate, long endDate, int semesterGoal, int semesterValid, int goalMethod) {
        return new SemesterInfoModelV2(sid, sname, startDate, endDate, semesterGoal, semesterValid, goalMethod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemesterInfoModelV2)) {
            return false;
        }
        SemesterInfoModelV2 semesterInfoModelV2 = (SemesterInfoModelV2) other;
        return this.sid == semesterInfoModelV2.sid && Intrinsics.areEqual(this.sname, semesterInfoModelV2.sname) && this.startDate == semesterInfoModelV2.startDate && this.endDate == semesterInfoModelV2.endDate && this.semesterGoal == semesterInfoModelV2.semesterGoal && this.semesterValid == semesterInfoModelV2.semesterValid && this.goalMethod == semesterInfoModelV2.goalMethod;
    }

    public final long getEndDate() {
        return this.endDate;
    }

    public final int getGoalMethod() {
        return this.goalMethod;
    }

    public final int getSemesterGoal() {
        return this.semesterGoal;
    }

    public final int getSemesterValid() {
        return this.semesterValid;
    }

    public final int getSid() {
        return this.sid;
    }

    @Nullable
    public final String getSname() {
        return this.sname;
    }

    public final long getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.sid) * 31;
        String str = this.sname;
        return ((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.startDate)) * 31) + Long.hashCode(this.endDate)) * 31) + Integer.hashCode(this.semesterGoal)) * 31) + Integer.hashCode(this.semesterValid)) * 31) + Integer.hashCode(this.goalMethod);
    }

    public final void setEndDate(long j) {
        this.endDate = j;
    }

    public final void setGoalMethod(int i) {
        this.goalMethod = i;
    }

    public final void setSemesterGoal(int i) {
        this.semesterGoal = i;
    }

    public final void setSemesterValid(int i) {
        this.semesterValid = i;
    }

    public final void setSid(int i) {
        this.sid = i;
    }

    public final void setSname(@Nullable String str) {
        this.sname = str;
    }

    public final void setStartDate(long j) {
        this.startDate = j;
    }

    @NotNull
    public String toString() {
        return "SemesterInfoModelV2(sid=" + this.sid + ", sname=" + this.sname + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", semesterGoal=" + this.semesterGoal + ", semesterValid=" + this.semesterValid + ", goalMethod=" + this.goalMethod + ")";
    }

    public SemesterInfoModelV2(int i, @Nullable String str, long j, long j2, int i2, int i3, int i4) {
        this.sid = i;
        this.sname = str;
        this.startDate = j;
        this.endDate = j2;
        this.semesterGoal = i2;
        this.semesterValid = i3;
        this.goalMethod = i4;
    }

    public /* synthetic */ SemesterInfoModelV2(int i, String str, long j, long j2, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? 0L : j, (i5 & 8) == 0 ? j2 : 0L, (i5 & 16) != 0 ? 0 : i2, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) == 0 ? i4 : 0);
    }
}
