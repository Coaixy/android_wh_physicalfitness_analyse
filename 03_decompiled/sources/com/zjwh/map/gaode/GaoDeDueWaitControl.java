package com.zjwh.map.gaode;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IDueWaitControl;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeDueWaitControl extends GaoDeBaseControl implements IDueWaitControl {
    private BitmapDescriptor bdEnd;
    private final List<BitmapDescriptor> mBitmapDescriptors;
    private List<Marker> mMarkers;

    public GaoDeDueWaitControl(MapView mapView) {
        super(mapView);
        this.bdEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_end);
        this.mBitmapDescriptors = new ArrayList();
        this.mMarkers = new ArrayList();
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void addUserIconMarker(Bitmap bitmap, double d, double d2) throws TypeErrorException {
        if (this.mMapControl != null) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            SWLatLng initLatLng = GaoDeUtils.initLatLng(-1.0d, -1.0d, d, d2, view.getContext());
            BitmapDescriptor fromBitmap = BitmapDescriptorFactory.fromBitmap(bitmap);
            this.mBitmapDescriptors.add(fromBitmap);
            MarkerOptions zIndex = new MarkerOptions().position(new LatLng(initLatLng.getGLat(), initLatLng.getGLon())).zIndex(9.0f);
            zIndex.icon(fromBitmap);
            this.mMarkers.add((Marker) this.mMapControl.addMarker(zIndex));
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void onCreate(Bundle bundle) {
        super.onCreate(0, bundle);
    }

    @Override // com.zjwh.map.gaode.GaoDeBaseControl, com.zjwh.sw.map.interfaces.ICheatMapControl
    public void onDestroy() {
        super.onDestroy();
        resetMapIcon();
        List<Marker> list = this.mMarkers;
        if (list != null) {
            list.clear();
            this.mMarkers = null;
        }
        BitmapDescriptor bitmapDescriptor = this.bdEnd;
        if (bitmapDescriptor != null) {
            bitmapDescriptor.recycle();
            this.bdEnd = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void resetMapIcon() {
        if (this.mBitmapDescriptors.size() > 0) {
            Iterator<BitmapDescriptor> it = this.mBitmapDescriptors.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
        }
        this.mBitmapDescriptors.clear();
        if (this.mMarkers.size() > 0) {
            Iterator<Marker> it2 = this.mMarkers.iterator();
            while (it2.hasNext()) {
                it2.next().remove();
            }
        }
        this.mMarkers.clear();
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void resetMyLocation(double d, double d2) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.resetMyLocation(d, d2, 17.0f);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void setEndPoint(double d, double d2, String str) throws TypeErrorException {
        if (this.mMapControl != null) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            SWLatLng initLatLng = GaoDeUtils.initLatLng(-1.0d, -1.0d, d, d2, view.getContext());
            ((Marker) this.mMapControl.addMarker(new MarkerOptions().position(new LatLng(initLatLng.getGLat(), initLatLng.getGLon())).icon(this.bdEnd).zIndex(5.0f))).setTitle(str);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void setMapCenter(List<SWLatLng> list) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setMapCenter(list);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IDueWaitControl
    public void setPopViewCallback(IPopViewCallback iPopViewCallback) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.setPopViewCallback(iPopViewCallback);
        }
    }

    public GaoDeDueWaitControl(MapView mapView, String str) {
        super(mapView);
        BitmapDescriptor fromPath;
        this.bdEnd = BitmapDescriptorFactory.fromResource(R.drawable.img_point_end);
        this.mBitmapDescriptors = new ArrayList();
        this.mMarkers = new ArrayList();
        if (str == null || (fromPath = BitmapDescriptorFactory.fromPath(str)) == null) {
            return;
        }
        this.bdEnd = fromPath;
    }
}
