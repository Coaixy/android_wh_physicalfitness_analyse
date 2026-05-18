package com.zjwh.android_wh_physicalfitness.statistics;

import com.google.gson.annotations.SerializedName;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/UploadTrackingEntity;", "", "data", "", "Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModel;", "sn", "", CacheDataUtils.DEVICE_KEY_ANDROID_ID, "androidMac", "unid", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getAndroidId", "()Ljava/lang/String;", "getAndroidMac", "getData", "()Ljava/util/List;", "getSn", "getUnid", "()I", "setUnid", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class UploadTrackingEntity {

    @SerializedName(CacheDataUtils.DEVICE_KEY_ANDROID_ID)
    @NotNull
    private final String androidId;

    @SerializedName("androidMac")
    @NotNull
    private final String androidMac;

    @SerializedName("data")
    @NotNull
    private final List<TrackingModel> data;

    @SerializedName("sn")
    @NotNull
    private final String sn;

    @SerializedName("unid")
    private int unid;

    public UploadTrackingEntity(@NotNull List<TrackingModel> data, @NotNull String sn, @NotNull String androidId, @NotNull String androidMac, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sn, "sn");
        Intrinsics.checkNotNullParameter(androidId, "androidId");
        Intrinsics.checkNotNullParameter(androidMac, "androidMac");
        this.data = data;
        this.sn = sn;
        this.androidId = androidId;
        this.androidMac = androidMac;
        this.unid = i;
    }

    public static /* synthetic */ UploadTrackingEntity copy$default(UploadTrackingEntity uploadTrackingEntity, List list, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = uploadTrackingEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = uploadTrackingEntity.sn;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = uploadTrackingEntity.androidId;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = uploadTrackingEntity.androidMac;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            i = uploadTrackingEntity.unid;
        }
        return uploadTrackingEntity.copy(list, str4, str5, str6, i);
    }

    @NotNull
    public final List<TrackingModel> component1() {
        return this.data;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSn() {
        return this.sn;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAndroidId() {
        return this.androidId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAndroidMac() {
        return this.androidMac;
    }

    /* renamed from: component5, reason: from getter */
    public final int getUnid() {
        return this.unid;
    }

    @NotNull
    public final UploadTrackingEntity copy(@NotNull List<TrackingModel> data, @NotNull String sn, @NotNull String androidId, @NotNull String androidMac, int unid) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sn, "sn");
        Intrinsics.checkNotNullParameter(androidId, "androidId");
        Intrinsics.checkNotNullParameter(androidMac, "androidMac");
        return new UploadTrackingEntity(data, sn, androidId, androidMac, unid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadTrackingEntity)) {
            return false;
        }
        UploadTrackingEntity uploadTrackingEntity = (UploadTrackingEntity) other;
        return Intrinsics.areEqual(this.data, uploadTrackingEntity.data) && Intrinsics.areEqual(this.sn, uploadTrackingEntity.sn) && Intrinsics.areEqual(this.androidId, uploadTrackingEntity.androidId) && Intrinsics.areEqual(this.androidMac, uploadTrackingEntity.androidMac) && this.unid == uploadTrackingEntity.unid;
    }

    @NotNull
    public final String getAndroidId() {
        return this.androidId;
    }

    @NotNull
    public final String getAndroidMac() {
        return this.androidMac;
    }

    @NotNull
    public final List<TrackingModel> getData() {
        return this.data;
    }

    @NotNull
    public final String getSn() {
        return this.sn;
    }

    public final int getUnid() {
        return this.unid;
    }

    public int hashCode() {
        return (((((((this.data.hashCode() * 31) + this.sn.hashCode()) * 31) + this.androidId.hashCode()) * 31) + this.androidMac.hashCode()) * 31) + Integer.hashCode(this.unid);
    }

    public final void setUnid(int i) {
        this.unid = i;
    }

    @NotNull
    public String toString() {
        return "UploadTrackingEntity(data=" + this.data + ", sn=" + this.sn + ", androidId=" + this.androidId + ", androidMac=" + this.androidMac + ", unid=" + this.unid + ")";
    }

    public /* synthetic */ UploadTrackingEntity(List list, String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? 0 : i);
    }
}
