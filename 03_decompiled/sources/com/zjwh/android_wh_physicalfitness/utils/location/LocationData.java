package com.zjwh.android_wh_physicalfitness.utils.location;

import com.hihonor.adsdk.base.g.j.e.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\bC\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0002\u0010\u001cJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u000bHÆ\u0003J\t\u0010H\u001a\u00020\rHÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003Jå\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010L\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\u0003HÖ\u0001J\t\u0010O\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010-R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$¨\u0006P"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationData;", "", a.Q0, "", "gLat", "", "gLng", "getTime", "", "locType", "radius", "", "isGPSLocation", "", "bdAltitude", "bdDirection", "bdGpsStatus", "bdSpeed", "bLat", "bLng", "userIndoorState", "provider", "mockGpsStrategy", "realAddress", "locationId", "coorType", "mockGpsProbability", "disToRealLocation", "(IDDLjava/lang/String;IFZDFIFDDILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ID)V", "getBLat", "()D", "getBLng", "getBdAltitude", "getBdDirection", "()F", "getBdGpsStatus", "()I", "getBdSpeed", "getCoorType", "()Ljava/lang/String;", "getCount", "getDisToRealLocation", "getGLat", "getGLng", "getGetTime", "()Z", "getLocType", "getLocationId", "getMockGpsProbability", "getMockGpsStrategy", "getProvider", "getRadius", "getRealAddress", "getUserIndoorState", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class LocationData {
    private final double bLat;
    private final double bLng;
    private final double bdAltitude;
    private final float bdDirection;
    private final int bdGpsStatus;
    private final float bdSpeed;

    @Nullable
    private final String coorType;
    private final int count;
    private final double disToRealLocation;
    private final double gLat;
    private final double gLng;

    @Nullable
    private final String getTime;
    private final boolean isGPSLocation;
    private final int locType;

    @Nullable
    private final String locationId;
    private final int mockGpsProbability;
    private final int mockGpsStrategy;

    @Nullable
    private final String provider;
    private final float radius;

    @Nullable
    private final String realAddress;
    private final int userIndoorState;

    public LocationData(int i, double d, double d2, @Nullable String str, int i2, float f, boolean z, double d3, float f2, int i3, float f3, double d4, double d5, int i4, @Nullable String str2, int i5, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i6, double d6) {
        this.count = i;
        this.gLat = d;
        this.gLng = d2;
        this.getTime = str;
        this.locType = i2;
        this.radius = f;
        this.isGPSLocation = z;
        this.bdAltitude = d3;
        this.bdDirection = f2;
        this.bdGpsStatus = i3;
        this.bdSpeed = f3;
        this.bLat = d4;
        this.bLng = d5;
        this.userIndoorState = i4;
        this.provider = str2;
        this.mockGpsStrategy = i5;
        this.realAddress = str3;
        this.locationId = str4;
        this.coorType = str5;
        this.mockGpsProbability = i6;
        this.disToRealLocation = d6;
    }

    public static /* synthetic */ LocationData copy$default(LocationData locationData, int i, double d, double d2, String str, int i2, float f, boolean z, double d3, float f2, int i3, float f3, double d4, double d5, int i4, String str2, int i5, String str3, String str4, String str5, int i6, double d6, int i7, Object obj) {
        int i8 = (i7 & 1) != 0 ? locationData.count : i;
        double d7 = (i7 & 2) != 0 ? locationData.gLat : d;
        double d8 = (i7 & 4) != 0 ? locationData.gLng : d2;
        String str6 = (i7 & 8) != 0 ? locationData.getTime : str;
        int i9 = (i7 & 16) != 0 ? locationData.locType : i2;
        float f4 = (i7 & 32) != 0 ? locationData.radius : f;
        boolean z2 = (i7 & 64) != 0 ? locationData.isGPSLocation : z;
        double d9 = (i7 & 128) != 0 ? locationData.bdAltitude : d3;
        float f5 = (i7 & 256) != 0 ? locationData.bdDirection : f2;
        int i10 = (i7 & 512) != 0 ? locationData.bdGpsStatus : i3;
        return locationData.copy(i8, d7, d8, str6, i9, f4, z2, d9, f5, i10, (i7 & 1024) != 0 ? locationData.bdSpeed : f3, (i7 & 2048) != 0 ? locationData.bLat : d4, (i7 & 4096) != 0 ? locationData.bLng : d5, (i7 & 8192) != 0 ? locationData.userIndoorState : i4, (i7 & 16384) != 0 ? locationData.provider : str2, (i7 & 32768) != 0 ? locationData.mockGpsStrategy : i5, (i7 & 65536) != 0 ? locationData.realAddress : str3, (i7 & 131072) != 0 ? locationData.locationId : str4, (i7 & 262144) != 0 ? locationData.coorType : str5, (i7 & 524288) != 0 ? locationData.mockGpsProbability : i6, (i7 & 1048576) != 0 ? locationData.disToRealLocation : d6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component10, reason: from getter */
    public final int getBdGpsStatus() {
        return this.bdGpsStatus;
    }

    /* renamed from: component11, reason: from getter */
    public final float getBdSpeed() {
        return this.bdSpeed;
    }

    /* renamed from: component12, reason: from getter */
    public final double getBLat() {
        return this.bLat;
    }

    /* renamed from: component13, reason: from getter */
    public final double getBLng() {
        return this.bLng;
    }

    /* renamed from: component14, reason: from getter */
    public final int getUserIndoorState() {
        return this.userIndoorState;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* renamed from: component16, reason: from getter */
    public final int getMockGpsStrategy() {
        return this.mockGpsStrategy;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getRealAddress() {
        return this.realAddress;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getCoorType() {
        return this.coorType;
    }

    /* renamed from: component2, reason: from getter */
    public final double getGLat() {
        return this.gLat;
    }

    /* renamed from: component20, reason: from getter */
    public final int getMockGpsProbability() {
        return this.mockGpsProbability;
    }

    /* renamed from: component21, reason: from getter */
    public final double getDisToRealLocation() {
        return this.disToRealLocation;
    }

    /* renamed from: component3, reason: from getter */
    public final double getGLng() {
        return this.gLng;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getGetTime() {
        return this.getTime;
    }

    /* renamed from: component5, reason: from getter */
    public final int getLocType() {
        return this.locType;
    }

    /* renamed from: component6, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsGPSLocation() {
        return this.isGPSLocation;
    }

    /* renamed from: component8, reason: from getter */
    public final double getBdAltitude() {
        return this.bdAltitude;
    }

    /* renamed from: component9, reason: from getter */
    public final float getBdDirection() {
        return this.bdDirection;
    }

    @NotNull
    public final LocationData copy(int count, double gLat, double gLng, @Nullable String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, @Nullable String provider, int mockGpsStrategy, @Nullable String realAddress, @Nullable String locationId, @Nullable String coorType, int mockGpsProbability, double disToRealLocation) {
        return new LocationData(count, gLat, gLng, getTime, locType, radius, isGPSLocation, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, bLat, bLng, userIndoorState, provider, mockGpsStrategy, realAddress, locationId, coorType, mockGpsProbability, disToRealLocation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationData)) {
            return false;
        }
        LocationData locationData = (LocationData) other;
        return this.count == locationData.count && Double.compare(this.gLat, locationData.gLat) == 0 && Double.compare(this.gLng, locationData.gLng) == 0 && Intrinsics.areEqual(this.getTime, locationData.getTime) && this.locType == locationData.locType && Float.compare(this.radius, locationData.radius) == 0 && this.isGPSLocation == locationData.isGPSLocation && Double.compare(this.bdAltitude, locationData.bdAltitude) == 0 && Float.compare(this.bdDirection, locationData.bdDirection) == 0 && this.bdGpsStatus == locationData.bdGpsStatus && Float.compare(this.bdSpeed, locationData.bdSpeed) == 0 && Double.compare(this.bLat, locationData.bLat) == 0 && Double.compare(this.bLng, locationData.bLng) == 0 && this.userIndoorState == locationData.userIndoorState && Intrinsics.areEqual(this.provider, locationData.provider) && this.mockGpsStrategy == locationData.mockGpsStrategy && Intrinsics.areEqual(this.realAddress, locationData.realAddress) && Intrinsics.areEqual(this.locationId, locationData.locationId) && Intrinsics.areEqual(this.coorType, locationData.coorType) && this.mockGpsProbability == locationData.mockGpsProbability && Double.compare(this.disToRealLocation, locationData.disToRealLocation) == 0;
    }

    public final double getBLat() {
        return this.bLat;
    }

    public final double getBLng() {
        return this.bLng;
    }

    public final double getBdAltitude() {
        return this.bdAltitude;
    }

    public final float getBdDirection() {
        return this.bdDirection;
    }

    public final int getBdGpsStatus() {
        return this.bdGpsStatus;
    }

    public final float getBdSpeed() {
        return this.bdSpeed;
    }

    @Nullable
    public final String getCoorType() {
        return this.coorType;
    }

    public final int getCount() {
        return this.count;
    }

    public final double getDisToRealLocation() {
        return this.disToRealLocation;
    }

    public final double getGLat() {
        return this.gLat;
    }

    public final double getGLng() {
        return this.gLng;
    }

    @Nullable
    public final String getGetTime() {
        return this.getTime;
    }

    public final int getLocType() {
        return this.locType;
    }

    @Nullable
    public final String getLocationId() {
        return this.locationId;
    }

    public final int getMockGpsProbability() {
        return this.mockGpsProbability;
    }

    public final int getMockGpsStrategy() {
        return this.mockGpsStrategy;
    }

    @Nullable
    public final String getProvider() {
        return this.provider;
    }

    public final float getRadius() {
        return this.radius;
    }

    @Nullable
    public final String getRealAddress() {
        return this.realAddress;
    }

    public final int getUserIndoorState() {
        return this.userIndoorState;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.count) * 31) + Double.hashCode(this.gLat)) * 31) + Double.hashCode(this.gLng)) * 31;
        String str = this.getTime;
        int hashCode2 = (((((((((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.locType)) * 31) + Float.hashCode(this.radius)) * 31) + Boolean.hashCode(this.isGPSLocation)) * 31) + Double.hashCode(this.bdAltitude)) * 31) + Float.hashCode(this.bdDirection)) * 31) + Integer.hashCode(this.bdGpsStatus)) * 31) + Float.hashCode(this.bdSpeed)) * 31) + Double.hashCode(this.bLat)) * 31) + Double.hashCode(this.bLng)) * 31) + Integer.hashCode(this.userIndoorState)) * 31;
        String str2 = this.provider;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.mockGpsStrategy)) * 31;
        String str3 = this.realAddress;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.locationId;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coorType;
        return ((((hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.mockGpsProbability)) * 31) + Double.hashCode(this.disToRealLocation);
    }

    public final boolean isGPSLocation() {
        return this.isGPSLocation;
    }

    @NotNull
    public String toString() {
        return "LocationData(count=" + this.count + ", gLat=" + this.gLat + ", gLng=" + this.gLng + ", getTime=" + this.getTime + ", locType=" + this.locType + ", radius=" + this.radius + ", isGPSLocation=" + this.isGPSLocation + ", bdAltitude=" + this.bdAltitude + ", bdDirection=" + this.bdDirection + ", bdGpsStatus=" + this.bdGpsStatus + ", bdSpeed=" + this.bdSpeed + ", bLat=" + this.bLat + ", bLng=" + this.bLng + ", userIndoorState=" + this.userIndoorState + ", provider=" + this.provider + ", mockGpsStrategy=" + this.mockGpsStrategy + ", realAddress=" + this.realAddress + ", locationId=" + this.locationId + ", coorType=" + this.coorType + ", mockGpsProbability=" + this.mockGpsProbability + ", disToRealLocation=" + this.disToRealLocation + ")";
    }
}
