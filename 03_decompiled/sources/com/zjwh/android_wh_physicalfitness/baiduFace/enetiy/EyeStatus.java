package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/EyeStatus;", "", "left_eye", "", "right_eye", "(DD)V", "getLeft_eye", "()D", "getRight_eye", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class EyeStatus {
    private final double left_eye;
    private final double right_eye;

    public EyeStatus(double d, double d2) {
        this.left_eye = d;
        this.right_eye = d2;
    }

    public static /* synthetic */ EyeStatus copy$default(EyeStatus eyeStatus, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = eyeStatus.left_eye;
        }
        if ((i & 2) != 0) {
            d2 = eyeStatus.right_eye;
        }
        return eyeStatus.copy(d, d2);
    }

    /* renamed from: component1, reason: from getter */
    public final double getLeft_eye() {
        return this.left_eye;
    }

    /* renamed from: component2, reason: from getter */
    public final double getRight_eye() {
        return this.right_eye;
    }

    @NotNull
    public final EyeStatus copy(double left_eye, double right_eye) {
        return new EyeStatus(left_eye, right_eye);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EyeStatus)) {
            return false;
        }
        EyeStatus eyeStatus = (EyeStatus) other;
        return Double.compare(this.left_eye, eyeStatus.left_eye) == 0 && Double.compare(this.right_eye, eyeStatus.right_eye) == 0;
    }

    public final double getLeft_eye() {
        return this.left_eye;
    }

    public final double getRight_eye() {
        return this.right_eye;
    }

    public int hashCode() {
        return (Double.hashCode(this.left_eye) * 31) + Double.hashCode(this.right_eye);
    }

    @NotNull
    public String toString() {
        return "EyeStatus(left_eye=" + this.left_eye + ", right_eye=" + this.right_eye + ")";
    }
}
