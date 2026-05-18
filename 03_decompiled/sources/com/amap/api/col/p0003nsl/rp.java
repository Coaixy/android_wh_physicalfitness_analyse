package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class rp {

    /* renamed from: a, reason: collision with root package name */
    public String f3128a;
    public long b = 0;
    public long c = 0;
    public double d = 0.0d;
    public double e = 0.0d;
    public double f = 0.0d;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public boolean j = false;

    public rp(String str) {
        this.f3128a = str;
    }

    public final double a(rp rpVar) {
        if (rpVar != null) {
            return sa.a(this.e, this.d, rpVar.e, rpVar.d);
        }
        return 0.0d;
    }
}
