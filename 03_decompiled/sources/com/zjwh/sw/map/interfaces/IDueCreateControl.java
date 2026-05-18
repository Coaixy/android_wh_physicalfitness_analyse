package com.zjwh.sw.map.interfaces;

import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.interfaces.listener.IDueCreateCallback;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface IDueCreateControl {
    void onCreate(Bundle bundle);

    void onDestroy();

    void onMarkerClick(Object obj);

    void onPause();

    void onResume();

    void setCallback(IDueCreateCallback iDueCreateCallback);

    void setEndPoints(List<SWFixedPoint> list) throws TypeErrorException;

    void setMapClickListener(IMapClickListener iMapClickListener);

    void setPopViewCallback(IPopViewCallback iPopViewCallback);
}
