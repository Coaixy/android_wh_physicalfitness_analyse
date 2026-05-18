package com.igexin.push.f.a;

import android.os.Process;
import java.net.HttpURLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends com.igexin.c.a.d.f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6263a = "com.igexin.push.f.a.b";
    public static final int b = -2147483639;
    private static final int d = 20000;
    public d c;
    private HttpURLConnection e;

    public b(d dVar) {
        super(0);
        this.c = dVar;
    }

    private void g() {
        HttpURLConnection httpURLConnection = this.e;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
                this.e = null;
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
        }
    }

    @Override // com.igexin.c.a.d.f, com.igexin.c.a.d.a.a
    public final void a() {
        super.a();
        g();
    }

    @Override // com.igexin.c.a.d.f, com.igexin.c.a.d.a.f
    public final void b_() throws Exception {
        String str;
        byte[] bArr;
        super.b_();
        Process.setThreadPriority(10);
        d dVar = this.c;
        if (dVar == null || (str = dVar.f) == null || ((bArr = dVar.g) != null && bArr.length > com.igexin.push.config.d.A * 1024)) {
            l();
            String str2 = f6263a;
            com.igexin.c.a.c.a.a(str2, "run return ###");
            com.igexin.c.a.c.a.a(str2 + "|run return ###", new Object[0]);
            return;
        }
        try {
            byte[] a2 = bArr == null ? a(str) : a(str, bArr);
            if (a2 == null) {
                Exception exc = new Exception("Http response ＝＝ null");
                this.c.a(exc);
                throw exc;
            }
            try {
                this.c.a(a2);
                com.igexin.c.a.b.e.a().a(this.c);
                com.igexin.c.a.b.e.a().b();
            } catch (Exception e) {
                this.c.a(e);
                throw e;
            }
        } catch (Exception e2) {
            this.c.a(e2);
            throw e2;
        }
    }

    @Override // com.igexin.c.a.d.a.e
    public final int c() {
        return -2147483639;
    }

    @Override // com.igexin.c.a.d.f, com.igexin.c.a.d.a.f
    public final void d() {
        this.o = true;
    }

    @Override // com.igexin.c.a.d.f
    public final void e() {
        g();
    }

    @Override // com.igexin.c.a.d.f
    public final void f() {
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.net.URLConnection r7 = r1.openConnection()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            r6.e = r7     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            r1 = 20000(0x4e20, float:2.8026E-41)
            r7.setConnectTimeout(r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.net.HttpURLConnection r7 = r6.e     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            r7.setReadTimeout(r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.net.HttpURLConnection r7 = r6.e     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.lang.String r1 = "GET"
            r7.setRequestMethod(r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.net.HttpURLConnection r7 = r6.e     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            r1 = 1
            r7.setDoInput(r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.net.HttpURLConnection r7 = r6.e     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.io.InputStream r7 = r7.getInputStream()     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L8a
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L82
            r1.<init>()     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L82
            java.net.HttpURLConnection r2 = r6.e     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            int r2 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r3 = 200(0xc8, float:2.8E-43)
            if (r2 != r3) goto L67
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
        L3e:
            int r3 = r7.read(r2)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r4 = -1
            if (r3 == r4) goto L4f
            r4 = 0
            r1.write(r2, r4, r3)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            goto L3e
        L4a:
            r0 = move-exception
            goto La3
        L4d:
            r2 = move-exception
            goto L8d
        L4f:
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r7.close()     // Catch: java.lang.Exception -> L57
            goto L5b
        L57:
            r7 = move-exception
            com.igexin.c.a.c.a.a(r7)
        L5b:
            r1.close()     // Catch: java.lang.Exception -> L5f
            goto L63
        L5f:
            r7 = move-exception
            com.igexin.c.a.c.a.a(r7)
        L63:
            r6.g()
            return r0
        L67:
            if (r7 == 0) goto L71
            r7.close()     // Catch: java.lang.Exception -> L6d
            goto L71
        L6d:
            r7 = move-exception
            com.igexin.c.a.c.a.a(r7)
        L71:
            r1.close()     // Catch: java.lang.Exception -> L75
            goto L79
        L75:
            r7 = move-exception
        L76:
            com.igexin.c.a.c.a.a(r7)
        L79:
            r6.g()
            goto La2
        L7d:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto La3
        L82:
            r2 = move-exception
            r1 = r0
            goto L8d
        L85:
            r7 = move-exception
            r1 = r0
            r0 = r7
            r7 = r1
            goto La3
        L8a:
            r2 = move-exception
            r7 = r0
            r1 = r7
        L8d:
            com.igexin.c.a.c.a.a(r2)     // Catch: java.lang.Throwable -> L4a
            if (r7 == 0) goto L9a
            r7.close()     // Catch: java.lang.Exception -> L96
            goto L9a
        L96:
            r7 = move-exception
            com.igexin.c.a.c.a.a(r7)
        L9a:
            if (r1 == 0) goto L79
            r1.close()     // Catch: java.lang.Exception -> La0
            goto L79
        La0:
            r7 = move-exception
            goto L76
        La2:
            return r0
        La3:
            if (r7 == 0) goto Lad
            r7.close()     // Catch: java.lang.Exception -> La9
            goto Lad
        La9:
            r7 = move-exception
            com.igexin.c.a.c.a.a(r7)
        Lad:
            if (r1 == 0) goto Lb7
            r1.close()     // Catch: java.lang.Exception -> Lb3
            goto Lb7
        Lb3:
            r7 = move-exception
            com.igexin.c.a.c.a.a(r7)
        Lb7:
            r6.g()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.f.a.b.a(java.lang.String):byte[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ByteArrayOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.lang.String r8, byte[] r9) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.f.a.b.a(java.lang.String, byte[]):byte[]");
    }
}
