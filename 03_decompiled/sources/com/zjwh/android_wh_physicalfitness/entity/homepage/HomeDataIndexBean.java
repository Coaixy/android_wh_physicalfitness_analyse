package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JL\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeDataIndexBean;", "", "bestSpeed", "", "longestDistance", "", "longestTime", "runCountLength", "weekCalorie", "weekRunLength", "(DIIILjava/lang/Double;I)V", "getBestSpeed", "()D", "getLongestDistance", "()I", "getLongestTime", "getRunCountLength", "getWeekCalorie", "()Ljava/lang/Double;", "setWeekCalorie", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getWeekRunLength", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(DIIILjava/lang/Double;I)Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeDataIndexBean;", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomeDataIndexBean {
    private final double bestSpeed;
    private final int longestDistance;
    private final int longestTime;
    private final int runCountLength;

    @Nullable
    private Double weekCalorie;
    private final int weekRunLength;

    public HomeDataIndexBean(double d, int i, int i2, int i3, @Nullable Double d2, int i4) {
        this.bestSpeed = d;
        this.longestDistance = i;
        this.longestTime = i2;
        this.runCountLength = i3;
        this.weekCalorie = d2;
        this.weekRunLength = i4;
    }

    /* renamed from: component1, reason: from getter */
    public final double getBestSpeed() {
        return this.bestSpeed;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLongestDistance() {
        return this.longestDistance;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLongestTime() {
        return this.longestTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getRunCountLength() {
        return this.runCountLength;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Double getWeekCalorie() {
        return this.weekCalorie;
    }

    /* renamed from: component6, reason: from getter */
    public final int getWeekRunLength() {
        return this.weekRunLength;
    }

    @NotNull
    public final HomeDataIndexBean copy(double bestSpeed, int longestDistance, int longestTime, int runCountLength, @Nullable Double weekCalorie, int weekRunLength) {
        return new HomeDataIndexBean(bestSpeed, longestDistance, longestTime, runCountLength, weekCalorie, weekRunLength);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeDataIndexBean)) {
            return false;
        }
        HomeDataIndexBean homeDataIndexBean = (HomeDataIndexBean) other;
        return Double.compare(this.bestSpeed, homeDataIndexBean.bestSpeed) == 0 && this.longestDistance == homeDataIndexBean.longestDistance && this.longestTime == homeDataIndexBean.longestTime && this.runCountLength == homeDataIndexBean.runCountLength && Intrinsics.areEqual((Object) this.weekCalorie, (Object) homeDataIndexBean.weekCalorie) && this.weekRunLength == homeDataIndexBean.weekRunLength;
    }

    public final double getBestSpeed() {
        return this.bestSpeed;
    }

    public final int getLongestDistance() {
        return this.longestDistance;
    }

    public final int getLongestTime() {
        return this.longestTime;
    }

    public final int getRunCountLength() {
        return this.runCountLength;
    }

    @Nullable
    public final Double getWeekCalorie() {
        return this.weekCalorie;
    }

    public final int getWeekRunLength() {
        return this.weekRunLength;
    }

    public int hashCode() {
        int hashCode = ((((((Double.hashCode(this.bestSpeed) * 31) + Integer.hashCode(this.longestDistance)) * 31) + Integer.hashCode(this.longestTime)) * 31) + Integer.hashCode(this.runCountLength)) * 31;
        Double d = this.weekCalorie;
        return ((hashCode + (d == null ? 0 : d.hashCode())) * 31) + Integer.hashCode(this.weekRunLength);
    }

    public final void setWeekCalorie(@Nullable Double d) {
        this.weekCalorie = d;
    }

    @NotNull
    public String toString() {
        return "HomeDataIndexBean(bestSpeed=" + this.bestSpeed + ", longestDistance=" + this.longestDistance + ", longestTime=" + this.longestTime + ", runCountLength=" + this.runCountLength + ", weekCalorie=" + this.weekCalorie + ", weekRunLength=" + this.weekRunLength + ")";
    }
}
