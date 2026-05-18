package com.amap.apis.utils.core.api;

import com.amap.api.col.p0003nsl.mj;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapUtilCoreApi {

    /* renamed from: a, reason: collision with root package name */
    private static NetProxy f3446a = null;
    private static boolean b = true;

    public static boolean getCollectIPEnable() {
        return b;
    }

    public static NetProxy getNetProxy() {
        return f3446a;
    }

    public static void setCollectIPEnable(boolean z) {
        b = z;
    }

    public static void setCollectInfoEnable(boolean z) {
        mj.a(z);
    }

    public static void setNetProxy(NetProxy netProxy) {
        f3446a = netProxy;
    }
}
