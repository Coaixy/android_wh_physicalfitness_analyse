package com.zx.a.I8b7;

import com.zx.a.I8b7.u0;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class v implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final z2 f12718a;

    public v(z2 z2Var) {
        this.f12718a = z2Var;
    }

    @Override // com.zx.a.I8b7.u0
    public b2 a(u0.a aVar) throws IOException {
        r1 r1Var = (r1) aVar;
        y1 y1Var = r1Var.c;
        HttpURLConnection httpURLConnection = r1Var.d;
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(y1Var.d != null);
        httpURLConnection.setConnectTimeout(this.f12718a.f);
        httpURLConnection.setReadTimeout(this.f12718a.g);
        httpURLConnection.setInstanceFollowRedirects(this.f12718a.e);
        this.f12718a.getClass();
        httpURLConnection.setUseCaches(false);
        if ("https".equalsIgnoreCase(y1Var.f12735a.getProtocol())) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SSLSocketFactory sSLSocketFactory = this.f12718a.c;
            if (sSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
            }
            HostnameVerifier hostnameVerifier = this.f12718a.d;
            if (hostnameVerifier != null) {
                httpsURLConnection.setHostnameVerifier(hostnameVerifier);
            }
        }
        Map<String, String> map = y1Var.c;
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                httpURLConnection.setRequestProperty(str, map.get(str));
            }
        }
        httpURLConnection.connect();
        return r1Var.a(y1Var, httpURLConnection);
    }
}
