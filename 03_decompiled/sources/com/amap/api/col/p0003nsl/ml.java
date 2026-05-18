package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ml {

    /* renamed from: a, reason: collision with root package name */
    private volatile b f2975a = new b(0);
    private oi b = new oi("HttpsDecisionUtil");

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        static ml f2976a = new ml();
    }

    public static ml a() {
        return a.f2976a;
    }

    private static boolean c() {
        return false;
    }

    public final boolean b() {
        if (this.f2975a == null) {
            this.f2975a = new b((byte) 0);
        }
        return this.f2975a.a();
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        protected boolean f2977a;
        private int b;
        private final boolean c;
        private boolean d;

        private b() {
            this.b = 0;
            this.f2977a = true;
            this.c = true;
            this.d = false;
        }

        public final void a(Context context) {
            if (context != null && this.b <= 0) {
                this.b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        public final void b(boolean z) {
            this.d = z;
        }

        public final void a(boolean z) {
            this.f2977a = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x002d A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean a() {
            /*
                r5 = this;
                boolean r0 = r5.d
                r1 = 1
                if (r0 != 0) goto L2e
                int r0 = android.os.Build.VERSION.SDK_INT
                r2 = 28
                r3 = 0
                if (r0 < r2) goto Le
                r0 = r1
                goto Lf
            Le:
                r0 = r3
            Lf:
                boolean r4 = r5.f2977a
                if (r4 == 0) goto L22
                int r4 = r5.b
                if (r4 > 0) goto L18
                r4 = r2
            L18:
                if (r4 < r2) goto L1c
                r2 = r1
                goto L1d
            L1c:
                r2 = r3
            L1d:
                if (r2 == 0) goto L20
                goto L22
            L20:
                r2 = r3
                goto L23
            L22:
                r2 = r1
            L23:
                if (r0 == 0) goto L29
                if (r2 == 0) goto L29
                r0 = r1
                goto L2a
            L29:
                r0 = r3
            L2a:
                if (r0 == 0) goto L2d
                goto L2e
            L2d:
                return r3
            L2e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.3nsl.ml.b.a():boolean");
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public final void a(Context context) {
        if (this.f2975a == null) {
            this.f2975a = new b((byte) 0);
        }
        this.f2975a.a(oi.a(context, "open_common", "a3", true));
        this.f2975a.a(context);
        nh.a(context).a();
    }

    private static void b(Context context, boolean z) {
        SharedPreferences.Editor a2 = oi.a(context, "open_common");
        oi.a(a2, "a3", z);
        oi.a(a2);
    }

    public final boolean b(boolean z) {
        if (c()) {
            return false;
        }
        return z || b();
    }

    public static void b(Context context) {
        b(context, true);
    }

    public final void a(boolean z) {
        if (this.f2975a == null) {
            this.f2975a = new b((byte) 0);
        }
        this.f2975a.b(z);
    }

    public final void a(Context context, boolean z) {
        if (this.f2975a == null) {
            this.f2975a = new b((byte) 0);
        }
        b(context, z);
        this.f2975a.a(z);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("https")) {
            return str;
        }
        try {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.scheme("https");
            return buildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
