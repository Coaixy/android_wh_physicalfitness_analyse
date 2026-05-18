package com.zjwh.android_wh_physicalfitness.entity.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0012\u001a\u00020\u000fJ\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/response/SdkAdSwitchItemBeanItem;", "", "status", "", "type", "", "(ILjava/lang/String;)V", "getStatus", "()I", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "isAdStart", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SdkAdSwitchItemBeanItem {
    private final int status;

    @NotNull
    private final String type;

    public SdkAdSwitchItemBeanItem(int i, @NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.status = i;
        this.type = type;
    }

    public static /* synthetic */ SdkAdSwitchItemBeanItem copy$default(SdkAdSwitchItemBeanItem sdkAdSwitchItemBeanItem, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sdkAdSwitchItemBeanItem.status;
        }
        if ((i2 & 2) != 0) {
            str = sdkAdSwitchItemBeanItem.type;
        }
        return sdkAdSwitchItemBeanItem.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final SdkAdSwitchItemBeanItem copy(int status, @NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new SdkAdSwitchItemBeanItem(status, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkAdSwitchItemBeanItem)) {
            return false;
        }
        SdkAdSwitchItemBeanItem sdkAdSwitchItemBeanItem = (SdkAdSwitchItemBeanItem) other;
        return this.status == sdkAdSwitchItemBeanItem.status && Intrinsics.areEqual(this.type, sdkAdSwitchItemBeanItem.type);
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.status) * 31) + this.type.hashCode();
    }

    public final boolean isAdStart() {
        return this.status == 0;
    }

    @NotNull
    public String toString() {
        return "SdkAdSwitchItemBeanItem(status=" + this.status + ", type=" + this.type + ")";
    }
}
