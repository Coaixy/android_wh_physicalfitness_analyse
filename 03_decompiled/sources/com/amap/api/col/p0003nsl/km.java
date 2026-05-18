package com.amap.api.col.p0003nsl;

import com.hihonor.adsdk.base.g.j.e.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class km {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f2826a = false;

    public static synchronized void a() {
        synchronized (km.class) {
            if (!f2826a) {
                kn.a().a("regeo", new kp("/geocode/regeo"));
                kn.a().a("placeAround", new kp("/place/around"));
                kn.a().a("placeText", new ko("/place/text"));
                kn.a().a(a.H0, new ko("/geocode/geo"));
                f2826a = true;
            }
        }
    }
}
