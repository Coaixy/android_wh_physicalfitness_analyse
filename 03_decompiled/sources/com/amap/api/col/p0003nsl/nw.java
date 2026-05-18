package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class nw {

    /* renamed from: a, reason: collision with root package name */
    private static WeakReference<pe> f3034a = null;
    private static boolean b = true;
    private static WeakReference<py> c = null;
    private static WeakReference<py> d = null;
    private static String[] e = new String[10];
    private static int f = 0;
    private static boolean g = false;
    private static int h;
    private static mr i;

    public interface a {
        void a(int i);
    }

    public static void b(Context context) {
        pw pwVar = new pw(b);
        b = false;
        a(context, pwVar, nt.c);
    }

    public static void c(Context context) {
        WeakReference<py> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new px(context, 3600000, "hKey", new pz(context, false)));
        }
        a(context, c.get(), nt.d);
    }

    public static void d(Context context) {
        WeakReference<py> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new px(context, 3600000, "gKey", new pz(context, false)));
        }
        a(context, d.get(), nt.b);
    }

    private static boolean a(mr mrVar) {
        return mrVar != null && mrVar.e();
    }

    private static void a(Context context, mr mrVar, int i2, String str, String str2) {
        String str3;
        String a2 = pl.a();
        String a3 = pl.a(context, mrVar);
        mf.a(context);
        String a4 = pl.a(a3, a2, i2, str, str2);
        if (a4 == null || "".equals(a4)) {
            return;
        }
        String c2 = mn.c(str2);
        if (i2 == 1) {
            str3 = nt.b;
        } else if (i2 == 2) {
            str3 = nt.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = nt.c;
        }
        String str4 = str3;
        pe a5 = pl.a(f3034a);
        pl.a(context, a5, str4, 1000, 4096000, "1");
        if (a5.e == null) {
            a5.e = new ok(new ol(new on(new oo())));
        }
        try {
            pf.a(c2, ms.a(a4.replaceAll("\n", "<br/>")), a5);
        } catch (Throwable unused) {
        }
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10 && i2 <= 9; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            nv.c(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void a(Context context) {
        String a2;
        mr mrVar;
        List<mr> a3 = nt.a();
        if (a3 == null || a3.size() == 0 || (a2 = a(a3)) == null || "".equals(a2) || (mrVar = i) == null) {
            return;
        }
        a(context, mrVar, 2, "ANR", a2);
    }

    public static void a(Context context, mr mrVar, String str, int i2, String str2, String str3) {
        if (str2 == null || "".equals(str2)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("class:");
        sb.append(str2);
        if (str3 != null) {
            sb.append(" method:");
            sb.append(str3);
            sb.append("$<br/>");
        }
        sb.append(str);
        a(context, mrVar, i2, str2, sb.toString());
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String a2 = ms.a(th);
        mr a3 = a(a2);
        if (a(a3)) {
            String replaceAll = a2.replaceAll("\n", "<br/>");
            String th2 = th.toString();
            if (th2 == null || "".equals(th2)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(replaceAll);
            a(context, a3, i2, th2, sb.toString());
        }
    }

    public static void a(mr mrVar, Context context, String str, String str2) {
        if (!a(mrVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, mrVar, 1, str, str2);
    }

    public static void a(final Context context, final mr mrVar, final String str, final pe peVar, final String str2) {
        try {
            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.nw.1
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    String a2 = nw.a(context, mrVar, str, str2);
                    pe peVar2 = peVar;
                    if (peVar2.e == null) {
                        peVar2.e = new ok(new ol(new on(new oo())));
                    }
                    try {
                        pf.a(mn.c(a2), ms.a(a2), peVar);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void a(final Context context, final py pyVar, final String str) {
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.nw.2
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                try {
                    synchronized (nw.class) {
                        try {
                            pe a2 = pl.a(nw.f3034a);
                            pl.a(context, a2, str, 1000, 4096000, "1");
                            a2.f = pyVar;
                            if (a2.g == null) {
                                a2.g = new pp(new po(context, new pt(), new ol(new on(new oo())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", mf.f(context), mj.k(), mj.p(context), mf.c(context), Build.MODEL, mf.b(context), mf.d(context), Build.VERSION.RELEASE));
                            }
                            a2.h = 3600000;
                            pf.a(a2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    nv.c(th2, "lg", "pul");
                }
            }
        });
    }

    public static void a(final Context context, final pe peVar, final a aVar) {
        try {
            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.nw.3
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    try {
                        synchronized (nw.class) {
                            try {
                                pe peVar2 = pe.this;
                                if (peVar2.g == null) {
                                    peVar2.g = new pp(new po(context, new pt(), new ol(new on(new oo())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", mf.f(context), mj.k(), mj.p(context), mf.c(context), Build.MODEL, mf.b(context), mf.d(context), Build.VERSION.RELEASE));
                                }
                                int a2 = pf.a(pe.this);
                                a aVar2 = aVar;
                                if (aVar2 != null) {
                                    aVar2.a(a2);
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th) {
                        nv.c(th, "lg", "pul");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static mr a(String str) {
        List<mr> a2 = nt.a();
        if (a2 == null) {
            a2 = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (mr mrVar : a2) {
                if (nt.a(mrVar.f(), str)) {
                    return mrVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return ms.a();
                } catch (me e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    mr b2 = ms.b();
                    b2.a(true);
                    return b2;
                } catch (me e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0104 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x00b8 -> B:27:0x00fb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(java.util.List<com.amap.api.col.p0003nsl.mr> r11) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.nw.a(java.util.List):java.lang.String");
    }

    public static /* synthetic */ String a(Context context, mr mrVar, String str, String str2) {
        String a2 = pl.a();
        String a3 = pl.a(context, mrVar);
        mf.a(context);
        return pl.a(a3, a2, str, str2);
    }
}
