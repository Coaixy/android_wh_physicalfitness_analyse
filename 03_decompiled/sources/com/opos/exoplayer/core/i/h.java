package com.opos.exoplayer.core.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7833a;

    public synchronized boolean a() {
        if (this.f7833a) {
            return false;
        }
        this.f7833a = true;
        notifyAll();
        return true;
    }

    public synchronized boolean b() {
        boolean z;
        z = this.f7833a;
        this.f7833a = false;
        return z;
    }

    public synchronized void c() {
        while (!this.f7833a) {
            wait();
        }
    }
}
