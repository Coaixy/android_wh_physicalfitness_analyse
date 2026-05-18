package com.zjwh.android_wh_physicalfitness.service;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "", "()V", "FreezeDetected", "MyLocationUpdate", "PauseTimeUpdate", "SatelliteChanged", "SpaceTip", "ZoomTo", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$FreezeDetected;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$MyLocationUpdate;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$PauseTimeUpdate;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$SatelliteChanged;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$SpaceTip;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$ZoomTo;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class ServiceEvent {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$FreezeDetected;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class FreezeDetected extends ServiceEvent {

        @NotNull
        public static final FreezeDetected INSTANCE = new FreezeDetected();

        private FreezeDetected() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof FreezeDetected);
        }

        public int hashCode() {
            return -1130658450;
        }

        @NotNull
        public String toString() {
            return "FreezeDetected";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$MyLocationUpdate;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "latLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "(Lcom/zjwh/sw/map/entity/SWLatLng;F)V", "getDirection", "()F", "getLatLng", "()Lcom/zjwh/sw/map/entity/SWLatLng;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MyLocationUpdate extends ServiceEvent {
        private final float direction;

        @NotNull
        private final SWLatLng latLng;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyLocationUpdate(@NotNull SWLatLng latLng, float f) {
            super(null);
            Intrinsics.checkNotNullParameter(latLng, "latLng");
            this.latLng = latLng;
            this.direction = f;
        }

        public static /* synthetic */ MyLocationUpdate copy$default(MyLocationUpdate myLocationUpdate, SWLatLng sWLatLng, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                sWLatLng = myLocationUpdate.latLng;
            }
            if ((i & 2) != 0) {
                f = myLocationUpdate.direction;
            }
            return myLocationUpdate.copy(sWLatLng, f);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SWLatLng getLatLng() {
            return this.latLng;
        }

        /* renamed from: component2, reason: from getter */
        public final float getDirection() {
            return this.direction;
        }

        @NotNull
        public final MyLocationUpdate copy(@NotNull SWLatLng latLng, float direction) {
            Intrinsics.checkNotNullParameter(latLng, "latLng");
            return new MyLocationUpdate(latLng, direction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MyLocationUpdate)) {
                return false;
            }
            MyLocationUpdate myLocationUpdate = (MyLocationUpdate) other;
            return Intrinsics.areEqual(this.latLng, myLocationUpdate.latLng) && Float.compare(this.direction, myLocationUpdate.direction) == 0;
        }

        public final float getDirection() {
            return this.direction;
        }

        @NotNull
        public final SWLatLng getLatLng() {
            return this.latLng;
        }

        public int hashCode() {
            return (this.latLng.hashCode() * 31) + Float.hashCode(this.direction);
        }

        @NotNull
        public String toString() {
            return "MyLocationUpdate(latLng=" + this.latLng + ", direction=" + this.direction + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$PauseTimeUpdate;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "remaining", "", "showDialog", "", "(JZ)V", "getRemaining", "()J", "getShowDialog", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PauseTimeUpdate extends ServiceEvent {
        private final long remaining;
        private final boolean showDialog;

        public PauseTimeUpdate(long j, boolean z) {
            super(null);
            this.remaining = j;
            this.showDialog = z;
        }

        public static /* synthetic */ PauseTimeUpdate copy$default(PauseTimeUpdate pauseTimeUpdate, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = pauseTimeUpdate.remaining;
            }
            if ((i & 2) != 0) {
                z = pauseTimeUpdate.showDialog;
            }
            return pauseTimeUpdate.copy(j, z);
        }

        /* renamed from: component1, reason: from getter */
        public final long getRemaining() {
            return this.remaining;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShowDialog() {
            return this.showDialog;
        }

        @NotNull
        public final PauseTimeUpdate copy(long remaining, boolean showDialog) {
            return new PauseTimeUpdate(remaining, showDialog);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PauseTimeUpdate)) {
                return false;
            }
            PauseTimeUpdate pauseTimeUpdate = (PauseTimeUpdate) other;
            return this.remaining == pauseTimeUpdate.remaining && this.showDialog == pauseTimeUpdate.showDialog;
        }

        public final long getRemaining() {
            return this.remaining;
        }

        public final boolean getShowDialog() {
            return this.showDialog;
        }

        public int hashCode() {
            return (Long.hashCode(this.remaining) * 31) + Boolean.hashCode(this.showDialog);
        }

        @NotNull
        public String toString() {
            return "PauseTimeUpdate(remaining=" + this.remaining + ", showDialog=" + this.showDialog + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$SatelliteChanged;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "num", "", "(I)V", "getNum", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class SatelliteChanged extends ServiceEvent {
        private final int num;

        public SatelliteChanged(int i) {
            super(null);
            this.num = i;
        }

        public static /* synthetic */ SatelliteChanged copy$default(SatelliteChanged satelliteChanged, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = satelliteChanged.num;
            }
            return satelliteChanged.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getNum() {
            return this.num;
        }

        @NotNull
        public final SatelliteChanged copy(int num) {
            return new SatelliteChanged(num);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SatelliteChanged) && this.num == ((SatelliteChanged) other).num;
        }

        public final int getNum() {
            return this.num;
        }

        public int hashCode() {
            return Integer.hashCode(this.num);
        }

        @NotNull
        public String toString() {
            return "SatelliteChanged(num=" + this.num + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$SpaceTip;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "isOpenSpace", "", "showRebootTip", "(ZZ)V", "()Z", "getShowRebootTip", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class SpaceTip extends ServiceEvent {
        private final boolean isOpenSpace;
        private final boolean showRebootTip;

        public SpaceTip(boolean z, boolean z2) {
            super(null);
            this.isOpenSpace = z;
            this.showRebootTip = z2;
        }

        public static /* synthetic */ SpaceTip copy$default(SpaceTip spaceTip, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = spaceTip.isOpenSpace;
            }
            if ((i & 2) != 0) {
                z2 = spaceTip.showRebootTip;
            }
            return spaceTip.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsOpenSpace() {
            return this.isOpenSpace;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShowRebootTip() {
            return this.showRebootTip;
        }

        @NotNull
        public final SpaceTip copy(boolean isOpenSpace, boolean showRebootTip) {
            return new SpaceTip(isOpenSpace, showRebootTip);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpaceTip)) {
                return false;
            }
            SpaceTip spaceTip = (SpaceTip) other;
            return this.isOpenSpace == spaceTip.isOpenSpace && this.showRebootTip == spaceTip.showRebootTip;
        }

        public final boolean getShowRebootTip() {
            return this.showRebootTip;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isOpenSpace) * 31) + Boolean.hashCode(this.showRebootTip);
        }

        public final boolean isOpenSpace() {
            return this.isOpenSpace;
        }

        @NotNull
        public String toString() {
            return "SpaceTip(isOpenSpace=" + this.isOpenSpace + ", showRebootTip=" + this.showRebootTip + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent$ZoomTo;", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "zoom", "", "(F)V", "getZoom", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ZoomTo extends ServiceEvent {
        private final float zoom;

        public ZoomTo(float f) {
            super(null);
            this.zoom = f;
        }

        public static /* synthetic */ ZoomTo copy$default(ZoomTo zoomTo, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = zoomTo.zoom;
            }
            return zoomTo.copy(f);
        }

        /* renamed from: component1, reason: from getter */
        public final float getZoom() {
            return this.zoom;
        }

        @NotNull
        public final ZoomTo copy(float zoom) {
            return new ZoomTo(zoom);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ZoomTo) && Float.compare(this.zoom, ((ZoomTo) other).zoom) == 0;
        }

        public final float getZoom() {
            return this.zoom;
        }

        public int hashCode() {
            return Float.hashCode(this.zoom);
        }

        @NotNull
        public String toString() {
            return "ZoomTo(zoom=" + this.zoom + ")";
        }
    }

    public /* synthetic */ ServiceEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ServiceEvent() {
    }
}
