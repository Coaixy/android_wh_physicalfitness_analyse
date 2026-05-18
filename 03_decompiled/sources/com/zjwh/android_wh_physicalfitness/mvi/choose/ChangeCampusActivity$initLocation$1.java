package com.zjwh.android_wh_physicalfitness.mvi.choose;

import com.hihonor.adsdk.base.g.j.e.a;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.ILocationCallBack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J°\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0005H\u0016¨\u0006#"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/ChangeCampusActivity$initLocation$1", "Lcom/zjwh/sw/map/interfaces/listener/ILocationCallBack;", "handleRunData", "", a.Q0, "", "gLat", "", "gLng", "getTime", "", "locType", "radius", "", "isGPSLocation", "", "bdAltitude", "bdDirection", "bdGpsStatus", "bdSpeed", "bLat", "bLng", "userIndoorState", "provider", "mockGpsStrategy", "realAddress", "locationId", "coorType", "mockGpsProbability", "disToRealLocation", "locDataChanged", "latLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", "satelliteChanged", "satelliteNum", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChangeCampusActivity$initLocation$1 implements ILocationCallBack {
    final /* synthetic */ ChangeCampusActivity this$0;

    public ChangeCampusActivity$initLocation$1(ChangeCampusActivity changeCampusActivity) {
        this.this$0 = changeCampusActivity;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void handleRunData(int count, double gLat, double gLng, @NotNull String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, @NotNull String provider, int mockGpsStrategy, @NotNull String realAddress, @NotNull String locationId, @NotNull String coorType, int mockGpsProbability, double disToRealLocation) {
        Intrinsics.checkNotNullParameter(getTime, "getTime");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(realAddress, "realAddress");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(coorType, "coorType");
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void locDataChanged(@NotNull SWLatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        this.this$0.getData(latLng.getGLat(), latLng.getGLon());
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void satelliteChanged(int satelliteNum) {
    }
}
