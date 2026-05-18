package com.tencent.smtt.sdk;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    static int f10195a = 0;
    static boolean b = false;
    private static g e = null;
    private static int h = 0;
    private static int i = 3;
    private static String k;
    private v c = null;
    private v d = null;
    private boolean f = false;
    private boolean g = false;
    private File j = null;

    private g() {
    }

    public static g a(boolean z) {
        if (e == null && z) {
            synchronized (g.class) {
                try {
                    if (e == null) {
                        e = new g();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    private void b(int i2) {
        String valueOf = String.valueOf(i2);
        Properties properties = new Properties();
        properties.setProperty(k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.j, "count.prop")), (String) null);
        } catch (FileNotFoundException | IOException e2) {
            e2.printStackTrace();
        }
    }

    public static int d() {
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int i() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.io.File r3 = r6.j     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r4 = "count.prop"
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r3 != 0) goto L12
            return r0
        L12:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.util.Properties r1 = new java.util.Properties     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            r1.<init>()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            r1.load(r2)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            java.lang.String r3 = com.tencent.smtt.sdk.g.k     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            java.lang.String r4 = "1"
            java.lang.String r1 = r1.getProperty(r3, r4)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            r2.close()     // Catch: java.io.IOException -> L38
            goto L3c
        L38:
            r1 = move-exception
            r1.printStackTrace()
        L3c:
            return r0
        L3d:
            r0 = move-exception
            r1 = r2
            goto L56
        L40:
            r1 = move-exception
            goto L48
        L42:
            r0 = move-exception
            goto L56
        L44:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L48:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L55
            r2.close()     // Catch: java.io.IOException -> L51
            goto L55
        L51:
            r1 = move-exception
            r1.printStackTrace()
        L55:
            return r0
        L56:
            if (r1 == 0) goto L60
            r1.close()     // Catch: java.io.IOException -> L5c
            goto L60
        L5c:
            r1 = move-exception
            r1.printStackTrace()
        L60:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.g.i():int");
    }

    public v c() {
        return this.c;
    }

    public String e() {
        v vVar = this.c;
        return (vVar == null || QbSdk.f10093a) ? "system webview get nothing..." : vVar.a();
    }

    public boolean f() {
        if (b) {
            if (k == null) {
                return false;
            }
            int i2 = i();
            if (i2 == 0) {
                b(1);
            } else {
                int i3 = i2 + 1;
                if (i3 > i) {
                    return false;
                }
                b(i3);
            }
        }
        return b;
    }

    public boolean g() {
        return this.g;
    }

    public boolean h() {
        return QbSdk.useSoftWare();
    }

    public v a() {
        if (this.f) {
            return this.c;
        }
        return null;
    }

    public boolean b() {
        return this.f;
    }

    public static void a(int i2) {
        h = i2;
    }

    public boolean b(boolean z) {
        b = z;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0110 A[Catch: all -> 0x00ea, TryCatch #1 {all -> 0x00ea, blocks: (B:17:0x00a8, B:19:0x00ae, B:21:0x00ca, B:23:0x00e1, B:27:0x0124, B:28:0x012d, B:30:0x0130, B:32:0x0133, B:34:0x0139, B:36:0x0144, B:38:0x015e, B:39:0x017a, B:43:0x016b, B:44:0x013f, B:45:0x00ef, B:48:0x00f8, B:55:0x0110, B:57:0x0119), top: B:16:0x00a8, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0119 A[Catch: all -> 0x00ea, TRY_LEAVE, TryCatch #1 {all -> 0x00ea, blocks: (B:17:0x00a8, B:19:0x00ae, B:21:0x00ca, B:23:0x00e1, B:27:0x0124, B:28:0x012d, B:30:0x0130, B:32:0x0133, B:34:0x0139, B:36:0x0144, B:38:0x015e, B:39:0x017a, B:43:0x016b, B:44:0x013f, B:45:0x00ef, B:48:0x00f8, B:55:0x0110, B:57:0x0119), top: B:16:0x00a8, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(android.content.Context r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.g.a(android.content.Context, boolean, boolean):void");
    }

    public void a(String str) {
        k = str;
    }
}
