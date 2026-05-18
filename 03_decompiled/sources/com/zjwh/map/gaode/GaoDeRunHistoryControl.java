package com.zjwh.map.gaode;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunHistoryControl extends GaoDeRunPointControl implements IRunHistoryControlKt {
    public GaoDeRunHistoryControl(MapView mapView) {
        super(mapView);
    }

    @Override // com.zjwh.map.gaode.IRunHistoryControlKt
    public void clearLine() {
        for (int i = 0; i < this.polygons.size(); i++) {
            this.polygons.get(i).remove();
        }
        this.polygons.clear();
        this.mStartLatLng = null;
    }

    @Override // com.zjwh.sw.map.interfaces.IRunHistoryControl
    public void mergeSnapshot(Bitmap bitmap) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.mergeSnapshot(bitmap);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunHistoryControl
    public void onCreate(Bundle bundle) {
        super.onCreate(0, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0129 A[SYNTHETIC] */
    @Override // com.zjwh.sw.map.interfaces.IRunHistoryControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setFivePoint(java.util.List<com.zjwh.sw.map.entity.SWFixedPoint> r18, int r19, int r20) throws com.zjwh.sw.map.TypeErrorException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.map.gaode.GaoDeRunHistoryControl.setFivePoint(java.util.List, int, int):void");
    }

    @Override // com.zjwh.sw.map.interfaces.IRunHistoryControl
    public void setMapCenter(List<SWLatLng> list) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMapCenter(list);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunHistoryControl
    public void setMapSnapshotCallback(IMapSnapshotCallback iMapSnapshotCallback) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMapSnapshotCallback(iMapSnapshotCallback);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunHistoryControl
    public void setUserIconMarker(Bitmap bitmap, SWLatLng sWLatLng) throws TypeErrorException {
        View view = this.mMapView;
        if (view == null) {
            view = this.mTextureMapView;
        }
        GaoDeUtils.initLatLng(sWLatLng, view.getContext());
        BitmapDescriptor fromBitmap = BitmapDescriptorFactory.fromBitmap(bitmap);
        MarkerOptions zIndex = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).zIndex(9.0f);
        zIndex.icon(fromBitmap);
        this.mMapControl.addMarker(zIndex);
    }

    public GaoDeRunHistoryControl(MapView mapView, Map<String, String> map) {
        super(mapView);
        if (map != null) {
            changeRunPointRes(map);
        }
    }
}
