package com.zjwh.sw.map.interfaces;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IRunHistoryControl extends IRunPointControl {
    void mergeSnapshot(Bitmap bitmap);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void setFivePoint(List<SWFixedPoint> list, int i, int i2) throws TypeErrorException;

    void setMapCenter(List<SWLatLng> list);

    void setMapSnapshotCallback(IMapSnapshotCallback iMapSnapshotCallback);

    void setUserIconMarker(Bitmap bitmap, SWLatLng sWLatLng) throws TypeErrorException;
}
