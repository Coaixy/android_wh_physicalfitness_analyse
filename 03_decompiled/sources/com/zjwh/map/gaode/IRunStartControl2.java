package com.zjwh.map.gaode;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.amap.api.maps.model.BitmapDescriptor;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IDueCreateCallback;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IRunStartControl2 {
    void addGeoFences(List<List<SWLatLng>> list);

    void clearFilePoint();

    void clearMarker();

    void onCreate(Bundle bundle);

    void onDestroy();

    void onImageReplace(Map<String, String> map, Integer num);

    void onMarkerClick(Object obj);

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void resetMyLocation(double d, double d2);

    void setCallback(IDueCreateCallback iDueCreateCallback);

    void setEndPoints(List<SWFixedPoint> list, SWLatLng sWLatLng) throws TypeErrorException;

    void setFivePoint(List<SWFixedPoint> list, SWLatLng sWLatLng, int i) throws TypeErrorException;

    void setMapClickListener(IMapClickListener iMapClickListener);

    void setMarViewCallback(IPopViewCallback iPopViewCallback);

    void setMyLocation(double d, double d2, float f);

    void setPopViewCallback(IPopViewCallback iPopViewCallback);

    void setUserIconMarker(Bitmap bitmap, SWLatLng sWLatLng) throws TypeErrorException;

    void setUserIconMarker(BitmapDescriptor bitmapDescriptor, BitmapDescriptor bitmapDescriptor2, BitmapDescriptor bitmapDescriptor3, SWLatLng sWLatLng) throws TypeErrorException;
}
