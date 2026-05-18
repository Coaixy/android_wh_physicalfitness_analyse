package com.zjwh.android_wh_physicalfitness.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/Stroke;", "", "width", "", "color", "", "dashWidth", "", "dashGap", "(ILjava/lang/String;FF)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getDashGap", "()F", "setDashGap", "(F)V", "getDashWidth", "setDashWidth", "getWidth", "()I", "setWidth", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class Stroke {

    @NotNull
    private String color;
    private float dashGap;
    private float dashWidth;
    private int width;

    public Stroke() {
        this(0, null, 0.0f, 0.0f, 15, null);
    }

    public static /* synthetic */ Stroke copy$default(Stroke stroke, int i, String str, float f, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = stroke.width;
        }
        if ((i2 & 2) != 0) {
            str = stroke.color;
        }
        if ((i2 & 4) != 0) {
            f = stroke.dashWidth;
        }
        if ((i2 & 8) != 0) {
            f2 = stroke.dashGap;
        }
        return stroke.copy(i, str, f, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* renamed from: component3, reason: from getter */
    public final float getDashWidth() {
        return this.dashWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final float getDashGap() {
        return this.dashGap;
    }

    @NotNull
    public final Stroke copy(int width, @NotNull String color, float dashWidth, float dashGap) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new Stroke(width, color, dashWidth, dashGap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stroke)) {
            return false;
        }
        Stroke stroke = (Stroke) other;
        return this.width == stroke.width && Intrinsics.areEqual(this.color, stroke.color) && Float.compare(this.dashWidth, stroke.dashWidth) == 0 && Float.compare(this.dashGap, stroke.dashGap) == 0;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final float getDashGap() {
        return this.dashGap;
    }

    public final float getDashWidth() {
        return this.dashWidth;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.width) * 31) + this.color.hashCode()) * 31) + Float.hashCode(this.dashWidth)) * 31) + Float.hashCode(this.dashGap);
    }

    public final void setColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.color = str;
    }

    public final void setDashGap(float f) {
        this.dashGap = f;
    }

    public final void setDashWidth(float f) {
        this.dashWidth = f;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @NotNull
    public String toString() {
        return "Stroke(width=" + this.width + ", color=" + this.color + ", dashWidth=" + this.dashWidth + ", dashGap=" + this.dashGap + ")";
    }

    public Stroke(int i, @NotNull String color, float f, float f2) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.width = i;
        this.color = color;
        this.dashWidth = f;
        this.dashGap = f2;
    }

    public /* synthetic */ Stroke(int i, String str, float f, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "#000000" : str, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? 0.0f : f2);
    }
}
