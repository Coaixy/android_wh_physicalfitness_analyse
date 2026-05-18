package com.opos.cmn.g.a;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7490a = "d";
    private static final byte[] b = new byte[0];
    private static final byte[] c = new byte[0];
    private static volatile long d = 0;
    private static volatile String e = "";
    private static volatile String f = "";
    private static volatile boolean g = false;
    private static volatile boolean h = false;

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7491a;

        public a(Context context) {
            this.f7491a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (h.b) {
                    try {
                        String a2 = g.a(this.f7491a);
                        String b = g.b(this.f7491a);
                        if (!TextUtils.isEmpty(a2)) {
                            String unused = h.e = a2;
                            i.a(this.f7491a, h.e);
                        }
                        if (!TextUtils.isEmpty(b)) {
                            String unused2 = h.f = b;
                            i.b(this.f7491a, h.f);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c(h.f7490a, "", e);
            }
        }
    }

    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7492a;

        public b(Context context) {
            this.f7492a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (h.c) {
                    boolean unused = h.g = g.d(this.f7492a);
                    i.a(this.f7492a, h.g);
                    long unused2 = h.d = System.currentTimeMillis();
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c(h.f7490a, "", e);
            }
        }
    }

    public static String e(Context context) {
        return "";
    }

    public static String c(Context context) {
        if (context != null && TextUtils.isEmpty(e)) {
            e = i.a(context);
        }
        if (!h) {
            a(context);
        }
        return e;
    }

    public static String d(Context context) {
        if (context != null && TextUtils.isEmpty(f)) {
            f = i.b(context);
        }
        if (!h) {
            a(context);
        }
        return f;
    }

    public static boolean f(Context context) {
        if (context != null) {
            g = i.d(context);
        }
        return g;
    }

    public static synchronized void a(Context context) {
        synchronized (h.class) {
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                h = true;
                new Thread(new a(applicationContext)).start();
            }
        }
    }

    public static void b(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (System.currentTimeMillis() >= d + 5000) {
                new Thread(new b(applicationContext)).start();
            }
        }
    }
}
