package com.zjwh.android_wh_physicalfitness.entity.sport;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "", "resId", "", "target", "", "(ILjava/lang/String;)V", "getResId", "()I", "setResId", "(I)V", "getTarget", "()Ljava/lang/String;", "setTarget", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TargetItemBean {
    private int resId;

    @NotNull
    private String target;

    public TargetItemBean(int i, @NotNull String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.resId = i;
        this.target = target;
    }

    public static /* synthetic */ TargetItemBean copy$default(TargetItemBean targetItemBean, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = targetItemBean.resId;
        }
        if ((i2 & 2) != 0) {
            str = targetItemBean.target;
        }
        return targetItemBean.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getResId() {
        return this.resId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    @NotNull
    public final TargetItemBean copy(int resId, @NotNull String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return new TargetItemBean(resId, target);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TargetItemBean)) {
            return false;
        }
        TargetItemBean targetItemBean = (TargetItemBean) other;
        return this.resId == targetItemBean.resId && Intrinsics.areEqual(this.target, targetItemBean.target);
    }

    public final int getResId() {
        return this.resId;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public int hashCode() {
        return (Integer.hashCode(this.resId) * 31) + this.target.hashCode();
    }

    public final void setResId(int i) {
        this.resId = i;
    }

    public final void setTarget(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.target = str;
    }

    @NotNull
    public String toString() {
        return "TargetItemBean(resId=" + this.resId + ", target=" + this.target + ")";
    }
}
