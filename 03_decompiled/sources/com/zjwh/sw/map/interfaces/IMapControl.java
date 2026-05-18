package com.zjwh.sw.map.interfaces;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IMapControl {
    Object addMarker(Object obj) throws TypeErrorException;

    void addMarkers(List<?> list) throws TypeErrorException;

    void changeMapTouch(boolean z);

    void clearMarker();

    void mergeSnapshot(Bitmap bitmap);

    void onCreate(int i, Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void resetMyLocation(double d, double d2, float f);

    void setMapCenter(List<SWLatLng> list);

    void setMapClickListener(IMapClickListener iMapClickListener);

    void setMapSnapshotCallback(IMapSnapshotCallback iMapSnapshotCallback);

    void setMyLocation(double d, double d2, float f);

    void setPopViewCallback(IPopViewCallback iPopViewCallback);

    void showMapPop(Object obj);

    void zoomTo(float f);
}
