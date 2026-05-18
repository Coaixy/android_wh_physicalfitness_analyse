package com.zjwh.map.gaode;

import android.os.Bundle;
import android.view.View;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IDueCreateControl;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.IRunPointControl;
import com.zjwh.sw.map.interfaces.listener.IDueCreateCallback;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeDueCreateControl extends GaoDeBaseControl implements IDueCreateControl {
    private BitmapDescriptor bdAssign;
    private BitmapDescriptor bdEnd;
    private IDueCreateCallback mCallback;
    private Marker mLastMarker;
    private List<Marker> mMarkers;

    public GaoDeDueCreateControl(MapView mapView) {
        super(mapView);
        this.bdAssign = BitmapDescriptorFactory.fromResource(R.drawable.img_point_must_normal);
        this.bdEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_end);
        this.mLastMarker = null;
        this.mMarkers = new ArrayList();
    }

    @Override // com.zjwh.sw.map.interfaces.IDueCreateControl
    public void onCreate(Bundle bundle) {
        super.onCreate(3, bundle);
    }

    @Override // com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        super.onDestroy();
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

    @Override // com.zjwh.sw.map.interfaces.IDueCreateControl
    public void onMarkerClick(Object obj) {
        if (obj instanceof Marker) {
            for (int i = 0; i < this.mMarkers.size(); i++) {
                Marker marker = this.mMarkers.get(i);
                if (marker.equals(obj)) {
                    Marker marker2 = this.mLastMarker;
                    if (marker2 != null) {
                        marker2.setIcon(this.bdAssign);
                    }
                    this.mLastMarker = marker;
                    IDueCreateCallback iDueCreateCallback = this.mCallback;
                    if (iDueCreateCallback != null) {
                        iDueCreateCallback.changeDesc(r2.getPeriod() - 1, ((Marker) obj).getTitle());
                    }
                }
            }
            ((Marker) obj).setIcon(this.bdEnd);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueCreateControl
    public void setCallback(IDueCreateCallback iDueCreateCallback) {
        this.mCallback = iDueCreateCallback;
    }

    @Override // com.zjwh.sw.map.interfaces.IDueCreateControl
    public void setEndPoints(List<SWFixedPoint> list) throws TypeErrorException {
        if (this.mMapControl == null) {
            return;
        }
        this.mMarkers.clear();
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
            Marker marker = (Marker) this.mMapControl.addMarker(zIndex);
            marker.setPeriod(sWFixedPoint.getId() + 1);
            marker.setTitle(sWFixedPoint.getDescription());
            this.mMarkers.add(marker);
            arrayList.add(initLatLng);
        }
        this.mMapControl.setMapCenter(arrayList);
    }

    @Override // com.zjwh.sw.map.interfaces.IDueCreateControl
    public void setMapClickListener(IMapClickListener iMapClickListener) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMapClickListener(iMapClickListener);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueCreateControl
    public void setPopViewCallback(IPopViewCallback iPopViewCallback) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setPopViewCallback(iPopViewCallback);
        }
    }

    public GaoDeDueCreateControl(MapView mapView, Map<String, String> map) {
        super(mapView);
        BitmapDescriptor fromPath;
        BitmapDescriptor fromPath2;
        this.bdAssign = BitmapDescriptorFactory.fromResource(R.drawable.img_point_must_normal);
        this.bdEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_end);
        this.mLastMarker = null;
        this.mMarkers = new ArrayList();
        if (map != null) {
            if (map.containsKey(IRunPointControl.POINT_MUST_NORMAL) && (fromPath2 = BitmapDescriptorFactory.fromPath(map.get(IRunPointControl.POINT_MUST_NORMAL))) != null) {
                this.bdAssign = fromPath2;
            }
            if (!map.containsKey(IRunPointControl.POINT_END) || (fromPath = BitmapDescriptorFactory.fromPath(map.get(IRunPointControl.POINT_END))) == null) {
                return;
            }
            this.bdEnd = fromPath;
        }
    }
}
