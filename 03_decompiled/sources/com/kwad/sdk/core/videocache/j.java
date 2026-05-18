package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import com.kwad.sdk.utils.az;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j extends p {
    private final com.kwad.sdk.core.videocache.d.c aYP;
    private final com.kwad.sdk.core.videocache.b.b aYQ;
    private n aZn;
    private InputStream aZp;
    private OkHttpClient aZu = new OkHttpClient();

    public j(String str, com.kwad.sdk.core.videocache.d.c cVar, com.kwad.sdk.core.videocache.b.b bVar) {
        this.aYP = (com.kwad.sdk.core.videocache.d.c) az.checkNotNull(cVar);
        this.aYQ = (com.kwad.sdk.core.videocache.b.b) az.checkNotNull(bVar);
        n fE = cVar.fE(str);
        this.aZn = fE == null ? new n(str, -2147483648L, l.fC(str)) : fE;
    }

    private void OU() {
        Response response = null;
        try {
            try {
                response = eF(10000);
            } catch (IOException unused) {
                com.kwad.sdk.core.d.c.e("HttpUrlSource", "Error fetching info from " + this.aZn.url);
                if (0 == 0 || response.body() == null) {
                    return;
                }
            }
            if (response == null || !response.isSuccessful()) {
                throw new ProxyCacheException("Fail to fetchContentInfo: " + getUrl());
            }
            n nVar = new n(this.aZn.url, c(response), response.header("Content-Type"));
            this.aZn = nVar;
            this.aYP.a(nVar.url, nVar);
            com.kwad.sdk.core.d.c.d("HttpUrlSource", "Source info fetched: " + this.aZn);
            if (response.body() == null) {
                return;
            }
            com.kwad.sdk.crash.utils.b.closeQuietly(response.body());
        } catch (Throwable th) {
            if (0 != 0 && response.body() != null) {
                com.kwad.sdk.crash.utils.b.closeQuietly(response.body());
            }
            throw th;
        }
    }

    private void OW() {
        n fE;
        com.kwad.sdk.core.videocache.d.c cVar = this.aYP;
        if (cVar == null || !(cVar instanceof com.kwad.sdk.core.videocache.d.b) || (fE = cVar.fE(getUrl())) == null || TextUtils.isEmpty(fE.aZE) || fE.aZD == -2147483648L) {
            return;
        }
        this.aZn = fE;
    }

    private long a(Response response, long j) {
        int code = response.code();
        long contentLength = response.body().getContentLength();
        return code == 200 ? contentLength : code == 206 ? contentLength + j : this.aZn.aZD;
    }

    private static long c(Response response) {
        String header = response.header("Content-Length");
        if (header == null) {
            return -1L;
        }
        return Long.parseLong(header);
    }

    private Response eF(int i) {
        Response execute;
        OkHttpClient.Builder newBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        newBuilder.connectTimeout(10000L, timeUnit);
        newBuilder.readTimeout(10000L, timeUnit);
        newBuilder.writeTimeout(10000L, timeUnit);
        newBuilder.connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT));
        try {
            newBuilder.dns(new com.kwad.sdk.core.network.a.d());
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
        this.aZu = newBuilder.build();
        String url = getUrl();
        int i2 = 0;
        boolean z = false;
        do {
            Request.Builder builder = new Request.Builder();
            builder.head();
            builder.url(url);
            execute = this.aZu.newCall(builder.build()).execute();
            if (execute.isRedirect()) {
                url = execute.header("Location");
                z = execute.isRedirect();
                i2++;
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return execute;
    }

    private Response f(long j, int i) {
        Response execute;
        OkHttpClient.Builder newBuilder = this.aZu.newBuilder();
        newBuilder.connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT));
        try {
            newBuilder.dns(new com.kwad.sdk.core.network.a.d());
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
        this.aZu = newBuilder.build();
        String url = getUrl();
        int i2 = 0;
        boolean z = false;
        do {
            Request.Builder builder = new Request.Builder();
            builder.get();
            builder.url(url);
            if (j > 0) {
                builder.addHeader("Range", "bytes=" + j + "-");
            }
            execute = this.aZu.newCall(builder.build()).execute();
            if (execute.isRedirect()) {
                url = execute.header("Location");
                z = execute.isRedirect();
                i2++;
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return execute;
    }

    @Override // com.kwad.sdk.core.videocache.p
    public final synchronized String OV() {
        try {
            if (TextUtils.isEmpty(this.aZn.aZE)) {
                OW();
            }
            if (TextUtils.isEmpty(this.aZn.aZE)) {
                OU();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.aZn.aZE;
    }

    @Override // com.kwad.sdk.core.videocache.m
    public final void aM(long j) {
        try {
            Response f = f(j, -1);
            String mediaType = f.body().get$contentType().getMediaType();
            long a2 = a(f, j);
            this.aZp = new BufferedInputStream(f.body().byteStream(), 1024);
            n nVar = new n(this.aZn.url, a2, mediaType);
            this.aZn = nVar;
            this.aYP.a(nVar.url, nVar);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + getUrl() + " with offset " + j, e);
        }
    }

    @Override // com.kwad.sdk.core.videocache.m
    public final void close() {
        com.kwad.sdk.crash.utils.b.closeQuietly(this.aZp);
    }

    @Override // com.kwad.sdk.core.videocache.p
    public final String getUrl() {
        return this.aZn.url;
    }

    @Override // com.kwad.sdk.core.videocache.m
    public final synchronized long length() {
        try {
            if (this.aZn.aZD == -2147483648L) {
                OW();
            }
            if (this.aZn.aZD == -2147483648L) {
                OU();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.aZn.aZD;
    }

    @Override // com.kwad.sdk.core.videocache.m
    public final int read(byte[] bArr) {
        InputStream inputStream = this.aZp;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.aZn.url + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, 1024);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.aZn.url + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.aZn.url, e2);
        }
    }

    @Override // com.kwad.sdk.core.videocache.p
    public final String toString() {
        return "HttpUrlSource{sourceInfo='" + this.aZn + com.alipay.sdk.util.f.d;
    }

    public j(j jVar) {
        this.aZn = jVar.aZn;
        this.aYP = jVar.aYP;
        this.aYQ = jVar.aYQ;
    }
}
