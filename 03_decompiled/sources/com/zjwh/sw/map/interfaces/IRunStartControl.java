package com.zjwh.sw.map.interfaces;

import android.content.Context;
import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class IRunStartControl {

    public interface ILocationControl {
        void initLocation(Context context);

        boolean isInFences(ArrayList<ArrayList<SWLatLng>> arrayList, double d, double d2);

        void onDestroy();

        void startLocation();

        void stopLocation();
    }

    public interface IMapControl {
        void addGeoFences(List<List<SWLatLng>> list);

        void onCreate(Bundle bundle);

        void onDestroy();

        void onPause();

        void onResume();

        void onSaveInstanceState(Bundle bundle);

        void setFivePoint(List<SWFixedPoint> list, SWLatLng sWLatLng, int i) throws TypeErrorException;

        void setMyLocation(double d, double d2, float f);

        void setPopViewCallback(IPopViewCallback iPopViewCallback);
    }
}
