package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Occlusion;", "", "chin_contour", "", "left_cheek", "left_eye", "mouth", "nose", "right_cheek", "right_eye", "(DDDDDDD)V", "getChin_contour", "()D", "getLeft_cheek", "getLeft_eye", "getMouth", "getNose", "getRight_cheek", "getRight_eye", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Occlusion {
    private final double chin_contour;
    private final double left_cheek;
    private final double left_eye;
    private final double mouth;
    private final double nose;
    private final double right_cheek;
    private final double right_eye;

    public Occlusion(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.chin_contour = d;
        this.left_cheek = d2;
        this.left_eye = d3;
        this.mouth = d4;
        this.nose = d5;
        this.right_cheek = d6;
        this.right_eye = d7;
    }

    /* renamed from: component1, reason: from getter */
    public final double getChin_contour() {
        return this.chin_contour;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLeft_cheek() {
        return this.left_cheek;
    }

    /* renamed from: component3, reason: from getter */
    public final double getLeft_eye() {
        return this.left_eye;
    }

    /* renamed from: component4, reason: from getter */
    public final double getMouth() {
        return this.mouth;
    }

    /* renamed from: component5, reason: from getter */
    public final double getNose() {
        return this.nose;
    }

    /* renamed from: component6, reason: from getter */
    public final double getRight_cheek() {
        return this.right_cheek;
    }

    /* renamed from: component7, reason: from getter */
    public final double getRight_eye() {
        return this.right_eye;
    }

    @NotNull
    public final Occlusion copy(double chin_contour, double left_cheek, double left_eye, double mouth, double nose, double right_cheek, double right_eye) {
        return new Occlusion(chin_contour, left_cheek, left_eye, mouth, nose, right_cheek, right_eye);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Occlusion)) {
            return false;
        }
        Occlusion occlusion = (Occlusion) other;
        return Double.compare(this.chin_contour, occlusion.chin_contour) == 0 && Double.compare(this.left_cheek, occlusion.left_cheek) == 0 && Double.compare(this.left_eye, occlusion.left_eye) == 0 && Double.compare(this.mouth, occlusion.mouth) == 0 && Double.compare(this.nose, occlusion.nose) == 0 && Double.compare(this.right_cheek, occlusion.right_cheek) == 0 && Double.compare(this.right_eye, occlusion.right_eye) == 0;
    }

    public final double getChin_contour() {
        return this.chin_contour;
    }

    public final double getLeft_cheek() {
        return this.left_cheek;
    }

    public final double getLeft_eye() {
        return this.left_eye;
    }

    public final double getMouth() {
        return this.mouth;
    }

    public final double getNose() {
        return this.nose;
    }

    public final double getRight_cheek() {
        return this.right_cheek;
    }

    public final double getRight_eye() {
        return this.right_eye;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.chin_contour) * 31) + Double.hashCode(this.left_cheek)) * 31) + Double.hashCode(this.left_eye)) * 31) + Double.hashCode(this.mouth)) * 31) + Double.hashCode(this.nose)) * 31) + Double.hashCode(this.right_cheek)) * 31) + Double.hashCode(this.right_eye);
    }

    @NotNull
    public String toString() {
        return "Occlusion(chin_contour=" + this.chin_contour + ", left_cheek=" + this.left_cheek + ", left_eye=" + this.left_eye + ", mouth=" + this.mouth + ", nose=" + this.nose + ", right_cheek=" + this.right_cheek + ", right_eye=" + this.right_eye + ")";
    }
}
