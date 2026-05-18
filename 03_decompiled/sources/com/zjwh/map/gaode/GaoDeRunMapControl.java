package com.zjwh.map.gaode;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.IRunMapControl;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunMapControl extends GaoDeRunPointControl implements IRunMapControl {
    private List<BitmapDescriptor> mBitmapDescriptors;
    private List<Marker> mMarkerPersons;
    private List<Marker> mMarkers;

    public GaoDeRunMapControl(MapView mapView) {
        super(mapView);
        this.mMarkers = new ArrayList();
        this.mBitmapDescriptors = new ArrayList();
        this.mMarkerPersons = new ArrayList();
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void changeMapTouch(boolean z) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.changeMapTouch(z);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public double getDistance(double d, double d2, double d3, double d4) {
        return GaoDeUtils.getDistance(d, d2, d3, d4);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void onCreate(Bundle bundle) {
        super.onCreate(2, bundle);
    }

    @Override // com.zjwh.map.gaode.GaoDeRunPointControl, com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        super.onDestroy();
        resetMapIcon();
        List<Marker> list = this.mMarkers;
        if (list != null) {
            list.clear();
            this.mMarkers = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void passPoint(int i, boolean z) {
        if (this.mMarkers.size() > i) {
            this.mMarkers.get(i).setIcon(z ? this.bdAssignPass : this.bdNormalPass);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void passPointForSequence(int i, boolean z) {
        int i2;
        if (this.mMapControl == null || this.mMarkers.size() <= i) {
            return;
        }
        this.mMarkers.get(i).setIcon(this.bdNormalPass);
        if (z || this.mMarkers.size() <= (i2 = i + 1)) {
            return;
        }
        Marker marker = this.mMarkers.get(i2);
        marker.setVisible(true);
        marker.setIcon(this.bdPosition[i2]);
        this.mMapControl.showMapPop(marker);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void resetMapIcon() {
        if (this.mBitmapDescriptors.size() > 0) {
            Iterator<BitmapDescriptor> it = this.mBitmapDescriptors.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
        }
        this.mBitmapDescriptors.clear();
        if (this.mMarkerPersons.size() > 0) {
            Iterator<Marker> it2 = this.mMarkerPersons.iterator();
            while (it2.hasNext()) {
                it2.next().remove();
            }
        }
        this.mMarkerPersons.clear();
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void resetMyLocation(double d, double d2) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.resetMyLocation(d, d2, 17.0f);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void setFivePoint(List<SWFixedPoint> list, SWLatLng sWLatLng, int i, boolean z) throws TypeErrorException {
        BitmapDescriptor bitmapDescriptor;
        BitmapDescriptor bitmapDescriptor2;
        int i2;
        if (list == null) {
            return;
        }
        Iterator<Marker> it = this.mMarkers.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        this.mMarkers.clear();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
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
            if (i != 2) {
                if (i == 3) {
                    if (sWFixedPoint.getPosition() == 999) {
                        break;
                    }
                    if (sWFixedPoint.isPassed()) {
                        bitmapDescriptor = this.bdNormalPass;
                        i3++;
                    } else {
                        bitmapDescriptor = sWFixedPoint.getPosition() == i3 ? this.bdPosition[i3] : this.bdPositionLock[sWFixedPoint.getPosition()];
                    }
                    i2 = sWFixedPoint.getPosition() + 1;
                } else if (i == 4) {
                    bitmapDescriptor2 = this.bdEnd;
                    BitmapDescriptor bitmapDescriptor3 = bitmapDescriptor2;
                    i2 = 2;
                    bitmapDescriptor = bitmapDescriptor3;
                } else if (sWFixedPoint.getIsFixed() == 1) {
                    bitmapDescriptor = sWFixedPoint.isPassed() ? this.bdAssignPass : this.bdAssign;
                    i2 = 1;
                } else {
                    bitmapDescriptor = sWFixedPoint.isPassed() ? this.bdNormalPass : this.bdNormal;
                    i2 = 3;
                }
            } else if (sWFixedPoint.getIsFixed() == 1) {
                bitmapDescriptor2 = this.bdEnd;
                BitmapDescriptor bitmapDescriptor32 = bitmapDescriptor2;
                i2 = 2;
                bitmapDescriptor = bitmapDescriptor32;
            } else {
                bitmapDescriptor = sWFixedPoint.isPassed() ? this.bdNormalPass : this.bdNormal;
                i2 = 3;
            }
            if (bitmapDescriptor != null) {
                zIndex.icon(bitmapDescriptor);
                if (i == 4) {
                    this.mMapControl.addMarker(new CircleOptions().center(latLng).radius(25.0d).fillColor(422823106).strokeColor(-13384510).strokeWidth(1.0f));
                }
                Marker marker = (Marker) this.mMapControl.addMarker(zIndex);
                if (i == 3 && sWFixedPoint.getPosition() != 0 && z) {
                    if (sWFixedPoint.isPassed()) {
                        marker.setVisible(true);
                    } else {
                        marker.setVisible(false);
                        marker.setPeriod(i2);
                        marker.setTitle(pointName);
                        this.mMarkers.add(marker);
                        if (sWFixedPoint.getPosition() != 0 || i2 == 1) {
                            this.mMapControl.showMapPop(marker);
                        }
                    }
                }
                marker.setPeriod(i2);
                marker.setTitle(pointName);
                this.mMarkers.add(marker);
                if (sWFixedPoint.getPosition() != 0) {
                }
                this.mMapControl.showMapPop(marker);
            }
        }
        if (sWLatLng != null) {
            arrayList.add(sWLatLng);
        }
        this.mMapControl.setMapCenter(arrayList);
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void setMyLocation(double d, double d2, float f) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMyLocation(d, d2, f);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void setPopViewCallback(IPopViewCallback iPopViewCallback) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setPopViewCallback(iPopViewCallback);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void setUserIconMarker(Bitmap bitmap, SWLatLng sWLatLng) throws TypeErrorException {
        if (this.mMapControl != null) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            GaoDeUtils.initLatLng(sWLatLng, view.getContext());
            BitmapDescriptor fromBitmap = BitmapDescriptorFactory.fromBitmap(bitmap);
            this.mBitmapDescriptors.add(fromBitmap);
            MarkerOptions zIndex = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).zIndex(9.0f);
            zIndex.icon(fromBitmap);
            this.mMarkerPersons.add((Marker) this.mMapControl.addMarker(zIndex));
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IRunMapControl
    public void zoomTo(float f) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.zoomTo(f);
        }
    }

    public GaoDeRunMapControl(MapView mapView, Map<String, String> map) {
        super(mapView);
        this.mMarkers = new ArrayList();
        this.mBitmapDescriptors = new ArrayList();
        this.mMarkerPersons = new ArrayList();
        if (map != null) {
            changeRunPointRes(map);
        }
    }
}
