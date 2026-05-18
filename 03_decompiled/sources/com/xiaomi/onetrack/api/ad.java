package com.xiaomi.onetrack.api;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ad implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11873a;

    public ad(m mVar) {
        this.f11873a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar;
        jVar = this.f11873a.b;
        com.xiaomi.onetrack.c.i.a(jVar);
    }
}
