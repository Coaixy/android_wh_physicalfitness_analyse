package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.navi.model.AMapNaviLocation;
import com.amap.api.navi.model.NaviLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gt {

    /* renamed from: a, reason: collision with root package name */
    private static int f2682a;
    private static volatile AMapNaviLocation b;
    private static volatile double c;

    public static void a(double d) {
        c = d;
    }

    public static int b() {
        return f2682a;
    }

    public static double a() {
        return c;
    }

    private static NaviLatLng b(Context context) {
        try {
            gu guVar = new gu(context);
            AMapLocation d = guVar.d();
            guVar.c();
            if (d == null || d.getLatitude() <= 0.0d || d.getLongitude() <= 0.0d) {
                return null;
            }
            return new NaviLatLng(d.getLatitude(), d.getLongitude());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static void a(int i) {
        f2682a = i;
    }

    public static NaviLatLng a(Context context) {
        if (b != null && b.getCoord().getLatitude() >= 1.0d && b.getCoord().getLongitude() >= 1.0d) {
            return new NaviLatLng(b.getCoord().getLatitude(), b.getCoord().getLongitude());
        }
        return b(context);
    }

    public static void a(AMapNaviLocation aMapNaviLocation) {
        b = aMapNaviLocation;
    }
}
