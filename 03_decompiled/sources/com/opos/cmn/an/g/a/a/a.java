package com.opos.cmn.an.g.a.a;

import android.content.Context;
import android.net.Proxy;
import com.opos.cmn.an.g.f;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected Context f7250a;
    protected f b;
    protected HttpURLConnection c = a();

    public a(Context context, f fVar) {
        this.f7250a = context;
        this.b = fVar;
    }

    private HttpURLConnection a() {
        c();
        HttpURLConnection httpURLConnection = null;
        if (!com.opos.cmn.an.d.a.a(this.b.c)) {
            try {
                URL url = new URL(this.b.c);
                httpURLConnection = (HttpURLConnection) (com.opos.cmn.an.h.c.a.c(this.f7250a) ? !com.opos.cmn.an.d.a.a(Proxy.getDefaultHost()) ? url.openConnection(b()) : url.openConnection() : url.openConnection());
                c(httpURLConnection);
                a(httpURLConnection);
                b(httpURLConnection);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("HttpURLBaseTask", "", e);
            }
        }
        return httpURLConnection;
    }

    private java.net.Proxy b() {
        return new java.net.Proxy(Proxy.Type.HTTP, new InetSocketAddress(android.net.Proxy.getDefaultHost(), android.net.Proxy.getDefaultPort()));
    }

    private void c() {
    }

    private static SSLSocketFactory d() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    private void a(HttpURLConnection httpURLConnection) throws ProtocolException {
        if (httpURLConnection != null) {
            httpURLConnection.setConnectTimeout(this.b.e);
            httpURLConnection.setReadTimeout(this.b.f);
            httpURLConnection.setDoInput(true);
            if ("GET".equals(this.b.b)) {
                httpURLConnection.setUseCaches(true);
            } else if ("POST".equals(this.b.b)) {
                httpURLConnection.setDoOutput(true);
            }
            httpURLConnection.setRequestMethod(this.b.b);
        }
    }

    private void b(HttpURLConnection httpURLConnection) {
        Map<String, String> map;
        if (httpURLConnection == null || (map = this.b.d) == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : this.b.d.entrySet()) {
            if (entry != null) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[Catch: Exception -> 0x0011, TRY_LEAVE, TryCatch #0 {Exception -> 0x0011, blocks: (B:4:0x0004, B:6:0x000a, B:7:0x000d, B:8:0x0020, B:10:0x0026, B:15:0x0013, B:17:0x001c), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(java.net.HttpURLConnection r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof javax.net.ssl.HttpsURLConnection
            if (r0 == 0) goto L33
            com.opos.cmn.an.g.f r0 = r2.b     // Catch: java.lang.Exception -> L11
            javax.net.ssl.SSLSocketFactory r0 = r0.h     // Catch: java.lang.Exception -> L11
            if (r0 == 0) goto L13
            r1 = r3
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch: java.lang.Exception -> L11
        Ld:
            r1.setSSLSocketFactory(r0)     // Catch: java.lang.Exception -> L11
            goto L20
        L11:
            r3 = move-exception
            goto L2c
        L13:
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L11
            javax.net.ssl.SSLSocketFactory r0 = d()     // Catch: java.lang.Exception -> L11
            if (r0 == 0) goto L20
            r1 = r3
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch: java.lang.Exception -> L11
            goto Ld
        L20:
            com.opos.cmn.an.g.f r0 = r2.b     // Catch: java.lang.Exception -> L11
            javax.net.ssl.HostnameVerifier r0 = r0.i     // Catch: java.lang.Exception -> L11
            if (r0 == 0) goto L33
            javax.net.ssl.HttpsURLConnection r3 = (javax.net.ssl.HttpsURLConnection) r3     // Catch: java.lang.Exception -> L11
            r3.setHostnameVerifier(r0)     // Catch: java.lang.Exception -> L11
            goto L33
        L2c:
            java.lang.String r0 = "HttpURLBaseTask"
            java.lang.String r1 = "setHttpsPropertyIfNeed"
            com.opos.cmn.an.f.a.c(r0, r1, r3)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.an.g.a.a.a.c(java.net.HttpURLConnection):void");
    }
}
