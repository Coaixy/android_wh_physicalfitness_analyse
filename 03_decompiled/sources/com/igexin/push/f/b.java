package com.igexin.push.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class b {
    private static final String c = "ExtensionTask";

    /* renamed from: a, reason: collision with root package name */
    protected long f6269a = 0;
    protected long b = 0;

    private void a(long j) {
        this.f6269a = j;
    }

    private boolean b() {
        System.currentTimeMillis();
        return System.currentTimeMillis() - this.f6269a > this.b;
    }

    public abstract void a();
}
