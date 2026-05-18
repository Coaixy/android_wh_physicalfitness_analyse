package cn.fly.tools.network;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class HttpConnectionImpl23 implements HttpConnection {

    /* renamed from: a, reason: collision with root package name */
    private HttpURLConnection f1473a;

    public HttpConnectionImpl23(HttpURLConnection httpURLConnection) {
        this.f1473a = httpURLConnection;
    }

    @Override // cn.fly.tools.network.HttpConnection
    public InputStream getErrorStream() throws IOException {
        return this.f1473a.getErrorStream();
    }

    @Override // cn.fly.tools.network.HttpConnection
    public Map<String, List<String>> getHeaderFields() throws IOException {
        return this.f1473a.getHeaderFields();
    }

    @Override // cn.fly.tools.network.HttpConnection
    public InputStream getInputStream() throws IOException {
        return this.f1473a.getInputStream();
    }

    @Override // cn.fly.tools.network.HttpConnection
    public int getResponseCode() throws IOException {
        return this.f1473a.getResponseCode();
    }
}
