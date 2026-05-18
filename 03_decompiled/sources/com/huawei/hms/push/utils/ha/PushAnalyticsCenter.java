package com.huawei.hms.push.utils.ha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class PushAnalyticsCenter {

    /* renamed from: a, reason: collision with root package name */
    private PushBaseAnalytics f5669a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static PushAnalyticsCenter f5670a = new PushAnalyticsCenter();
    }

    public static PushAnalyticsCenter getInstance() {
        return a.f5670a;
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.f5669a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.f5669a = pushBaseAnalytics;
    }
}
