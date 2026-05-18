package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003Jc\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0007HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Face;", "", "angle", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Angle;", "eye_status", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/EyeStatus;", "face_probability", "", "face_token", "", "location", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Location;", "mask", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Mask;", "not_spoofing", "quality", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Quality;", "spoofing", "(Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Angle;Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/EyeStatus;DLjava/lang/String;Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Location;Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Mask;DLcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Quality;D)V", "getAngle", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Angle;", "getEye_status", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/EyeStatus;", "getFace_probability", "()D", "getFace_token", "()Ljava/lang/String;", "getLocation", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Location;", "getMask", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Mask;", "getNot_spoofing", "getQuality", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Quality;", "getSpoofing", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Face {

    @NotNull
    private final Angle angle;

    @NotNull
    private final EyeStatus eye_status;
    private final double face_probability;

    @NotNull
    private final String face_token;

    @NotNull
    private final Location location;

    @NotNull
    private final Mask mask;
    private final double not_spoofing;

    @NotNull
    private final Quality quality;
    private final double spoofing;

    public Face(@NotNull Angle angle, @NotNull EyeStatus eye_status, double d, @NotNull String face_token, @NotNull Location location, @NotNull Mask mask, double d2, @NotNull Quality quality, double d3) {
        Intrinsics.checkNotNullParameter(angle, "angle");
        Intrinsics.checkNotNullParameter(eye_status, "eye_status");
        Intrinsics.checkNotNullParameter(face_token, "face_token");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(quality, "quality");
        this.angle = angle;
        this.eye_status = eye_status;
        this.face_probability = d;
        this.face_token = face_token;
        this.location = location;
        this.mask = mask;
        this.not_spoofing = d2;
        this.quality = quality;
        this.spoofing = d3;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Angle getAngle() {
        return this.angle;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EyeStatus getEye_status() {
        return this.eye_status;
    }

    /* renamed from: component3, reason: from getter */
    public final double getFace_probability() {
        return this.face_probability;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getFace_token() {
        return this.face_token;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final Mask getMask() {
        return this.mask;
    }

    /* renamed from: component7, reason: from getter */
    public final double getNot_spoofing() {
        return this.not_spoofing;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final Quality getQuality() {
        return this.quality;
    }

    /* renamed from: component9, reason: from getter */
    public final double getSpoofing() {
        return this.spoofing;
    }

    @NotNull
    public final Face copy(@NotNull Angle angle, @NotNull EyeStatus eye_status, double face_probability, @NotNull String face_token, @NotNull Location location, @NotNull Mask mask, double not_spoofing, @NotNull Quality quality, double spoofing) {
        Intrinsics.checkNotNullParameter(angle, "angle");
        Intrinsics.checkNotNullParameter(eye_status, "eye_status");
        Intrinsics.checkNotNullParameter(face_token, "face_token");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(quality, "quality");
        return new Face(angle, eye_status, face_probability, face_token, location, mask, not_spoofing, quality, spoofing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Face)) {
            return false;
        }
        Face face = (Face) other;
        return Intrinsics.areEqual(this.angle, face.angle) && Intrinsics.areEqual(this.eye_status, face.eye_status) && Double.compare(this.face_probability, face.face_probability) == 0 && Intrinsics.areEqual(this.face_token, face.face_token) && Intrinsics.areEqual(this.location, face.location) && Intrinsics.areEqual(this.mask, face.mask) && Double.compare(this.not_spoofing, face.not_spoofing) == 0 && Intrinsics.areEqual(this.quality, face.quality) && Double.compare(this.spoofing, face.spoofing) == 0;
    }

    @NotNull
    public final Angle getAngle() {
        return this.angle;
    }

    @NotNull
    public final EyeStatus getEye_status() {
        return this.eye_status;
    }

    public final double getFace_probability() {
        return this.face_probability;
    }

    @NotNull
    public final String getFace_token() {
        return this.face_token;
    }

    @NotNull
    public final Location getLocation() {
        return this.location;
    }

    @NotNull
    public final Mask getMask() {
        return this.mask;
    }

    public final double getNot_spoofing() {
        return this.not_spoofing;
    }

    @NotNull
    public final Quality getQuality() {
        return this.quality;
    }

    public final double getSpoofing() {
        return this.spoofing;
    }

    public int hashCode() {
        return (((((((((((((((this.angle.hashCode() * 31) + this.eye_status.hashCode()) * 31) + Double.hashCode(this.face_probability)) * 31) + this.face_token.hashCode()) * 31) + this.location.hashCode()) * 31) + this.mask.hashCode()) * 31) + Double.hashCode(this.not_spoofing)) * 31) + this.quality.hashCode()) * 31) + Double.hashCode(this.spoofing);
    }

    @NotNull
    public String toString() {
        return "Face(angle=" + this.angle + ", eye_status=" + this.eye_status + ", face_probability=" + this.face_probability + ", face_token=" + this.face_token + ", location=" + this.location + ", mask=" + this.mask + ", not_spoofing=" + this.not_spoofing + ", quality=" + this.quality + ", spoofing=" + this.spoofing + ")";
    }
}
