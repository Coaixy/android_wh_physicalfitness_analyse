package com.tianmu.f.a;

import com.tianmu.f.a.b;
import com.tianmu.http.constant.HttpConstant;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b<T extends b> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.http.constant.a f11124a = c();
    private Map<String, String> b;

    private com.tianmu.http.constant.a c() {
        return new com.tianmu.http.constant.a(HttpConstant.DEFAULT_CONTENT_TYPE, "application/json", "UTF-8", 5000L, 5000L, false);
    }

    public T a(long j) {
        this.f11124a.a(j);
        return this;
    }

    public T b(long j) {
        this.f11124a.b(j);
        return this;
    }

    public T a(Map<String, String> map) {
        this.b = map;
        return this;
    }

    public com.tianmu.http.constant.a b() {
        return this.f11124a;
    }

    public Map<String, String> a() {
        return this.b;
    }

    public void a(HostnameVerifier hostnameVerifier) {
        this.f11124a.a(hostnameVerifier);
    }

    public void a(SSLSocketFactory sSLSocketFactory) {
        this.f11124a.a(sSLSocketFactory);
    }
}
