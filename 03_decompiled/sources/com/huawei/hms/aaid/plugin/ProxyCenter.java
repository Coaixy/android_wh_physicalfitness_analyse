package com.huawei.hms.aaid.plugin;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ProxyCenter {
    private PushProxy proxy;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static ProxyCenter f5294a = new ProxyCenter();
    }

    private static ProxyCenter getInstance() {
        return a.f5294a;
    }

    public static PushProxy getProxy() {
        return getInstance().proxy;
    }

    public static void register(PushProxy pushProxy) {
        getInstance().proxy = pushProxy;
    }
}
