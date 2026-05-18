package com.zjwh.android_wh_physicalfitness.statistics;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bm;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(tableName = "DailyActive")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModelData;", "", "id", "", bm.e, "itemId", "", "createTime", "", "(IILjava/lang/String;J)V", "getCreateTime", "()J", "getId", "()I", "getItemId", "()Ljava/lang/String;", "getModule", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class TrackingModelData {

    @SerializedName("createTime")
    private final long createTime;

    @PrimaryKey(autoGenerate = true)
    private final int id;

    @SerializedName("itemId")
    @NotNull
    private final String itemId;

    @SerializedName(bm.e)
    private final int module;

    public TrackingModelData(int i, int i2, @NotNull String itemId, long j) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.id = i;
        this.module = i2;
        this.itemId = itemId;
        this.createTime = j;
    }

    public static /* synthetic */ TrackingModelData copy$default(TrackingModelData trackingModelData, int i, int i2, String str, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = trackingModelData.id;
        }
        if ((i3 & 2) != 0) {
            i2 = trackingModelData.module;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            str = trackingModelData.itemId;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            j = trackingModelData.createTime;
        }
        return trackingModelData.copy(i, i4, str2, j);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getModule() {
        return this.module;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: component4, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final TrackingModelData copy(int id, int module, @NotNull String itemId, long createTime) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new TrackingModelData(id, module, itemId, createTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackingModelData)) {
            return false;
        }
        TrackingModelData trackingModelData = (TrackingModelData) other;
        return this.id == trackingModelData.id && this.module == trackingModelData.module && Intrinsics.areEqual(this.itemId, trackingModelData.itemId) && this.createTime == trackingModelData.createTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    public final int getModule() {
        return this.module;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.module)) * 31) + this.itemId.hashCode()) * 31) + Long.hashCode(this.createTime);
    }

    @NotNull
    public String toString() {
        return "TrackingModelData(id=" + this.id + ", module=" + this.module + ", itemId=" + this.itemId + ", createTime=" + this.createTime + ")";
    }

    public /* synthetic */ TrackingModelData(int i, int i2, String str, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, i2, str, j);
    }
}
