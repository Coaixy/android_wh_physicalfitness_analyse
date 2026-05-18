package com.mob.tools.network.wrapper;

import cn.fly.tools.network.HttpConnection;
import cn.fly.tools.network.HttpResponseCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements HttpResponseCallback {

    /* renamed from: a, reason: collision with root package name */
    private final com.mob.tools.network.HttpResponseCallback f7063a;

    private b(com.mob.tools.network.HttpResponseCallback httpResponseCallback) {
        this.f7063a = httpResponseCallback;
    }

    public static b a(com.mob.tools.network.HttpResponseCallback httpResponseCallback) {
        if (httpResponseCallback == null) {
            return null;
        }
        return new b(httpResponseCallback);
    }

    @Override // cn.fly.tools.network.HttpResponseCallback
    public void onResponse(HttpConnection httpConnection) throws Throwable {
        this.f7063a.onResponse(HttpConnectionWrapper.adapt(httpConnection));
    }
}
