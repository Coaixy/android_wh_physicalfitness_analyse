package com.zjwh.android_wh_physicalfitness.entity;

import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/Point;", "", f.C, "", "lon", "glat", "glon", "pointsNumber", "", "(DDDDLjava/lang/String;)V", "getGlat", "()D", "getGlon", "getLat", "getLon", "getPointsNumber", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Point {
    private final double glat;
    private final double glon;
    private final double lat;
    private final double lon;

    @NotNull
    private final String pointsNumber;

    public Point(double d, double d2, double d3, double d4, @NotNull String pointsNumber) {
        Intrinsics.checkNotNullParameter(pointsNumber, "pointsNumber");
        this.lat = d;
        this.lon = d2;
        this.glat = d3;
        this.glon = d4;
        this.pointsNumber = pointsNumber;
    }

    /* renamed from: component1, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLon() {
        return this.lon;
    }

    /* renamed from: component3, reason: from getter */
    public final double getGlat() {
        return this.glat;
    }

    /* renamed from: component4, reason: from getter */
    public final double getGlon() {
        return this.glon;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPointsNumber() {
        return this.pointsNumber;
    }

    @NotNull
    public final Point copy(double lat, double lon, double glat, double glon, @NotNull String pointsNumber) {
        Intrinsics.checkNotNullParameter(pointsNumber, "pointsNumber");
        return new Point(lat, lon, glat, glon, pointsNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Point)) {
            return false;
        }
        Point point = (Point) other;
        return Double.compare(this.lat, point.lat) == 0 && Double.compare(this.lon, point.lon) == 0 && Double.compare(this.glat, point.glat) == 0 && Double.compare(this.glon, point.glon) == 0 && Intrinsics.areEqual(this.pointsNumber, point.pointsNumber);
    }

    public final double getGlat() {
        return this.glat;
    }

    public final double getGlon() {
        return this.glon;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLon() {
        return this.lon;
    }

    @NotNull
    public final String getPointsNumber() {
        return this.pointsNumber;
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.lat) * 31) + Double.hashCode(this.lon)) * 31) + Double.hashCode(this.glat)) * 31) + Double.hashCode(this.glon)) * 31) + this.pointsNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "Point(lat=" + this.lat + ", lon=" + this.lon + ", glat=" + this.glat + ", glon=" + this.glon + ", pointsNumber=" + this.pointsNumber + ")";
    }
}
