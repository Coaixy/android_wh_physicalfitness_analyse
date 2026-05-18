package com.mob.tools.network.wrapper;

import cn.fly.tools.network.RawNetworkCallback;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c implements RawNetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    private final com.mob.tools.network.RawNetworkCallback f7064a;

    private c(com.mob.tools.network.RawNetworkCallback rawNetworkCallback) {
        this.f7064a = rawNetworkCallback;
    }

    public static c a(com.mob.tools.network.RawNetworkCallback rawNetworkCallback) {
        if (rawNetworkCallback == null) {
            return null;
        }
        return new c(rawNetworkCallback);
    }

    @Override // cn.fly.tools.network.RawNetworkCallback
    public void onResponse(InputStream inputStream) throws Throwable {
        this.f7064a.onResponse(inputStream);
    }
}
