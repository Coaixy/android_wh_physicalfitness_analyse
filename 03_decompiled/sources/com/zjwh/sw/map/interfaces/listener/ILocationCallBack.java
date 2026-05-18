package com.zjwh.sw.map.interfaces.listener;

import com.zjwh.sw.map.entity.SWLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ILocationCallBack {
    void handleRunData(int i, double d, double d2, String str, int i2, float f, boolean z, double d3, float f2, int i3, float f3, double d4, double d5, int i4, String str2, int i5, String str3, String str4, String str5, int i6, double d6);

    void locDataChanged(SWLatLng sWLatLng);

    void satelliteChanged(int i);
}
