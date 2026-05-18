package com.autonavi.amap.navicore;

import com.amap.api.col.p0003nsl.gn;
import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviLogger {
    public static void addErrorLog(String str) {
        gn.b(str);
    }

    public static void addInfoLog(String str) {
        gn.a(str);
    }

    @JBindingExclude
    public static native String getTreadId();

    @JBindingExclude
    public static native void nativeInit();
}
