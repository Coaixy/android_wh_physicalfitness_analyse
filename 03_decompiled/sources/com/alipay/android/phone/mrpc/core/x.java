package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    private g f2326a;
    private z b = new z(this);

    public x(g gVar) {
        this.f2326a = gVar;
    }

    public final g a() {
        return this.f2326a;
    }

    public final <T> T a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new y(this.f2326a, cls, this.b));
    }
}
