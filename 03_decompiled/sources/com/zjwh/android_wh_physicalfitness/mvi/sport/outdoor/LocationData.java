package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/LocationData;", "", f.C, "", f.D, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "(DDF)V", "getDirection", "()F", "getLat", "()D", "getLng", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class LocationData {
    private final float direction;
    private final double lat;
    private final double lng;

    public LocationData(double d, double d2, float f) {
        this.lat = d;
        this.lng = d2;
        this.direction = f;
    }

    public static /* synthetic */ LocationData copy$default(LocationData locationData, double d, double d2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            d = locationData.lat;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = locationData.lng;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            f = locationData.direction;
        }
        return locationData.copy(d3, d4, f);
    }

    /* renamed from: component1, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLng() {
        return this.lng;
    }

    /* renamed from: component3, reason: from getter */
    public final float getDirection() {
        return this.direction;
    }

    @NotNull
    public final LocationData copy(double lat, double lng, float direction) {
        return new LocationData(lat, lng, direction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationData)) {
            return false;
        }
        LocationData locationData = (LocationData) other;
        return Double.compare(this.lat, locationData.lat) == 0 && Double.compare(this.lng, locationData.lng) == 0 && Float.compare(this.direction, locationData.direction) == 0;
    }

    public final float getDirection() {
        return this.direction;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLng() {
        return this.lng;
    }

    public int hashCode() {
        return (((Double.hashCode(this.lat) * 31) + Double.hashCode(this.lng)) * 31) + Float.hashCode(this.direction);
    }

    @NotNull
    public String toString() {
        return "LocationData(lat=" + this.lat + ", lng=" + this.lng + ", direction=" + this.direction + ")";
    }
}
