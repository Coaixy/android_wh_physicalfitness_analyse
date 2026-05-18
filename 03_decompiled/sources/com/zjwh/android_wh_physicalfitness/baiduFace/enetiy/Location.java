package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Location;", "", "height", "", TtmlNode.LEFT, "rotation", "", Constant.MAP_KEY_TOP, "width", "(DDIDD)V", "getHeight", "()D", "getLeft", "getRotation", "()I", "getTop", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Location {
    private final double height;
    private final double left;
    private final int rotation;
    private final double top;
    private final double width;

    public Location(double d, double d2, int i, double d3, double d4) {
        this.height = d;
        this.left = d2;
        this.rotation = i;
        this.top = d3;
        this.width = d4;
    }

    /* renamed from: component1, reason: from getter */
    public final double getHeight() {
        return this.height;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLeft() {
        return this.left;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    /* renamed from: component4, reason: from getter */
    public final double getTop() {
        return this.top;
    }

    /* renamed from: component5, reason: from getter */
    public final double getWidth() {
        return this.width;
    }

    @NotNull
    public final Location copy(double height, double left, int rotation, double top2, double width) {
        return new Location(height, left, rotation, top2, width);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Double.compare(this.height, location.height) == 0 && Double.compare(this.left, location.left) == 0 && this.rotation == location.rotation && Double.compare(this.top, location.top) == 0 && Double.compare(this.width, location.width) == 0;
    }

    public final double getHeight() {
        return this.height;
    }

    public final double getLeft() {
        return this.left;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final double getTop() {
        return this.top;
    }

    public final double getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.height) * 31) + Double.hashCode(this.left)) * 31) + Integer.hashCode(this.rotation)) * 31) + Double.hashCode(this.top)) * 31) + Double.hashCode(this.width);
    }

    @NotNull
    public String toString() {
        return "Location(height=" + this.height + ", left=" + this.left + ", rotation=" + this.rotation + ", top=" + this.top + ", width=" + this.width + ")";
    }
}
