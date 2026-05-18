package com.zjwh.sw.map.interfaces;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IRunMapControl extends IRunPointControl {
    void changeMapTouch(boolean z);

    double getDistance(double d, double d2, double d3, double d4);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void passPoint(int i, boolean z);

    void passPointForSequence(int i, boolean z);

    void resetMapIcon();

    void resetMyLocation(double d, double d2);

    void setFivePoint(List<SWFixedPoint> list, SWLatLng sWLatLng, int i, boolean z) throws TypeErrorException;

    void setMyLocation(double d, double d2, float f);

    void setPopViewCallback(IPopViewCallback iPopViewCallback);

    void setUserIconMarker(Bitmap bitmap, SWLatLng sWLatLng) throws TypeErrorException;

    void zoomTo(float f);
}
