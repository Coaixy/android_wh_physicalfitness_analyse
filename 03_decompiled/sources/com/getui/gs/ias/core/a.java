package com.getui.gs.ias.core;

import android.text.TextUtils;
import com.getui.gs.b.e;
import com.getui.gs.g.c;
import com.getui.gs.h.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static long[] f4617a;
    private static List<String> b;

    /* renamed from: com.getui.gs.ias.core.a$a, reason: collision with other inner class name */
    public static class C0391a {

        /* renamed from: a, reason: collision with root package name */
        private static C0392a f4618a;
        private static C0392a b;

        /* renamed from: com.getui.gs.ias.core.a$a$a, reason: collision with other inner class name */
        public static class C0392a {

            /* renamed from: a, reason: collision with root package name */
            public long f4619a;
            public long b;
            public long c;
            public double d;

            private C0392a() {
            }

            public final String toString() {
                return "Info{windowTime=" + this.f4619a + ", boundaryMin=" + this.b + ", boundaryMax=" + this.c + ", ratio=" + this.d + '}';
            }

            public /* synthetic */ C0392a(byte b) {
                this();
            }
        }

        public static long a(int i) {
            C0392a e = e(i);
            if (e == null) {
                return 259200000L;
            }
            long j = e.f4619a;
            if (j > 0) {
                return j;
            }
            return 259200000L;
        }

        public static long b(int i) {
            C0392a e = e(i);
            if (e == null) {
                return 10000L;
            }
            long j = e.b;
            if (j > 0) {
                return j;
            }
            return 10000L;
        }

        public static long c(int i) {
            C0392a e = e(i);
            if (e == null) {
                return 900000L;
            }
            long j = e.c;
            if (j > 0) {
                return j;
            }
            return 900000L;
        }

        public static double d(int i) {
            C0392a e = e(i);
            if (e == null) {
                return 0.3d;
            }
            double d = e.d;
            if (d > 0.0d) {
                return d;
            }
            return 0.3d;
        }

        private static C0392a e(int i) {
            if (i == 8) {
                C0392a c0392a = f4618a;
                if (c0392a != null) {
                    return c0392a;
                }
                C0392a f = f(i);
                f4618a = f;
                return f;
            }
            if (i != 11) {
                return null;
            }
            C0392a c0392a2 = b;
            if (c0392a2 != null) {
                return c0392a2;
            }
            C0392a f2 = f(i);
            b = f2;
            return f2;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static com.getui.gs.ias.core.a.C0391a.C0392a f(int r7) {
            /*
                r0 = 8
                java.lang.String r1 = ""
                r2 = 0
                if (r7 != r0) goto Lf
                java.lang.String r7 = "sdk.ido.type8.s1.info"
            La:
                java.lang.String r7 = com.getui.gs.c.a.a(r7, r1)
                goto L18
            Lf:
                r0 = 11
                if (r7 != r0) goto L17
                java.lang.String r7 = "sdk.ido.type11.s1.info"
                goto La
            L17:
                r7 = r2
            L18:
                boolean r0 = android.text.TextUtils.isEmpty(r7)
                if (r0 != 0) goto L91
                java.lang.String r0 = "\\|"
                java.lang.String[] r7 = r7.split(r0)     // Catch: java.lang.Throwable -> L87
                com.getui.gs.ias.core.a$a$a r0 = new com.getui.gs.ias.core.a$a$a     // Catch: java.lang.Throwable -> L87
                r1 = 0
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L87
                r1 = r7[r1]     // Catch: java.lang.Throwable -> L87
                r3 = 259200(0x3f480, double:1.28062E-318)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Object r1 = com.getui.gs.c.a.a(r1, r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Throwable -> L87
                long r3 = r1.longValue()     // Catch: java.lang.Throwable -> L87
                r5 = 1000(0x3e8, double:4.94E-321)
                long r3 = r3 * r5
                r0.f4619a = r3     // Catch: java.lang.Throwable -> L87
                r1 = 1
                r1 = r7[r1]     // Catch: java.lang.Throwable -> L87
                r3 = 10
                java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Object r1 = com.getui.gs.c.a.a(r1, r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Throwable -> L87
                long r3 = r1.longValue()     // Catch: java.lang.Throwable -> L87
                long r3 = r3 * r5
                r0.b = r3     // Catch: java.lang.Throwable -> L87
                r1 = 2
                r1 = r7[r1]     // Catch: java.lang.Throwable -> L87
                r3 = 900(0x384, double:4.447E-321)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Object r1 = com.getui.gs.c.a.a(r1, r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Throwable -> L87
                long r3 = r1.longValue()     // Catch: java.lang.Throwable -> L87
                long r3 = r3 * r5
                r0.c = r3     // Catch: java.lang.Throwable -> L87
                r1 = 3
                r7 = r7[r1]     // Catch: java.lang.Throwable -> L87
                r3 = 4599075939470750515(0x3fd3333333333333, double:0.3)
                java.lang.Double r1 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Throwable -> L87
                java.lang.Object r7 = com.getui.gs.c.a.a(r7, r1)     // Catch: java.lang.Throwable -> L87
                java.lang.Double r7 = (java.lang.Double) r7     // Catch: java.lang.Throwable -> L87
                double r3 = r7.doubleValue()     // Catch: java.lang.Throwable -> L87
                r0.d = r3     // Catch: java.lang.Throwable -> L87
                return r0
            L87:
                r7 = move-exception
                com.getui.gs.h.b r0 = com.getui.gs.h.b.a.a()
                com.getui.gtc.base.log.Logger r0 = r0.f4599a
                r0.e(r7)
            L91:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.ias.core.a.C0391a.f(int):com.getui.gs.ias.core.a$a$a");
        }
    }

    public static long a() {
        long sessionTimeoutMillis = GsConfig.getSessionTimeoutMillis();
        return sessionTimeoutMillis > 0 ? sessionTimeoutMillis : com.getui.gs.c.a.a("sdk.ido.type8.timeout", 30000L);
    }

    public static long b() {
        return com.getui.gs.c.a.a("sdk.ido.bind.interval", 86400000L);
    }

    public static long[] c() {
        if (f4617a == null) {
            String a2 = com.getui.gs.c.a.a("sdk.ido.bind.day.boundary", "");
            if (!TextUtils.isEmpty(a2)) {
                try {
                    String[] split = a2.split(",");
                    f4617a = new long[2];
                    long parseLong = Long.parseLong(split[0]) * 1000;
                    long parseLong2 = Long.parseLong(split[1]) * 1000;
                    if (parseLong > 0 && parseLong2 > parseLong) {
                        long[] jArr = f4617a;
                        jArr[0] = parseLong;
                        jArr[1] = parseLong2;
                        return jArr;
                    }
                } catch (Throwable th) {
                    b.a.f4600a.f4599a.e(th);
                }
            }
            f4617a = com.getui.gs.a.b.f4556a;
        }
        return f4617a;
    }

    public static long d() {
        e eVar;
        if (com.getui.gs.c.a.a("sdk.ido.type8.interval.strategy", 0) == 1) {
            long a2 = c.a(8);
            eVar = e.a.f4572a;
            if (a2 >= eVar.f4571a.c()) {
                return c.b(8);
            }
        }
        return com.getui.gs.c.a.a("sdk.ido.type8.upload.interval", 10000L);
    }

    public static long e() {
        e eVar;
        if (com.getui.gs.c.a.a("sdk.ido.type11.interval.strategy", 0) == 1) {
            long a2 = c.a(11);
            eVar = e.a.f4572a;
            if (a2 >= eVar.f4571a.c()) {
                return c.b(11);
            }
        }
        return com.getui.gs.c.a.a("sdk.ido.type11.upload.interval", 10000L);
    }

    public static long f() {
        return Math.max(GsConfig.getEventUploadInterval(), com.getui.gs.c.a.a("sdk.ido.type13.upload.interval", 10000L));
    }

    public static long g() {
        return Math.max(GsConfig.getProfileUploadInterval(), com.getui.gs.c.a.a("sdk.ido.type14.upload.interval", 5000L));
    }

    public static int h() {
        return com.getui.gs.c.a.a("sdk.ido.event.db.size", 2000);
    }

    public static boolean a(String str) {
        if (b == null) {
            b = new ArrayList();
            for (String str2 : com.getui.gs.c.a.a("sdk.ido.b.events_inner", "").split("\\|")) {
                if (!TextUtils.isEmpty(str2)) {
                    b.add(str2);
                }
            }
        }
        return b.contains(str);
    }
}
