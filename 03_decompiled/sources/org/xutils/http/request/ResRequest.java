package org.xutils.http.request;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class ResRequest extends UriRequest {
    private static long lastModifiedTime;
    protected long contentLength;
    protected InputStream inputStream;

    public ResRequest(RequestParams requestParams, Type type) throws Throwable {
        super(requestParams, type);
        this.contentLength = 0L;
    }

    private int getResId() {
        String replace = this.queryUrl.substring(4).replace("/", "");
        int parseInt = TextUtils.isDigitsOnly(replace) ? Integer.parseInt(replace) : 0;
        if (parseInt > 0) {
            return parseInt;
        }
        throw new IllegalArgumentException("resId not found in url:" + this.queryUrl);
    }

    @Override // org.xutils.http.request.UriRequest
    public void clearCacheHeader() {
    }

    @Override // org.xutils.http.request.UriRequest, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOUtil.closeQuietly(this.inputStream);
        this.inputStream = null;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getCacheKey() {
        return this.queryUrl;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getContentLength() {
        try {
            getInputStream();
            return this.contentLength;
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            return -1L;
        }
    }

    @Override // org.xutils.http.request.UriRequest
    public String getETag() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getExpiration() {
        return Long.MAX_VALUE;
    }

    @Override // org.xutils.http.request.UriRequest
    public long getHeaderFieldDate(String str, long j) {
        return j;
    }

    @Override // org.xutils.http.request.UriRequest
    public InputStream getInputStream() throws IOException {
        if (this.inputStream == null) {
            this.inputStream = this.params.getContext().getResources().openRawResource(getResId());
            this.contentLength = r0.available();
        }
        return this.inputStream;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (0 != 0) goto L22;
     */
    @Override // org.xutils.http.request.UriRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getLastModified() {
        /*
            r6 = this;
            long r0 = org.xutils.http.request.ResRequest.lastModifiedTime
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L51
            org.xutils.http.RequestParams r0 = r6.params     // Catch: java.lang.Throwable -> L26
            android.content.Context r0 = r0.getContext()     // Catch: java.lang.Throwable -> L26
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()     // Catch: java.lang.Throwable -> L26
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r0.sourceDir     // Catch: java.lang.Throwable -> L26
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L26
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L28
            long r0 = r1.lastModified()     // Catch: java.lang.Throwable -> L26
            org.xutils.http.request.ResRequest.lastModifiedTime = r0     // Catch: java.lang.Throwable -> L26
            goto L28
        L26:
            r0 = move-exception
            goto L35
        L28:
            long r0 = org.xutils.http.request.ResRequest.lastModifiedTime
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L51
        L2e:
            long r0 = java.lang.System.currentTimeMillis()
            org.xutils.http.request.ResRequest.lastModifiedTime = r0
            goto L51
        L35:
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L43
            org.xutils.common.util.LogUtil.w(r1, r0)     // Catch: java.lang.Throwable -> L43
            org.xutils.http.request.ResRequest.lastModifiedTime = r2     // Catch: java.lang.Throwable -> L43
            int r0 = (r2 > r2 ? 1 : (r2 == r2 ? 0 : -1))
            if (r0 != 0) goto L51
            goto L2e
        L43:
            r0 = move-exception
            long r4 = org.xutils.http.request.ResRequest.lastModifiedTime
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L50
            long r1 = java.lang.System.currentTimeMillis()
            org.xutils.http.request.ResRequest.lastModifiedTime = r1
        L50:
            throw r0
        L51:
            long r0 = org.xutils.http.request.ResRequest.lastModifiedTime
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.http.request.ResRequest.getLastModified():long");
    }

    @Override // org.xutils.http.request.UriRequest
    public int getResponseCode() throws IOException {
        return getInputStream() != null ? 200 : 404;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getResponseHeader(String str) {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public Map<String, List<String>> getResponseHeaders() {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public String getResponseMessage() throws IOException {
        return null;
    }

    @Override // org.xutils.http.request.UriRequest
    public boolean isLoading() {
        return true;
    }

    @Override // org.xutils.http.request.UriRequest
    public Object loadResult() throws Throwable {
        return this.loader.load(this);
    }

    @Override // org.xutils.http.request.UriRequest
    public Object loadResultFromCache() throws Throwable {
        Date lastModify;
        DiskCacheEntity diskCacheEntity = LruDiskCache.getDiskCache(this.params.getCacheDirName()).setMaxSize(this.params.getCacheSize()).get(getCacheKey());
        if (diskCacheEntity == null || (lastModify = diskCacheEntity.getLastModify()) == null || lastModify.getTime() < getLastModified()) {
            return null;
        }
        return this.loader.loadFromCache(diskCacheEntity);
    }

    @Override // org.xutils.http.request.UriRequest
    public void sendRequest() throws Throwable {
    }
}
