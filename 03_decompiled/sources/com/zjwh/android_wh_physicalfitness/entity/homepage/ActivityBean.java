package com.zjwh.android_wh_physicalfitness.entity.homepage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/ActivityBean;", "", "activityId", "", "ignoreAd", "", "imgUrl", "", "jumpUrl", "available", "(IZLjava/lang/String;Ljava/lang/String;Z)V", "getActivityId", "()I", "getAvailable", "()Z", "getIgnoreAd", "getImgUrl", "()Ljava/lang/String;", "getJumpUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ActivityBean {
    private final int activityId;
    private final boolean available;
    private final boolean ignoreAd;

    @Nullable
    private final String imgUrl;

    @Nullable
    private final String jumpUrl;

    public ActivityBean(int i, boolean z, @Nullable String str, @Nullable String str2, boolean z2) {
        this.activityId = i;
        this.ignoreAd = z;
        this.imgUrl = str;
        this.jumpUrl = str2;
        this.available = z2;
    }

    public static /* synthetic */ ActivityBean copy$default(ActivityBean activityBean, int i, boolean z, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = activityBean.activityId;
        }
        if ((i2 & 2) != 0) {
            z = activityBean.ignoreAd;
        }
        boolean z3 = z;
        if ((i2 & 4) != 0) {
            str = activityBean.imgUrl;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            str2 = activityBean.jumpUrl;
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            z2 = activityBean.available;
        }
        return activityBean.copy(i, z3, str3, str4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getActivityId() {
        return this.activityId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIgnoreAd() {
        return this.ignoreAd;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final ActivityBean copy(int activityId, boolean ignoreAd, @Nullable String imgUrl, @Nullable String jumpUrl, boolean available) {
        return new ActivityBean(activityId, ignoreAd, imgUrl, jumpUrl, available);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityBean)) {
            return false;
        }
        ActivityBean activityBean = (ActivityBean) other;
        return this.activityId == activityBean.activityId && this.ignoreAd == activityBean.ignoreAd && Intrinsics.areEqual(this.imgUrl, activityBean.imgUrl) && Intrinsics.areEqual(this.jumpUrl, activityBean.jumpUrl) && this.available == activityBean.available;
    }

    public final int getActivityId() {
        return this.activityId;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getIgnoreAd() {
        return this.ignoreAd;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.activityId) * 31) + Boolean.hashCode(this.ignoreAd)) * 31;
        String str = this.imgUrl;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.jumpUrl;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.available);
    }

    @NotNull
    public String toString() {
        return "ActivityBean(activityId=" + this.activityId + ", ignoreAd=" + this.ignoreAd + ", imgUrl=" + this.imgUrl + ", jumpUrl=" + this.jumpUrl + ", available=" + this.available + ")";
    }
}
