package cn.fly.tools.b;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static c f1382a = new c();
    private volatile Context b;
    private volatile a c;
    private volatile a d;
    private volatile a e;
    private final AtomicBoolean f = new AtomicBoolean(false);

    public static c a(Context context) {
        if (f1382a.b == null && context != null) {
            f1382a.b = context.getApplicationContext();
        }
        return f1382a;
    }

    public void b() {
        if (this.f.compareAndSet(false, true)) {
            d();
            c();
            e.a(this.b);
        }
    }

    public a c() {
        if (this.c == null) {
            this.c = new i(this.b);
        }
        return this.c;
    }

    public a d() {
        if (this.d == null) {
            this.d = new g(this.b);
        }
        return this.d;
    }

    public a e() {
        return this.e == null ? c() : this.e;
    }

    public CountDownLatch a() {
        b();
        return d.a(this.b).a();
    }

    public boolean a(a aVar) {
        this.e = aVar;
        return true;
    }
}
