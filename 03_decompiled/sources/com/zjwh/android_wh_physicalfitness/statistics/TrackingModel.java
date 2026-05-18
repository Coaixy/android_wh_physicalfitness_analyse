package com.zjwh.android_wh_physicalfitness.statistics;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModel;", "", bm.e, "", "itemId", "", "createTime", "", "(ILjava/lang/String;J)V", "getCreateTime", "()J", "getItemId", "()Ljava/lang/String;", "getModule", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class TrackingModel {

    @SerializedName("createTime")
    private final long createTime;

    @SerializedName("itemId")
    @NotNull
    private final String itemId;

    @SerializedName(bm.e)
    private final int module;

    public TrackingModel(int i, @NotNull String itemId, long j) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.module = i;
        this.itemId = itemId;
        this.createTime = j;
    }

    public static /* synthetic */ TrackingModel copy$default(TrackingModel trackingModel, int i, String str, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = trackingModel.module;
        }
        if ((i2 & 2) != 0) {
            str = trackingModel.itemId;
        }
        if ((i2 & 4) != 0) {
            j = trackingModel.createTime;
        }
        return trackingModel.copy(i, str, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getModule() {
        return this.module;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: component3, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final TrackingModel copy(int module, @NotNull String itemId, long createTime) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new TrackingModel(module, itemId, createTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackingModel)) {
            return false;
        }
        TrackingModel trackingModel = (TrackingModel) other;
        return this.module == trackingModel.module && Intrinsics.areEqual(this.itemId, trackingModel.itemId) && this.createTime == trackingModel.createTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    public final int getModule() {
        return this.module;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.module) * 31) + this.itemId.hashCode()) * 31) + Long.hashCode(this.createTime);
    }

    @NotNull
    public String toString() {
        return "TrackingModel(module=" + this.module + ", itemId=" + this.itemId + ", createTime=" + this.createTime + ")";
    }
}
