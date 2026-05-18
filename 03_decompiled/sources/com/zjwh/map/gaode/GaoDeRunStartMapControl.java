package com.zjwh.map.gaode;

import android.os.Bundle;
import android.view.View;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.IRunStartControl;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunStartMapControl extends GaoDeRunPointControl implements IRunStartControl.IMapControl {
    private List<Marker> mMarkers;

    public GaoDeRunStartMapControl(MapView mapView) {
        super(mapView);
        this.mMarkers = new ArrayList();
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.IMapControl
    public void addGeoFences(List<List<SWLatLng>> list) {
        if (list == null) {
            return;
        }
        Iterator<List<SWLatLng>> it = list.iterator();
        while (it.hasNext()) {
            addGeoFence(it.next());
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.IMapControl
    public void onCreate(Bundle bundle) {
        super.onCreate(4, bundle);
    }

    @Override // com.zjwh.map.gaode.GaoDeRunPointControl, com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        List<Marker> list = this.mMarkers;
        if (list != null) {
            list.clear();
            this.mMarkers = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.IMapControl
    public void setFivePoint(List<SWFixedPoint> list, SWLatLng sWLatLng, int i) throws TypeErrorException {
        BitmapDescriptor bitmapDescriptor;
        BitmapDescriptor bitmapDescriptor2;
        if (list == null) {
            return;
        }
        Iterator<Marker> it = this.mMarkers.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        this.mMarkers.clear();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (SWFixedPoint sWFixedPoint : list) {
            double gLat = sWFixedPoint.getGLat();
            double gLon = sWFixedPoint.getGLon();
            double bLat = sWFixedPoint.getBLat();
            double bLon = sWFixedPoint.getBLon();
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            SWLatLng initLatLng = GaoDeUtils.initLatLng(gLat, gLon, bLat, bLon, view.getContext());
            arrayList.add(initLatLng);
            LatLng latLng = new LatLng(initLatLng.getGLat(), initLatLng.getGLon());
            MarkerOptions zIndex = new MarkerOptions().position(latLng).zIndex(9.0f);
            String pointName = sWFixedPoint.getPointName() != null ? sWFixedPoint.getPointName() : "点位未命名";
            int i3 = 2;
            if (i != 2) {
                if (i == 3) {
                    if (sWFixedPoint.getPosition() == 999) {
                        break;
                    }
                    if (sWFixedPoint.isPassed()) {
                        bitmapDescriptor2 = this.bdNormalPass;
                        i2++;
                    } else {
                        bitmapDescriptor2 = sWFixedPoint.getPosition() == i2 ? this.bdPosition[i2] : this.bdPositionLock[sWFixedPoint.getPosition()];
                    }
                    i3 = sWFixedPoint.getPosition() + 1;
                } else if (i == 4) {
                    bitmapDescriptor2 = this.bdEnd;
                } else if (sWFixedPoint.getIsFixed() == 1) {
                    bitmapDescriptor2 = sWFixedPoint.isPassed() ? this.bdAssignPass : this.bdAssign;
                    i3 = 1;
                } else {
                    bitmapDescriptor = sWFixedPoint.isPassed() ? this.bdNormalPass : this.bdNormal;
                    BitmapDescriptor bitmapDescriptor3 = bitmapDescriptor;
                    i3 = 3;
                    bitmapDescriptor2 = bitmapDescriptor3;
                }
            } else if (sWFixedPoint.getIsFixed() == 1) {
                bitmapDescriptor2 = this.bdEnd;
            } else {
                bitmapDescriptor = sWFixedPoint.isPassed() ? this.bdNormalPass : this.bdNormal;
                BitmapDescriptor bitmapDescriptor32 = bitmapDescriptor;
                i3 = 3;
                bitmapDescriptor2 = bitmapDescriptor32;
            }
            if (bitmapDescriptor2 != null) {
                zIndex.icon(bitmapDescriptor2);
                if (i == 4) {
                    this.mMapControl.addMarker(new CircleOptions().center(latLng).radius(25.0d).fillColor(422823106).strokeColor(-13384510).strokeWidth(1.0f));
                }
                Marker marker = (Marker) this.mMapControl.addMarker(zIndex);
                marker.setPeriod(i3);
                marker.setTitle(pointName);
                this.mMarkers.add(marker);
                if (sWFixedPoint.getPosition() == 0 || i3 == 1) {
                    this.mMapControl.showMapPop(marker);
                }
            }
        }
        if (sWLatLng != null) {
            arrayList.add(sWLatLng);
        }
        this.mMapControl.setMapCenter(arrayList);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.IMapControl
    public void setMyLocation(double d, double d2, float f) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMyLocation(d, d2, f);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunStartControl.IMapControl
    public void setPopViewCallback(IPopViewCallback iPopViewCallback) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setPopViewCallback(iPopViewCallback);
        }
    }

    public GaoDeRunStartMapControl(MapView mapView, Map<String, String> map) {
        super(mapView);
        this.mMarkers = new ArrayList();
        if (map != null) {
            changeRunPointRes(map);
        }
    }
}
