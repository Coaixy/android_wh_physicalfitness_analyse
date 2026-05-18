package com.amap.api.col.p0003nsl;

import com.autonavi.amap.mapcore.DPoint;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dh {

    /* renamed from: a, reason: collision with root package name */
    public final double f2536a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;

    public dh(double d, double d2, double d3, double d4) {
        this.f2536a = d;
        this.b = d3;
        this.c = d2;
        this.d = d4;
        this.e = (d + d2) / 2.0d;
        this.f = (d3 + d4) / 2.0d;
    }

    public final boolean a(double d, double d2) {
        return this.f2536a <= d && d <= this.c && this.b <= d2 && d2 <= this.d;
    }

    public final boolean b(dh dhVar) {
        return dhVar.f2536a >= this.f2536a && dhVar.c <= this.c && dhVar.b >= this.b && dhVar.d <= this.d;
    }

    public final boolean a(DPoint dPoint) {
        return a(dPoint.x, dPoint.y);
    }

    private boolean a(double d, double d2, double d3, double d4) {
        return d < this.c && this.f2536a < d2 && d3 < this.d && this.b < d4;
    }

    public final boolean a(dh dhVar) {
        return a(dhVar.f2536a, dhVar.c, dhVar.b, dhVar.d);
    }
}
