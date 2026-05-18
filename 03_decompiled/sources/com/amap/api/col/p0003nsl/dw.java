package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dw {
    private static volatile dw b;

    /* renamed from: a, reason: collision with root package name */
    private qc f2547a;

    private dw() {
        this.f2547a = null;
        this.f2547a = dx.a("AMapThreadUtil");
    }

    public static dw a() {
        if (b == null) {
            synchronized (dw.class) {
                try {
                    if (b == null) {
                        b = new dw();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static void b() {
        if (b != null) {
            try {
                if (b.f2547a != null) {
                    b.f2547a.e();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            b.f2547a = null;
            b = null;
        }
    }

    public static void b(qd qdVar) {
        if (qdVar != null) {
            try {
                qdVar.cancelTask();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public final void a(qd qdVar) {
        try {
            this.f2547a.b(qdVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
