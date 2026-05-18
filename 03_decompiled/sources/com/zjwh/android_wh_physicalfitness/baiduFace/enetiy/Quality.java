package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Quality;", "", "blur", "", "completeness", "", "illumination", "occlusion", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Occlusion;", "(DIDLcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Occlusion;)V", "getBlur", "()D", "getCompleteness", "()I", "getIllumination", "getOcclusion", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Occlusion;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Quality {
    private final double blur;
    private final int completeness;
    private final double illumination;

    @NotNull
    private final Occlusion occlusion;

    public Quality(double d, int i, double d2, @NotNull Occlusion occlusion) {
        Intrinsics.checkNotNullParameter(occlusion, "occlusion");
        this.blur = d;
        this.completeness = i;
        this.illumination = d2;
        this.occlusion = occlusion;
    }

    public static /* synthetic */ Quality copy$default(Quality quality, double d, int i, double d2, Occlusion occlusion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = quality.blur;
        }
        double d3 = d;
        if ((i2 & 2) != 0) {
            i = quality.completeness;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            d2 = quality.illumination;
        }
        double d4 = d2;
        if ((i2 & 8) != 0) {
            occlusion = quality.occlusion;
        }
        return quality.copy(d3, i3, d4, occlusion);
    }

    /* renamed from: component1, reason: from getter */
    public final double getBlur() {
        return this.blur;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCompleteness() {
        return this.completeness;
    }

    /* renamed from: component3, reason: from getter */
    public final double getIllumination() {
        return this.illumination;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Occlusion getOcclusion() {
        return this.occlusion;
    }

    @NotNull
    public final Quality copy(double blur, int completeness, double illumination, @NotNull Occlusion occlusion) {
        Intrinsics.checkNotNullParameter(occlusion, "occlusion");
        return new Quality(blur, completeness, illumination, occlusion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Quality)) {
            return false;
        }
        Quality quality = (Quality) other;
        return Double.compare(this.blur, quality.blur) == 0 && this.completeness == quality.completeness && Double.compare(this.illumination, quality.illumination) == 0 && Intrinsics.areEqual(this.occlusion, quality.occlusion);
    }

    public final double getBlur() {
        return this.blur;
    }

    public final int getCompleteness() {
        return this.completeness;
    }

    public final double getIllumination() {
        return this.illumination;
    }

    @NotNull
    public final Occlusion getOcclusion() {
        return this.occlusion;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.blur) * 31) + Integer.hashCode(this.completeness)) * 31) + Double.hashCode(this.illumination)) * 31) + this.occlusion.hashCode();
    }

    @NotNull
    public String toString() {
        return "Quality(blur=" + this.blur + ", completeness=" + this.completeness + ", illumination=" + this.illumination + ", occlusion=" + this.occlusion + ")";
    }
}
