package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Angle;", "", "pitch", "", "roll", "yaw", "(DDD)V", "getPitch", "()D", "getRoll", "getYaw", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Angle {
    private final double pitch;
    private final double roll;
    private final double yaw;

    public Angle(double d, double d2, double d3) {
        this.pitch = d;
        this.roll = d2;
        this.yaw = d3;
    }

    public static /* synthetic */ Angle copy$default(Angle angle, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = angle.pitch;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = angle.roll;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = angle.yaw;
        }
        return angle.copy(d4, d5, d3);
    }

    /* renamed from: component1, reason: from getter */
    public final double getPitch() {
        return this.pitch;
    }

    /* renamed from: component2, reason: from getter */
    public final double getRoll() {
        return this.roll;
    }

    /* renamed from: component3, reason: from getter */
    public final double getYaw() {
        return this.yaw;
    }

    @NotNull
    public final Angle copy(double pitch, double roll, double yaw) {
        return new Angle(pitch, roll, yaw);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Angle)) {
            return false;
        }
        Angle angle = (Angle) other;
        return Double.compare(this.pitch, angle.pitch) == 0 && Double.compare(this.roll, angle.roll) == 0 && Double.compare(this.yaw, angle.yaw) == 0;
    }

    public final double getPitch() {
        return this.pitch;
    }

    public final double getRoll() {
        return this.roll;
    }

    public final double getYaw() {
        return this.yaw;
    }

    public int hashCode() {
        return (((Double.hashCode(this.pitch) * 31) + Double.hashCode(this.roll)) * 31) + Double.hashCode(this.yaw);
    }

    @NotNull
    public String toString() {
        return "Angle(pitch=" + this.pitch + ", roll=" + this.roll + ", yaw=" + this.yaw + ")";
    }
}
