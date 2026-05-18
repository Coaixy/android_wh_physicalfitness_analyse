package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J;\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\nHÖ\u0001R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/SemesterRunRecordBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SemesterRunInfoBean;", "validTotalDis", "", "validTotalCount", "", "morningValidTotalDis", "", "morningValidTotalCount", "sname", "", "(DIFILjava/lang/String;)V", "getMorningValidTotalCount", "()I", "setMorningValidTotalCount", "(I)V", "getMorningValidTotalDis", "()F", "setMorningValidTotalDis", "(F)V", "getSname", "()Ljava/lang/String;", "setSname", "(Ljava/lang/String;)V", "getValidTotalCount", "setValidTotalCount", "getValidTotalDis", "()D", "setValidTotalDis", "(D)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SemesterRunRecordBean extends SemesterRunInfoBean {
    private int morningValidTotalCount;
    private float morningValidTotalDis;

    @NotNull
    private String sname;
    private int validTotalCount;
    private double validTotalDis;

    public /* synthetic */ SemesterRunRecordBean(double d, int i, float f, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0.0d : d, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0.0f : f, (i3 & 8) != 0 ? 0 : i2, str);
    }

    public static /* synthetic */ SemesterRunRecordBean copy$default(SemesterRunRecordBean semesterRunRecordBean, double d, int i, float f, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d = semesterRunRecordBean.validTotalDis;
        }
        double d2 = d;
        if ((i3 & 2) != 0) {
            i = semesterRunRecordBean.validTotalCount;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            f = semesterRunRecordBean.morningValidTotalDis;
        }
        float f2 = f;
        if ((i3 & 8) != 0) {
            i2 = semesterRunRecordBean.morningValidTotalCount;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            str = semesterRunRecordBean.sname;
        }
        return semesterRunRecordBean.copy(d2, i4, f2, i5, str);
    }

    /* renamed from: component1, reason: from getter */
    public final double getValidTotalDis() {
        return this.validTotalDis;
    }

    /* renamed from: component2, reason: from getter */
    public final int getValidTotalCount() {
        return this.validTotalCount;
    }

    /* renamed from: component3, reason: from getter */
    public final float getMorningValidTotalDis() {
        return this.morningValidTotalDis;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMorningValidTotalCount() {
        return this.morningValidTotalCount;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSname() {
        return this.sname;
    }

    @NotNull
    public final SemesterRunRecordBean copy(double validTotalDis, int validTotalCount, float morningValidTotalDis, int morningValidTotalCount, @NotNull String sname) {
        Intrinsics.checkNotNullParameter(sname, "sname");
        return new SemesterRunRecordBean(validTotalDis, validTotalCount, morningValidTotalDis, morningValidTotalCount, sname);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemesterRunRecordBean)) {
            return false;
        }
        SemesterRunRecordBean semesterRunRecordBean = (SemesterRunRecordBean) other;
        return Double.compare(this.validTotalDis, semesterRunRecordBean.validTotalDis) == 0 && this.validTotalCount == semesterRunRecordBean.validTotalCount && Float.compare(this.morningValidTotalDis, semesterRunRecordBean.morningValidTotalDis) == 0 && this.morningValidTotalCount == semesterRunRecordBean.morningValidTotalCount && Intrinsics.areEqual(this.sname, semesterRunRecordBean.sname);
    }

    public final int getMorningValidTotalCount() {
        return this.morningValidTotalCount;
    }

    public final float getMorningValidTotalDis() {
        return this.morningValidTotalDis;
    }

    @NotNull
    public final String getSname() {
        return this.sname;
    }

    public final int getValidTotalCount() {
        return this.validTotalCount;
    }

    public final double getValidTotalDis() {
        return this.validTotalDis;
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.validTotalDis) * 31) + Integer.hashCode(this.validTotalCount)) * 31) + Float.hashCode(this.morningValidTotalDis)) * 31) + Integer.hashCode(this.morningValidTotalCount)) * 31) + this.sname.hashCode();
    }

    public final void setMorningValidTotalCount(int i) {
        this.morningValidTotalCount = i;
    }

    public final void setMorningValidTotalDis(float f) {
        this.morningValidTotalDis = f;
    }

    public final void setSname(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sname = str;
    }

    public final void setValidTotalCount(int i) {
        this.validTotalCount = i;
    }

    public final void setValidTotalDis(double d) {
        this.validTotalDis = d;
    }

    @NotNull
    public String toString() {
        return "SemesterRunRecordBean(validTotalDis=" + this.validTotalDis + ", validTotalCount=" + this.validTotalCount + ", morningValidTotalDis=" + this.morningValidTotalDis + ", morningValidTotalCount=" + this.morningValidTotalCount + ", sname=" + this.sname + ")";
    }

    public SemesterRunRecordBean(double d, int i, float f, int i2, @NotNull String sname) {
        Intrinsics.checkNotNullParameter(sname, "sname");
        this.validTotalDis = d;
        this.validTotalCount = i;
        this.morningValidTotalDis = f;
        this.morningValidTotalCount = i2;
        this.sname = sname;
    }
}
