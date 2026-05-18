package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ImageInfo;", "", "url", "", "dateTime", "", "deviceUid", "pointName", "venueName", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDateTime", "()J", "getDeviceUid", "()Ljava/lang/String;", "getPointName", "getUrl", "getVenueName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ImageInfo {
    private final long dateTime;

    @NotNull
    private final String deviceUid;

    @NotNull
    private final String pointName;

    @NotNull
    private final String url;

    @NotNull
    private final String venueName;

    public ImageInfo(@NotNull String url, long j, @NotNull String deviceUid, @NotNull String pointName, @NotNull String venueName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(deviceUid, "deviceUid");
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(venueName, "venueName");
        this.url = url;
        this.dateTime = j;
        this.deviceUid = deviceUid;
        this.pointName = pointName;
        this.venueName = venueName;
    }

    public static /* synthetic */ ImageInfo copy$default(ImageInfo imageInfo, String str, long j, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageInfo.url;
        }
        if ((i & 2) != 0) {
            j = imageInfo.dateTime;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = imageInfo.deviceUid;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = imageInfo.pointName;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = imageInfo.venueName;
        }
        return imageInfo.copy(str, j2, str5, str6, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final long getDateTime() {
        return this.dateTime;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDeviceUid() {
        return this.deviceUid;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPointName() {
        return this.pointName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getVenueName() {
        return this.venueName;
    }

    @NotNull
    public final ImageInfo copy(@NotNull String url, long dateTime, @NotNull String deviceUid, @NotNull String pointName, @NotNull String venueName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(deviceUid, "deviceUid");
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(venueName, "venueName");
        return new ImageInfo(url, dateTime, deviceUid, pointName, venueName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) other;
        return Intrinsics.areEqual(this.url, imageInfo.url) && this.dateTime == imageInfo.dateTime && Intrinsics.areEqual(this.deviceUid, imageInfo.deviceUid) && Intrinsics.areEqual(this.pointName, imageInfo.pointName) && Intrinsics.areEqual(this.venueName, imageInfo.venueName);
    }

    public final long getDateTime() {
        return this.dateTime;
    }

    @NotNull
    public final String getDeviceUid() {
        return this.deviceUid;
    }

    @NotNull
    public final String getPointName() {
        return this.pointName;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVenueName() {
        return this.venueName;
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + Long.hashCode(this.dateTime)) * 31) + this.deviceUid.hashCode()) * 31) + this.pointName.hashCode()) * 31) + this.venueName.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageInfo(url=" + this.url + ", dateTime=" + this.dateTime + ", deviceUid=" + this.deviceUid + ", pointName=" + this.pointName + ", venueName=" + this.venueName + ")";
    }
}
