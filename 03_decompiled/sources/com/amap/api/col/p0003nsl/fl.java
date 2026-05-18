package com.amap.api.col.p0003nsl;

import com.amap.api.navi.model.search.LatLonPoint;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fl implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private String f2619a;
    private String b;
    private boolean c = false;
    private String d = null;
    private LatLonPoint e;

    public fl(String str) {
        this.f2619a = str;
    }

    public final String a() {
        return this.f2619a;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }

    public final LatLonPoint e() {
        return this.e;
    }

    public final void a(String str) {
        this.b = str;
    }

    public final void a(LatLonPoint latLonPoint) {
        this.e = latLonPoint;
    }
}
