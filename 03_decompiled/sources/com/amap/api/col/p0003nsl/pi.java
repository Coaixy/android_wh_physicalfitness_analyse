package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class pi {

    /* renamed from: a, reason: collision with root package name */
    static int f3090a = 1000;
    static boolean b = false;
    static int c = 20;
    static int d = 0;
    private static WeakReference<pe> e = null;
    private static int f = 10;

    @Deprecated
    public static synchronized void a(int i, boolean z) {
        synchronized (pi.class) {
            f3090a = i;
            b = z;
        }
    }

    public static class a extends qd {

        /* renamed from: a, reason: collision with root package name */
        private int f3091a;
        private Context b;
        private ph c;

        public a(Context context, int i) {
            this.b = context;
            this.f3091a = i;
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            int i = this.f3091a;
            if (i == 1) {
                try {
                    synchronized (pi.class) {
                        try {
                            String l = Long.toString(System.currentTimeMillis());
                            pe a2 = pl.a(pi.e);
                            pl.a(this.b, a2, nt.i, pi.f3090a, 2097152, "6");
                            if (a2.e == null) {
                                a2.e = new ol(new on(new oo(new on())));
                            }
                            pf.a(l, this.c.a(), a2);
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    nv.c(th, "ofm", "aple");
                    return;
                }
            }
            if (i == 2) {
                try {
                    pe a3 = pl.a(pi.e);
                    pl.a(this.b, a3, nt.i, pi.f3090a, 2097152, "6");
                    a3.h = 14400000;
                    if (a3.g == null) {
                        a3.g = new pp(new po(this.b, new pt(), new ol(new on(new oo())), new String(ng.a()), mf.f(this.b), mj.k(), mj.h(), mj.f(this.b), mj.a(), Build.MANUFACTURER, Build.DEVICE, mj.n(), mf.c(this.b), Build.MODEL, mf.d(this.b), mf.b(this.b), mj.e(this.b), mj.a(this.b), String.valueOf(Build.VERSION.SDK_INT), mx.a(this.b).a()));
                    }
                    if (TextUtils.isEmpty(a3.i)) {
                        a3.i = "fKey";
                    }
                    Context context = this.b;
                    a3.f = new px(context, a3.h, a3.i, new pv(context, pi.b, pi.f * 1024, pi.c * 1024, "offLocKey", pi.d * 1024));
                    pf.a(a3);
                } catch (Throwable th2) {
                    nv.c(th2, "ofm", "uold");
                }
            }
        }

        public a(Context context, ph phVar) {
            this(context, 1);
            this.c = phVar;
        }
    }

    public static synchronized void a(int i, boolean z, int i2, int i3) {
        synchronized (pi.class) {
            try {
                f3090a = i;
                b = z;
                if (i2 < 10 || i2 > 100) {
                    i2 = 20;
                }
                c = i2;
                if (i2 / 5 > f) {
                    f = i2 / 5;
                }
                d = i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void a(ph phVar, Context context) {
        synchronized (pi.class) {
            qc.a().b(new a(context, phVar));
        }
    }

    public static void a(Context context) {
        qc.a().b(new a(context, 2));
    }
}
