package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.sw.map.entity.LineBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001?Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006¢\u0006\u0002\u0010\u0010J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003Jk\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010:\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\nHÖ\u0001J\t\u0010=\u001a\u00020>HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b \u0010\u001fR\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\u000f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010\u0018¨\u0006@"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/AnalysisStateBean;", "", "startTime", "", br.f.h, "distance", "", WebViewActivity.AVG_SPEED, "avgStep", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "", "lines", "", "Lcom/zjwh/sw/map/entity/LineBean;", "totalTime", "step2Distance", "(JJDDJILjava/util/List;JD)V", "getAvgSpeed", "()D", "setAvgSpeed", "(D)V", "getAvgStep", "()J", "setAvgStep", "(J)V", "getDistance", "setDistance", "getEndTime", "setEndTime", "isSpeedInValid", "", "()Z", "isStepInValid", "isValid", "getLines", "()Ljava/util/List;", "setLines", "(Ljava/util/List;)V", "getStartTime", "setStartTime", "getState", "()I", "setState", "(I)V", "getStep2Distance", "setStep2Distance", "getTotalTime", "setTotalTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AnalysisStateBean {
    public static final int STATE_TYPE_NORMAL = 0;
    public static final int STATE_TYPE_SPEED_FAST = 256;
    public static final int STATE_TYPE_STEP_SLOW = 131072;
    private double avgSpeed;
    private long avgStep;
    private double distance;
    private long endTime;

    @Nullable
    private List<? extends LineBean> lines;
    private long startTime;
    private int state;
    private double step2Distance;
    private long totalTime;

    public AnalysisStateBean() {
        this(0L, 0L, 0.0d, 0.0d, 0L, 0, null, 0L, 0.0d, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: component3, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    /* renamed from: component4, reason: from getter */
    public final double getAvgSpeed() {
        return this.avgSpeed;
    }

    /* renamed from: component5, reason: from getter */
    public final long getAvgStep() {
        return this.avgStep;
    }

    /* renamed from: component6, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @Nullable
    public final List<LineBean> component7() {
        return this.lines;
    }

    /* renamed from: component8, reason: from getter */
    public final long getTotalTime() {
        return this.totalTime;
    }

    /* renamed from: component9, reason: from getter */
    public final double getStep2Distance() {
        return this.step2Distance;
    }

    @NotNull
    public final AnalysisStateBean copy(long startTime, long endTime, double distance, double avgSpeed, long avgStep, int state, @Nullable List<? extends LineBean> lines, long totalTime, double step2Distance) {
        return new AnalysisStateBean(startTime, endTime, distance, avgSpeed, avgStep, state, lines, totalTime, step2Distance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalysisStateBean)) {
            return false;
        }
        AnalysisStateBean analysisStateBean = (AnalysisStateBean) other;
        return this.startTime == analysisStateBean.startTime && this.endTime == analysisStateBean.endTime && Double.compare(this.distance, analysisStateBean.distance) == 0 && Double.compare(this.avgSpeed, analysisStateBean.avgSpeed) == 0 && this.avgStep == analysisStateBean.avgStep && this.state == analysisStateBean.state && Intrinsics.areEqual(this.lines, analysisStateBean.lines) && this.totalTime == analysisStateBean.totalTime && Double.compare(this.step2Distance, analysisStateBean.step2Distance) == 0;
    }

    public final double getAvgSpeed() {
        return this.avgSpeed;
    }

    public final long getAvgStep() {
        return this.avgStep;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final List<LineBean> getLines() {
        return this.lines;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getState() {
        return this.state;
    }

    public final double getStep2Distance() {
        return this.step2Distance;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }

    public int hashCode() {
        int hashCode = ((((((((((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + Double.hashCode(this.distance)) * 31) + Double.hashCode(this.avgSpeed)) * 31) + Long.hashCode(this.avgStep)) * 31) + Integer.hashCode(this.state)) * 31;
        List<? extends LineBean> list = this.lines;
        return ((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Long.hashCode(this.totalTime)) * 31) + Double.hashCode(this.step2Distance);
    }

    public final boolean isSpeedInValid() {
        return (this.state & 256) > 0;
    }

    public final boolean isStepInValid() {
        return (this.state & 131072) > 0;
    }

    public final boolean isValid() {
        return this.state == 0;
    }

    public final void setAvgSpeed(double d) {
        this.avgSpeed = d;
    }

    public final void setAvgStep(long j) {
        this.avgStep = j;
    }

    public final void setDistance(double d) {
        this.distance = d;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setLines(@Nullable List<? extends LineBean> list) {
        this.lines = list;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setStep2Distance(double d) {
        this.step2Distance = d;
    }

    public final void setTotalTime(long j) {
        this.totalTime = j;
    }

    @NotNull
    public String toString() {
        return "AnalysisStateBean(startTime=" + this.startTime + ", endTime=" + this.endTime + ", distance=" + this.distance + ", avgSpeed=" + this.avgSpeed + ", avgStep=" + this.avgStep + ", state=" + this.state + ", lines=" + this.lines + ", totalTime=" + this.totalTime + ", step2Distance=" + this.step2Distance + ")";
    }

    public AnalysisStateBean(long j, long j2, double d, double d2, long j3, int i, @Nullable List<? extends LineBean> list, long j4, double d3) {
        this.startTime = j;
        this.endTime = j2;
        this.distance = d;
        this.avgSpeed = d2;
        this.avgStep = j3;
        this.state = i;
        this.lines = list;
        this.totalTime = j4;
        this.step2Distance = d3;
    }

    public /* synthetic */ AnalysisStateBean(long j, long j2, double d, double d2, long j3, int i, List list, long j4, double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? 0.0d : d, (i2 & 8) != 0 ? 0.0d : d2, (i2 & 16) != 0 ? 0L : j3, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? 0L : j4, (i2 & 256) == 0 ? d3 : 0.0d);
    }
}
