package com.zjwh.map.gaode;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.amap.api.maps.MapView;
import com.amap.api.maps.TextureMapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.animation.AlphaAnimation;
import com.amap.api.maps.model.animation.AnimationSet;
import com.amap.api.maps.model.animation.ScaleAnimation;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.IRunPointControl;
import com.zjwh.sw.map.interfaces.listener.IDueCreateCallback;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeRunControl extends GaoDeRunPointControl implements IRunStartControl2 {
    private IPopViewCallback iPopViewCallback;
    private IDueCreateCallback mCallback;
    private Marker mLastMarker;
    private List<Marker> mMarkers;
    private int marker1;
    private int marker2;
    private List<Marker> markers;
    private int type;
    private Marker userMarker;
    private Marker userMarker2;
    private Marker userMarker3;

    public GaoDeRunControl(MapView mapView) {
        super(mapView);
        this.mLastMarker = null;
        this.mMarkers = new ArrayList();
        this.markers = new ArrayList();
        this.type = 2;
        this.marker1 = 0;
        this.marker2 = 0;
        this.userMarker = null;
        this.userMarker2 = null;
        this.userMarker3 = null;
    }

    private void setAnim1(Marker marker) {
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
        scaleAnimation.setDuration(1000L);
        scaleAnimation.setRepeatCount(-1);
        alphaAnimation.setRepeatCount(-1);
        animationSet.setDuration(1000L);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(alphaAnimation);
        marker.setAnimation(animationSet);
        marker.startAnimation();
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void addGeoFences(List<List<SWLatLng>> list) {
        Iterator<Polygon> it = this.polygonOptionsList.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        if (list == null) {
            return;
        }
        this.polygonOptionsList.clear();
        Iterator<List<SWLatLng>> it2 = list.iterator();
        while (it2.hasNext()) {
            addGeoFence(it2.next());
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void clearFilePoint() {
        Iterator<Marker> it = this.mMarkers.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        this.mMarkers.clear();
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void clearMarker() {
        if (this.polygonOptionsList.size() > 0) {
            Iterator<Polygon> it = this.polygonOptionsList.iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
        }
        if (this.markers.size() > 0) {
            for (Marker marker : this.markers) {
                marker.setVisible(false);
                marker.hideInfoWindow();
            }
        }
        if (this.mMarkers.size() > 0) {
            for (Marker marker2 : this.mMarkers) {
                marker2.setVisible(false);
                marker2.hideInfoWindow();
            }
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void onCreate(Bundle bundle) {
        super.onCreate(5, bundle);
    }

    @Override // com.zjwh.map.gaode.GaoDeRunPointControl, com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        List<Marker> list = this.mMarkers;
        if (list != null) {
            list.clear();
            this.mMarkers = null;
        }
        BitmapDescriptor bitmapDescriptor = this.bdAssign;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
            this.bdAssign = null;
        }
        BitmapDescriptor bitmapDescriptor2 = this.bdEnd;
        if (bitmapDescriptor2 != null) {
            bitmapDescriptor2.recycle();
            this.bdEnd = null;
        }
        this.mCallback = null;
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void onImageReplace(Map<String, String> map, Integer num) {
        BitmapDescriptor fromPath;
        BitmapDescriptor fromPath2;
        this.type = num.intValue();
        if (map != null) {
            if (num.intValue() != 1) {
                if (num.intValue() == 2) {
                    changeRunPointRes(map);
                    return;
                }
                return;
            }
            if (map.containsKey(IRunPointControl.POINT_MUST_NORMAL) && (fromPath2 = BitmapDescriptorFactory.fromPath(map.get(IRunPointControl.POINT_MUST_NORMAL))) != null) {
                this.bdAssign = fromPath2;
            }
            if (!map.containsKey(IRunPointControl.POINT_END) || (fromPath = BitmapDescriptorFactory.fromPath(map.get(IRunPointControl.POINT_END))) == null) {
                return;
            }
            this.bdEnd = fromPath;
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void onMarkerClick(Object obj) {
        if (obj instanceof Marker) {
            int i = 0;
            if (this.type == 2) {
                while (i < this.mMarkers.size()) {
                    if (this.mMarkers.get(i).equals(obj)) {
                        this.marker1 = i;
                        IDueCreateCallback iDueCreateCallback = this.mCallback;
                        if (iDueCreateCallback != null) {
                            iDueCreateCallback.changeDesc(r1.getPeriod() - 1, ((Marker) obj).getTitle());
                        }
                    }
                    i++;
                }
                return;
            }
            while (i < this.markers.size()) {
                Marker marker = this.markers.get(i);
                if (marker.equals(obj)) {
                    this.marker2 = i;
                    Marker marker2 = this.mLastMarker;
                    if (marker2 != null) {
                        marker2.setIcon(this.bdAssign);
                    }
                    this.mLastMarker = marker;
                    IDueCreateCallback iDueCreateCallback2 = this.mCallback;
                    if (iDueCreateCallback2 != null) {
                        iDueCreateCallback2.changeDesc(r1.getPeriod() - 1, ((Marker) obj).getTitle());
                    }
                }
                i++;
            }
            ((Marker) obj).setIcon(this.bdEnd);
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void resetMyLocation(double d, double d2) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.resetMyLocation(d, d2, 17.0f);
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setCallback(IDueCreateCallback iDueCreateCallback) {
        this.mCallback = iDueCreateCallback;
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setEndPoints(List<SWFixedPoint> list, SWLatLng sWLatLng) throws TypeErrorException {
        if (list == null) {
            return;
        }
        if (this.mMarkers.size() > 0) {
            for (Marker marker : this.mMarkers) {
                marker.setVisible(false);
                marker.hideInfoWindow();
            }
        }
        if (this.markers.size() > 0) {
            for (Marker marker2 : this.markers) {
                marker2.setVisible(true);
                marker2.hideInfoWindow();
            }
            this.markers.get(this.marker2).setVisible(true);
            this.markers.get(this.marker2).showInfoWindow();
            this.mMapControl.showMapPop(this.markers.get(this.marker2));
            return;
        }
        ArrayList arrayList = new ArrayList();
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
            MarkerOptions zIndex = new MarkerOptions().position(new LatLng(initLatLng.getGLat(), initLatLng.getGLon())).zIndex(5.0f);
            zIndex.icon(this.bdAssign);
            Marker marker3 = (Marker) this.mMapControl.addMarker(zIndex);
            marker3.setPeriod(sWFixedPoint.getId() + 1);
            marker3.setTitle(sWFixedPoint.getDescription());
            this.markers.add(marker3);
            arrayList.add(initLatLng);
        }
        this.mMapControl.setMapCenter(arrayList);
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setFivePoint(List<SWFixedPoint> list, SWLatLng sWLatLng, int i) throws TypeErrorException {
        BitmapDescriptor bitmapDescriptor;
        BitmapDescriptor bitmapDescriptor2;
        if (list == null) {
            return;
        }
        if (this.markers.size() > 0) {
            for (Marker marker : this.markers) {
                marker.setVisible(false);
                marker.hideInfoWindow();
            }
        }
        if (this.mMarkers.size() > 0) {
            for (Marker marker2 : this.mMarkers) {
                marker2.setVisible(true);
                marker2.hideInfoWindow();
            }
            this.mMarkers.get(this.marker1).setVisible(true);
            this.mMarkers.get(this.marker1).showInfoWindow();
            this.mMapControl.showMapPop(this.mMarkers.get(this.marker1));
            return;
        }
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
                } else if (i == 55) {
                    int id = sWFixedPoint.getId() + 1;
                    bitmapDescriptor2 = this.bdAssign;
                    pointName = sWFixedPoint.getDescription();
                    i3 = id;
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
                Marker marker3 = (Marker) this.mMapControl.addMarker(zIndex);
                marker3.setPeriod(i3);
                marker3.setTitle(pointName);
                this.mMarkers.add(marker3);
                if (sWFixedPoint.getPosition() == 0 || i3 == 1) {
                    this.mMapControl.showMapPop(marker3);
                    this.marker1 = 0;
                }
            }
        }
        if (sWLatLng != null) {
            arrayList.add(sWLatLng);
        }
        this.mMapControl.setMapCenter(arrayList);
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setMapClickListener(IMapClickListener iMapClickListener) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMapClickListener(iMapClickListener);
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setMarViewCallback(IPopViewCallback iPopViewCallback) {
        this.iPopViewCallback = iPopViewCallback;
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setMyLocation(double d, double d2, float f) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMyLocation(d, d2, f);
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setPopViewCallback(IPopViewCallback iPopViewCallback) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setPopViewCallback(iPopViewCallback);
        }
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    @Deprecated
    public void setUserIconMarker(Bitmap bitmap, SWLatLng sWLatLng) throws TypeErrorException {
        View view = this.mMapView;
        if (view == null) {
            view = this.mTextureMapView;
        }
        GaoDeUtils.initLatLng(sWLatLng, view.getContext());
        BitmapDescriptor fromBitmap = BitmapDescriptorFactory.fromBitmap(bitmap);
        MarkerOptions zIndex = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).anchor(0.5f, 0.5f).zIndex(9.0f);
        zIndex.icon(fromBitmap);
        ((Marker) this.mMapControl.addMarker(zIndex)).setClickable(false);
    }

    @Override // com.zjwh.map.gaode.IRunStartControl2
    public void setUserIconMarker(BitmapDescriptor bitmapDescriptor, BitmapDescriptor bitmapDescriptor2, BitmapDescriptor bitmapDescriptor3, SWLatLng sWLatLng) throws TypeErrorException {
        View view = this.mMapView;
        if (view == null) {
            view = this.mTextureMapView;
        }
        GaoDeUtils.initLatLng(sWLatLng, view.getContext());
        Marker marker = this.userMarker;
        if (marker != null) {
            marker.destroy();
        }
        Marker marker2 = this.userMarker2;
        if (marker2 != null) {
            marker2.destroy();
        }
        Marker marker3 = this.userMarker3;
        if (marker3 != null) {
            marker3.destroy();
        }
        MarkerOptions zIndex = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).anchor(0.5f, 0.5f).zIndex(9.0f);
        zIndex.icon(bitmapDescriptor2);
        Marker marker4 = (Marker) this.mMapControl.addMarker(zIndex);
        this.userMarker = marker4;
        marker4.setClickable(false);
        setAnim1(this.userMarker);
        MarkerOptions zIndex2 = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).anchor(0.5f, 0.5f).zIndex(9.0f);
        zIndex2.icon(bitmapDescriptor3);
        Marker marker5 = (Marker) this.mMapControl.addMarker(zIndex2);
        this.userMarker2 = marker5;
        marker5.setClickable(false);
        setAnim1(this.userMarker2);
        MarkerOptions zIndex3 = new MarkerOptions().position(new LatLng(sWLatLng.getGLat(), sWLatLng.getGLon())).anchor(0.5f, 0.5f).zIndex(9.0f);
        zIndex3.icon(bitmapDescriptor);
        Marker marker6 = (Marker) this.mMapControl.addMarker(zIndex3);
        this.userMarker3 = marker6;
        marker6.setClickable(false);
    }

    public GaoDeRunControl(TextureMapView textureMapView) {
        super(textureMapView);
        this.mLastMarker = null;
        this.mMarkers = new ArrayList();
        this.markers = new ArrayList();
        this.type = 2;
        this.marker1 = 0;
        this.marker2 = 0;
        this.userMarker = null;
        this.userMarker2 = null;
        this.userMarker3 = null;
    }

    public GaoDeRunControl(MapView mapView, Map<String, String> map, Integer num) {
        super(mapView);
        BitmapDescriptor fromPath;
        BitmapDescriptor fromPath2;
        this.mLastMarker = null;
        this.mMarkers = new ArrayList();
        this.markers = new ArrayList();
        this.type = 2;
        this.marker1 = 0;
        this.marker2 = 0;
        this.userMarker = null;
        this.userMarker2 = null;
        this.userMarker3 = null;
        if (map != null) {
            if (num.intValue() == 1) {
                if (map.containsKey(IRunPointControl.POINT_MUST_NORMAL) && (fromPath2 = BitmapDescriptorFactory.fromPath(map.get(IRunPointControl.POINT_MUST_NORMAL))) != null) {
                    this.bdAssign = fromPath2;
                }
                if (!map.containsKey(IRunPointControl.POINT_END) || (fromPath = BitmapDescriptorFactory.fromPath(map.get(IRunPointControl.POINT_END))) == null) {
                    return;
                }
                this.bdEnd = fromPath;
                return;
            }
            if (num.intValue() == 2) {
                changeRunPointRes(map);
            }
        }
    }
}
