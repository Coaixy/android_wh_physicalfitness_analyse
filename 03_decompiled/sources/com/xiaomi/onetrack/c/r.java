package com.xiaomi.onetrack.c;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f11949a;

    public r(p pVar) {
        this.f11949a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        atomicBoolean = this.f11949a.i;
        if (atomicBoolean.get()) {
            com.xiaomi.onetrack.b.e.b();
        }
        atomicBoolean2 = this.f11949a.i;
        atomicBoolean2.set(true);
    }
}
