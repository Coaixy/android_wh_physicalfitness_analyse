package com.yfanads.android.adx.newplayer.videocache;

import android.text.TextUtils;
import android.util.Log;
import com.alipay.sdk.util.f;
import com.yfanads.android.adx.newplayer.videocache.headers.EmptyHeadersInjector;
import com.yfanads.android.adx.newplayer.videocache.headers.HeaderInjector;
import com.yfanads.android.adx.newplayer.videocache.sourcestorage.SourceInfoStorage;
import com.yfanads.android.adx.newplayer.videocache.sourcestorage.SourceInfoStorageFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class HttpUrlSource implements Source {
    private static final int MAX_REDIRECTS = 5;
    private HttpURLConnection connection;
    private final HeaderInjector headerInjector;
    private InputStream inputStream;
    private SourceInfo sourceInfo;
    private final SourceInfoStorage sourceInfoStorage;

    public HttpUrlSource(HttpUrlSource httpUrlSource) {
        this.sourceInfo = httpUrlSource.sourceInfo;
        this.sourceInfoStorage = httpUrlSource.sourceInfoStorage;
        this.headerInjector = httpUrlSource.headerInjector;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void fetchContentInfo() {
        /*
            r10 = this;
            java.lang.String r0 = "Source info fetched: "
            java.lang.String r1 = "Error fetching info from "
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Read content info from "
            r2.<init>(r3)
            com.yfanads.android.adx.newplayer.videocache.SourceInfo r3 = r10.sourceInfo
            java.lang.String r3 = r3.url
            r2.append(r3)
            r2 = 0
            r4 = 10000(0x2710, float:1.4013E-41)
            r5 = 0
            java.net.HttpURLConnection r2 = r10.openConnection(r2, r4)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L57
            long r3 = r10.getContentLength(r2)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            java.lang.String r6 = r2.getContentType()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            java.io.InputStream r5 = r2.getInputStream()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            com.yfanads.android.adx.newplayer.videocache.SourceInfo r7 = new com.yfanads.android.adx.newplayer.videocache.SourceInfo     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            com.yfanads.android.adx.newplayer.videocache.SourceInfo r8 = r10.sourceInfo     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            java.lang.String r8 = r8.url     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            r7.<init>(r8, r3, r6)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            r10.sourceInfo = r7     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            com.yfanads.android.adx.newplayer.videocache.sourcestorage.SourceInfoStorage r3 = r10.sourceInfoStorage     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            java.lang.String r4 = r7.url     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            r3.put(r4, r7)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            com.yfanads.android.adx.newplayer.videocache.SourceInfo r0 = r10.sourceInfo     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            r3.append(r0)     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4f
            com.yfanads.android.adx.newplayer.videocache.ProxyCacheUtils.close(r5)
            r2.disconnect()
            goto L76
        L4a:
            r0 = move-exception
            r9 = r5
            r5 = r2
            r2 = r9
            goto L78
        L4f:
            r0 = move-exception
            r9 = r5
            r5 = r2
            r2 = r9
            goto L59
        L54:
            r0 = move-exception
            r2 = r5
            goto L78
        L57:
            r0 = move-exception
            r2 = r5
        L59:
            java.lang.String r3 = "HttpUrlSource"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L77
            com.yfanads.android.adx.newplayer.videocache.SourceInfo r1 = r10.sourceInfo     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = r1.url     // Catch: java.lang.Throwable -> L77
            r4.append(r1)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L77
            android.util.Log.e(r3, r1, r0)     // Catch: java.lang.Throwable -> L77
            com.yfanads.android.adx.newplayer.videocache.ProxyCacheUtils.close(r2)
            if (r5 == 0) goto L76
            r5.disconnect()
        L76:
            return
        L77:
            r0 = move-exception
        L78:
            com.yfanads.android.adx.newplayer.videocache.ProxyCacheUtils.close(r2)
            if (r5 == 0) goto L80
            r5.disconnect()
        L80:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.newplayer.videocache.HttpUrlSource.fetchContentInfo():void");
    }

    private long getContentLength(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    private void injectCustomHeaders(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.headerInjector.addHeaders(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    private HttpURLConnection openConnection(long j, int i) {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String str2 = this.sourceInfo.url;
        int i2 = 0;
        do {
            StringBuilder sb = new StringBuilder("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            injectCustomHeaders(httpURLConnection, str2);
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
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    private long readSourceAvailableBytes(HttpURLConnection httpURLConnection, long j, int i) {
        long contentLength = getContentLength(httpURLConnection);
        return i == 200 ? contentLength : i == 206 ? contentLength + j : this.sourceInfo.length;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public void close() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                Log.e("HttpUrlSource", "Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public synchronized String getMime() {
        try {
            if (TextUtils.isEmpty(this.sourceInfo.mime)) {
                fetchContentInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.sourceInfo.mime;
    }

    public String getUrl() {
        return this.sourceInfo.url;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public synchronized long length() {
        try {
            if (this.sourceInfo.length == -2147483648L) {
                fetchContentInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.sourceInfo.length;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public void open(long j) {
        try {
            HttpURLConnection openConnection = openConnection(j, -1);
            this.connection = openConnection;
            String contentType = openConnection.getContentType();
            this.inputStream = new BufferedInputStream(this.connection.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.connection;
            SourceInfo sourceInfo = new SourceInfo(this.sourceInfo.url, readSourceAvailableBytes(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.sourceInfo = sourceInfo;
            this.sourceInfoStorage.put(sourceInfo.url, sourceInfo);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.sourceInfo.url + " with offset " + j, e);
        }
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public int read(byte[] bArr) {
        InputStream inputStream = this.inputStream;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.sourceInfo.url + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url, e2);
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.sourceInfo + f.d;
    }

    public HttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.newEmptySourceInfoStorage());
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage) {
        this(str, sourceInfoStorage, new EmptyHeadersInjector());
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage, HeaderInjector headerInjector) {
        this.sourceInfoStorage = (SourceInfoStorage) Preconditions.checkNotNull(sourceInfoStorage);
        this.headerInjector = (HeaderInjector) Preconditions.checkNotNull(headerInjector);
        SourceInfo sourceInfo = sourceInfoStorage.get(str);
        this.sourceInfo = sourceInfo == null ? new SourceInfo(str, -2147483648L, ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo;
    }
}
