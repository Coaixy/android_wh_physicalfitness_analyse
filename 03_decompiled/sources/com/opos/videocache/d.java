package com.opos.videocache;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements i {

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.videocache.c.b f9766a;
    private final com.opos.videocache.b.b b;
    private j c;
    private HttpURLConnection d;
    private InputStream e;

    public d(d dVar) {
        this.c = dVar.c;
        this.f9766a = dVar.f9766a;
        this.b = dVar.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e() {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Read content info from "
            r0.append(r1)
            com.opos.videocache.j r1 = r8.c
            java.lang.String r1 = r1.f9767a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "HttpUrlSource"
            com.opos.cmn.an.f.a.b(r1, r0)
            r2 = 0
            r0 = 10000(0x2710, float:1.4013E-41)
            r4 = 0
            java.net.HttpURLConnection r0 = r8.a(r2, r0)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            long r2 = r8.a(r0)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.lang.String r5 = r0.getContentType()     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.io.InputStream r4 = r0.getInputStream()     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            com.opos.videocache.j r6 = new com.opos.videocache.j     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            com.opos.videocache.j r7 = r8.c     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.lang.String r7 = r7.f9767a     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            r6.<init>(r7, r2, r5)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            r8.c = r6     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            com.opos.videocache.c.b r2 = r8.f9766a     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.lang.String r3 = r6.f9767a     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            r2.a(r3, r6)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            r2.<init>()     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.lang.String r3 = "Source info fetched: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            com.opos.videocache.j r3 = r8.c     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            r2.append(r3)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            com.opos.cmn.an.f.a.b(r1, r2)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L60
            com.opos.videocache.h.a(r4)
        L5a:
            r0.disconnect()
            goto L85
        L5e:
            r1 = move-exception
            goto L86
        L60:
            r2 = move-exception
            goto L67
        L62:
            r1 = move-exception
            r0 = r4
            goto L86
        L65:
            r2 = move-exception
            r0 = r4
        L67:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            r3.<init>()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Error fetching info from "
            r3.append(r5)     // Catch: java.lang.Throwable -> L5e
            com.opos.videocache.j r5 = r8.c     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = r5.f9767a     // Catch: java.lang.Throwable -> L5e
            r3.append(r5)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L5e
            com.opos.cmn.an.f.a.d(r1, r3, r2)     // Catch: java.lang.Throwable -> L5e
            com.opos.videocache.h.a(r4)
            if (r0 == 0) goto L85
            goto L5a
        L85:
            return
        L86:
            com.opos.videocache.h.a(r4)
            if (r0 == 0) goto L8e
            r0.disconnect()
        L8e:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.videocache.d.e():void");
    }

    @Override // com.opos.videocache.i
    public int a(byte[] bArr) {
        InputStream inputStream = this.e;
        if (inputStream == null) {
            throw new g("Error reading data from " + this.c.f9767a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new e("Reading source " + this.c.f9767a + " is interrupted", e);
        } catch (IOException e2) {
            throw new g("Error reading data from " + this.c.f9767a, e2);
        }
    }

    @Override // com.opos.videocache.i
    public void b() {
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                com.opos.cmn.an.f.a.d("HttpUrlSource", "Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit. Until good solution is not know, just ignore this issue :(", e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing .If you read it on your device log, please, notify me danikula@gmail.com or create issue here.", e);
            } catch (NullPointerException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing .If you read it on your device log, please, notify me danikula@gmail.com or create issue here.", e);
            }
        }
    }

    public synchronized String c() {
        try {
            if (TextUtils.isEmpty(this.c.c)) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c.c;
    }

    public String d() {
        return this.c.f9767a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.c + com.alipay.sdk.util.f.d;
    }

    public d(String str) {
        this(str, com.opos.videocache.c.c.a());
    }

    @Override // com.opos.videocache.i
    public synchronized long a() {
        try {
            if (this.c.b == -2147483648L) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c.b;
    }

    public d(String str, com.opos.videocache.c.b bVar) {
        this(str, bVar, new com.opos.videocache.b.a());
    }

    private long a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    public d(String str, com.opos.videocache.c.b bVar, com.opos.videocache.b.b bVar2) {
        this.f9766a = (com.opos.videocache.c.b) f.a(bVar);
        this.b = (com.opos.videocache.b.b) f.a(bVar2);
        j a2 = bVar.a(str);
        this.c = a2 == null ? new j(str, -2147483648L, h.a(str)) : a2;
    }

    private long a(HttpURLConnection httpURLConnection, long j, int i) {
        long a2 = a(httpURLConnection);
        return i == 200 ? a2 : i == 206 ? a2 + j : this.c.b;
    }

    private HttpURLConnection a(long j, int i) {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String str2 = this.c.f9767a;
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
            com.opos.cmn.an.f.a.b("HttpUrlSource", sb.toString());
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
                throw new g("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    @Override // com.opos.videocache.i
    public void a(long j) {
        try {
            HttpURLConnection a2 = a(j, -1);
            this.d = a2;
            String contentType = a2.getContentType();
            this.e = new BufferedInputStream(this.d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.d;
            j jVar = new j(this.c.f9767a, a(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.c = jVar;
            this.f9766a.a(jVar.f9767a, jVar);
        } catch (IOException e) {
            throw new g("Error opening connection for " + this.c.f9767a + " with offset " + j, e);
        }
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.b.a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }
}
