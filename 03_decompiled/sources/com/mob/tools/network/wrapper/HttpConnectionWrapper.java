package com.mob.tools.network.wrapper;

import com.mob.tools.network.HttpConnection;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class HttpConnectionWrapper implements HttpConnection {

    /* renamed from: a, reason: collision with root package name */
    private final cn.fly.tools.network.HttpConnection f7060a;

    private HttpConnectionWrapper(cn.fly.tools.network.HttpConnection httpConnection) {
        this.f7060a = httpConnection;
    }

    public static HttpConnectionWrapper adapt(cn.fly.tools.network.HttpConnection httpConnection) {
        if (httpConnection == null) {
            return null;
        }
        return new HttpConnectionWrapper(httpConnection);
    }

    @Override // com.mob.tools.network.HttpConnection
    public InputStream getErrorStream() throws IOException {
        return this.f7060a.getErrorStream();
    }

    @Override // com.mob.tools.network.HttpConnection
    public Map<String, List<String>> getHeaderFields() throws IOException {
        return this.f7060a.getHeaderFields();
    }

    @Override // com.mob.tools.network.HttpConnection
    public InputStream getInputStream() throws IOException {
        return this.f7060a.getInputStream();
    }

    @Override // com.mob.tools.network.HttpConnection
    public int getResponseCode() throws IOException {
        return this.f7060a.getResponseCode();
    }
}
