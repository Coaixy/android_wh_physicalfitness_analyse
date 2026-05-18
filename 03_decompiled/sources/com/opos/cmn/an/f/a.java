package com.opos.cmn.an.f;

import android.content.Context;
import com.opos.cmn.an.f.b.b;
import com.opos.cmn.an.f.b.c;
import com.opos.cmn.an.f.b.f;
import com.opos.cmn.an.f.b.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f7215a;
    private static final byte[] b = new byte[0];

    public static void a() {
        c.a();
    }

    public static void b() {
        if (f7215a != null) {
            f7215a.a();
        }
    }

    public static void c(String str, String str2) {
        if (f7215a != null) {
            f7215a.c(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (f7215a != null) {
            f7215a.d(str, str2);
        }
    }

    public static void a(Context context, boolean z) {
        g.a(context, z);
    }

    public static void b(String str, Object obj) {
        if (f7215a != null) {
            f7215a.b(str, obj);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f7215a != null) {
            f7215a.c(str, str2, th);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (f7215a != null) {
            f7215a.d(str, str2, th);
        }
    }

    public static void a(com.opos.cmn.an.f.a.b bVar) {
        if (bVar == null) {
            throw new NullPointerException("initParams is null.");
        }
        if (f7215a == null) {
            synchronized (b) {
                try {
                    if (f7215a == null) {
                        f7215a = new f();
                        f7215a.a(bVar);
                    }
                } finally {
                }
            }
        }
    }

    public static void b(String str, String str2) {
        if (f7215a != null) {
            f7215a.b(str, str2);
        }
    }

    public static void c(String str, Object... objArr) {
        if (f7215a != null) {
            f7215a.c(str, objArr);
        }
    }

    public static void d(String str, Object... objArr) {
        if (f7215a != null) {
            f7215a.d(str, objArr);
        }
    }

    public static void a(com.opos.cmn.an.f.a.c cVar, com.opos.cmn.an.f.a.a aVar) {
        if (f7215a != null) {
            f7215a.a(cVar, aVar);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f7215a != null) {
            f7215a.b(str, str2, th);
        }
    }

    public static void a(String str, Object obj) {
        if (f7215a != null) {
            f7215a.a(str, obj);
        }
    }

    public static void b(String str, Object... objArr) {
        if (f7215a != null) {
            f7215a.b(str, objArr);
        }
    }

    public static void a(String str, Object obj, Throwable th) {
        if (f7215a != null) {
            f7215a.a(str, obj, th);
        }
    }

    public static synchronized boolean b(Context context) {
        boolean a2;
        synchronized (a.class) {
            a2 = g.a(context);
        }
        return a2;
    }

    public static void a(String str, String str2) {
        if (f7215a != null) {
            f7215a.a(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (f7215a != null) {
            f7215a.a(str, str2, th);
        }
    }

    public static void a(String str, Object... objArr) {
        if (f7215a != null) {
            f7215a.a(str, objArr);
        }
    }

    public static void a(boolean z) {
        com.opos.cmn.an.f.b.a.a(z);
    }

    public static boolean a(Context context) {
        return com.opos.cmn.an.f.b.a.a(context);
    }
}
