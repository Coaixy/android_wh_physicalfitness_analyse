package com.tianmu.e.r.p;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.tianmu.e.r.p.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j implements d<InputStream> {

    @VisibleForTesting
    static final b g = new a();

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.r.h f10888a;
    private final int b;
    private final b c;
    private HttpURLConnection d;
    private InputStream e;
    private volatile boolean f;

    public static class a implements b {
        @Override // com.tianmu.e.r.p.j.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    public interface b {
        HttpURLConnection a(URL url);
    }

    public j(com.tianmu.e.r.r.h hVar, int i) {
        this(hVar, i, g);
    }

    private static int a(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            return -1;
        }
    }

    private InputStream b(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = com.tianmu.e.w.c.a(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Got non empty content encoding: ");
                    sb.append(httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.e = inputStream;
            return this.e;
        } catch (IOException e) {
            throw new com.tianmu.e.r.e("Failed to obtain InputStream", a(httpURLConnection), e);
        }
    }

    @Override // com.tianmu.e.r.p.d
    @NonNull
    public com.tianmu.e.r.a c() {
        return com.tianmu.e.r.a.REMOTE;
    }

    @Override // com.tianmu.e.r.p.d
    public void cancel() {
        this.f = true;
    }

    @VisibleForTesting
    public j(com.tianmu.e.r.r.h hVar, int i, b bVar) {
        this.f10888a = hVar;
        this.b = i;
        this.c = bVar;
    }

    private InputStream a(URL url, int i, URL url2, Map<String, String> map) {
        if (i >= 5) {
            throw new com.tianmu.e.r.e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new com.tianmu.e.r.e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection a2 = a(url, map);
        this.d = a2;
        try {
            a2.connect();
            this.e = this.d.getInputStream();
        } catch (IOException e) {
            throw new com.tianmu.e.r.e("Failed to connect or obtain data", a(this.d), e);
        }
        if (this.f) {
            return null;
        }
        int a3 = a(this.d);
        if (a(a3)) {
            return b(this.d);
        }
        if (!b(a3)) {
            if (a3 == -1) {
                throw new com.tianmu.e.r.e(a3);
            }
            try {
                throw new com.tianmu.e.r.e(this.d.getResponseMessage(), a3);
            } catch (IOException e2) {
                throw new com.tianmu.e.r.e("Failed to get a response message", a3, e2);
            }
        }
        String headerField = this.d.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            throw new com.tianmu.e.r.e("Received empty or null redirect url", a3);
        }
        try {
            URL url3 = new URL(url, headerField);
            b();
            return a(url3, i + 1, url, map);
        } catch (MalformedURLException e3) {
            throw new com.tianmu.e.r.e("Bad redirect url: " + headerField, a3, e3);
        }
        throw new com.tianmu.e.r.e("Failed to connect or obtain data", a(this.d), e);
    }

    @Override // com.tianmu.e.r.p.d
    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    private static boolean b(int i) {
        return i / 100 == 3;
    }

    @Override // com.tianmu.e.r.p.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    private HttpURLConnection a(URL url, Map<String, String> map) {
        try {
            HttpURLConnection a2 = this.c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a2.addRequestProperty(entry.getKey(), entry.getValue());
            }
            a2.setConnectTimeout(this.b);
            a2.setReadTimeout(this.b);
            a2.setUseCaches(false);
            a2.setDoInput(true);
            a2.setInstanceFollowRedirects(false);
            return a2;
        } catch (IOException e) {
            throw new com.tianmu.e.r.e("URL.openConnection threw", 0, e);
        }
    }

    @Override // com.tianmu.e.r.p.d
    public void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super InputStream> aVar) {
        long a2 = com.tianmu.e.w.g.a();
        try {
            try {
                aVar.a((d.a<? super InputStream>) a(this.f10888a.c(), 0, null, this.f10888a.b()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Finished http url fetcher fetch in ");
                    sb.append(com.tianmu.e.w.g.a(a2));
                }
            } catch (IOException e) {
                aVar.a((Exception) e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Finished http url fetcher fetch in ");
                    sb2.append(com.tianmu.e.w.g.a(a2));
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Finished http url fetcher fetch in ");
                sb3.append(com.tianmu.e.w.g.a(a2));
            }
            throw th;
        }
    }

    private static boolean a(int i) {
        return i / 100 == 2;
    }
}
