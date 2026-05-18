package com.amap.api.col.p0003nsl;

import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class rk implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public String f3127a;
    public String b;
    public int c;
    public int d;
    public long e;
    public long f;
    public int g;
    public boolean h;
    public boolean i;

    public rk() {
        this.f3127a = "";
        this.b = "";
        this.c = 99;
        this.d = Integer.MAX_VALUE;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.i = true;
    }

    private static int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            ru.a(e);
            return 0;
        }
    }

    @Override // 
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract rk clone();

    public final int b() {
        return a(this.f3127a);
    }

    public final int c() {
        return a(this.b);
    }

    public String toString() {
        return "AmapCell{mcc=" + this.f3127a + ", mnc=" + this.b + ", signalStrength=" + this.c + ", asulevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newapi=" + this.i + '}';
    }

    public final void a(rk rkVar) {
        this.f3127a = rkVar.f3127a;
        this.b = rkVar.b;
        this.c = rkVar.c;
        this.d = rkVar.d;
        this.e = rkVar.e;
        this.f = rkVar.f;
        this.g = rkVar.g;
        this.h = rkVar.h;
        this.i = rkVar.i;
    }

    public rk(boolean z, boolean z2) {
        this.f3127a = "";
        this.b = "";
        this.c = 99;
        this.d = Integer.MAX_VALUE;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = z;
        this.i = z2;
    }
}
