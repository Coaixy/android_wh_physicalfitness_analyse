package com.zjwh.android_wh_physicalfitness.entity.response;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/response/SdkAdSwitchBean;", "", "splashOpen", "", "splashType", "", "(ZI)V", "getSplashOpen", "()Z", "setSplashOpen", "(Z)V", "getSplashType", "()I", "setSplashType", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SdkAdSwitchBean {
    public static final int TYPE_DEFAULT = 0;
    public static final int TYPE_FULL = 1;
    private boolean splashOpen;
    private int splashType;

    public SdkAdSwitchBean(boolean z, int i) {
        this.splashOpen = z;
        this.splashType = i;
    }

    public static /* synthetic */ SdkAdSwitchBean copy$default(SdkAdSwitchBean sdkAdSwitchBean, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = sdkAdSwitchBean.splashOpen;
        }
        if ((i2 & 2) != 0) {
            i = sdkAdSwitchBean.splashType;
        }
        return sdkAdSwitchBean.copy(z, i);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSplashOpen() {
        return this.splashOpen;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSplashType() {
        return this.splashType;
    }

    @NotNull
    public final SdkAdSwitchBean copy(boolean splashOpen, int splashType) {
        return new SdkAdSwitchBean(splashOpen, splashType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkAdSwitchBean)) {
            return false;
        }
        SdkAdSwitchBean sdkAdSwitchBean = (SdkAdSwitchBean) other;
        return this.splashOpen == sdkAdSwitchBean.splashOpen && this.splashType == sdkAdSwitchBean.splashType;
    }

    public final boolean getSplashOpen() {
        return this.splashOpen;
    }

    public final int getSplashType() {
        return this.splashType;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.splashOpen) * 31) + Integer.hashCode(this.splashType);
    }

    public final void setSplashOpen(boolean z) {
        this.splashOpen = z;
    }

    public final void setSplashType(int i) {
        this.splashType = i;
    }

    @NotNull
    public String toString() {
        return "SdkAdSwitchBean(splashOpen=" + this.splashOpen + ", splashType=" + this.splashType + ")";
    }

    public /* synthetic */ SdkAdSwitchBean(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, i);
    }
}
