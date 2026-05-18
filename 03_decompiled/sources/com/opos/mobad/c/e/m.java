package com.opos.mobad.c.e;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private int f8055a;
    private int b;
    private int c;
    private double d;
    private a e;
    private long f;
    private int g;
    private int h;

    public interface a {
        void a(m mVar);
    }

    public m(int i, int i2, int i3, double d, a aVar) {
        this.f8055a = i;
        this.b = i2;
        this.c = i3;
        this.d = d;
        this.e = aVar;
    }

    private void e() {
        int i;
        int i2;
        if (SystemClock.elapsedRealtime() - this.f >= this.f8055a && (i = this.g) >= this.b && (i2 = this.h) >= this.c && i / i2 >= this.d) {
            this.e.a(this);
            f();
        }
    }

    private void f() {
        this.h = 0;
        this.g = 0;
        this.f = SystemClock.elapsedRealtime();
    }

    public void a() {
        this.g++;
        e();
    }

    public void b() {
        this.h++;
        e();
    }

    public int c() {
        return this.g;
    }

    public int d() {
        return this.h;
    }

    public m(int i, int i2, a aVar) {
        this(i, 0, i2, 0.0d, aVar);
    }

    public void a(int i, int i2) {
        this.g += i;
        this.h += i2;
        e();
    }
}
