package com.zjwh.sw.map.interfaces;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IDueWaitControl {
    void addUserIconMarker(Bitmap bitmap, double d, double d2) throws TypeErrorException;

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void resetMapIcon();

    void resetMyLocation(double d, double d2);

    void setEndPoint(double d, double d2, String str) throws TypeErrorException;

    void setMapCenter(List<SWLatLng> list);

    void setPopViewCallback(IPopViewCallback iPopViewCallback);
}
