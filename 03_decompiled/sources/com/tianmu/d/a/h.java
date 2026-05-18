package com.tianmu.d.a;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h implements p {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.d.a.u.c f10831a;
    private final com.tianmu.d.a.t.b b;
    private q c;
    private HttpURLConnection d;
    private InputStream e;

    public h(h hVar) {
        this.c = hVar.c;
        this.f10831a = hVar.f10831a;
        this.b = hVar.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Read content info from "
            r0.append(r1)
            com.tianmu.d.a.q r1 = r8.c
            java.lang.String r1 = r1.f10837a
            r0.append(r1)
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r8.a(r0, r2)     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L59
            long r1 = r8.a(r0)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.lang.String r4 = r0.getContentType()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L52
            com.tianmu.d.a.q r5 = new com.tianmu.d.a.q     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            com.tianmu.d.a.q r6 = r8.c     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            java.lang.String r6 = r6.f10837a     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            r5.<init>(r6, r1, r4)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            r8.c = r5     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            com.tianmu.d.a.u.c r1 = r8.f10831a     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            java.lang.String r2 = r5.f10837a     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            r1.a(r2, r5)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            r1.<init>()     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            java.lang.String r2 = "Source info fetched: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            com.tianmu.d.a.q r2 = r8.c     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            r1.append(r2)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L52
            com.tianmu.d.a.o.a(r3)
            goto L71
        L4b:
            r1 = move-exception
            r7 = r3
            r3 = r0
            r0 = r7
            goto L76
        L50:
            r1 = move-exception
            goto L79
        L52:
            r7 = r3
            r3 = r0
            r0 = r7
            goto L5a
        L56:
            r1 = move-exception
            r0 = r3
            goto L79
        L59:
            r0 = r3
        L5a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75
            r1.<init>()     // Catch: java.lang.Throwable -> L75
            java.lang.String r2 = "Error fetching info from "
            r1.append(r2)     // Catch: java.lang.Throwable -> L75
            com.tianmu.d.a.q r2 = r8.c     // Catch: java.lang.Throwable -> L75
            java.lang.String r2 = r2.f10837a     // Catch: java.lang.Throwable -> L75
            r1.append(r2)     // Catch: java.lang.Throwable -> L75
            com.tianmu.d.a.o.a(r0)
            if (r3 == 0) goto L74
            r0 = r3
        L71:
            r0.disconnect()
        L74:
            return
        L75:
            r1 = move-exception
        L76:
            r7 = r3
            r3 = r0
            r0 = r7
        L79:
            com.tianmu.d.a.o.a(r3)
            if (r0 == 0) goto L81
            r0.disconnect()
        L81:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.d.a.h.d():void");
    }

    @Override // com.tianmu.d.a.p
    public int a(byte[] bArr) {
        InputStream inputStream = this.e;
        if (inputStream == null) {
            throw new n("Error reading data from " + this.c.f10837a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new j("Reading source " + this.c.f10837a + " is interrupted", e);
        } catch (IOException e2) {
            throw new n("Error reading data from " + this.c.f10837a, e2);
        }
    }

    public String b() {
        String str;
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(this.c.c)) {
                    d();
                }
                str = this.c.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public String c() {
        return this.c.f10837a;
    }

    @Override // com.tianmu.d.a.p
    public void close() {
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
            } catch (IllegalArgumentException e) {
                e = e;
                throw new RuntimeException("Wait... but why? Really shouldn't happen any more after fixing issues. If you read it on your device log, please, notify me email or create issue here issues.", e);
            } catch (NullPointerException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? Really shouldn't happen any more after fixing issues. If you read it on your device log, please, notify me email or create issue here issues.", e);
            }
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.c + com.alipay.sdk.util.f.d;
    }

    public h(String str) {
        this(str, com.tianmu.d.a.u.d.a());
    }

    @Override // com.tianmu.d.a.p
    public long a() {
        long j;
        synchronized (this) {
            try {
                if (this.c.b == -2147483648L) {
                    d();
                }
                j = this.c.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    public h(String str, com.tianmu.d.a.u.c cVar) {
        this(str, cVar, new com.tianmu.d.a.t.a());
    }

    private long a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    public h(String str, com.tianmu.d.a.u.c cVar, com.tianmu.d.a.t.b bVar) {
        this.f10831a = (com.tianmu.d.a.u.c) l.a(cVar);
        this.b = (com.tianmu.d.a.t.b) l.a(bVar);
        q a2 = cVar.a(str);
        this.c = a2 == null ? new q(str, -2147483648L, o.d(str)) : a2;
    }

    private long a(HttpURLConnection httpURLConnection, long j, int i) {
        long a2 = a(httpURLConnection);
        return i == 200 ? a2 : i == 206 ? a2 + j : this.c.b;
    }

    private HttpURLConnection a(long j, int i) {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String str2 = this.c.f10837a;
        int i2 = 0;
        do {
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            a(httpURLConnection, str2);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str2 = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new n("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    @Override // com.tianmu.d.a.p
    public void a(long j) {
        try {
            HttpURLConnection a2 = a(j, -1);
            this.d = a2;
            String contentType = a2.getContentType();
            this.e = new BufferedInputStream(this.d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.d;
            q qVar = new q(this.c.f10837a, a(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.c = qVar;
            this.f10831a.a(qVar.f10837a, qVar);
        } catch (IOException e) {
            throw new n("Error opening connection for " + this.c.f10837a + " with offset " + j, e);
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.b.a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }
}
