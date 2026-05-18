package com.xiaomi.onetrack.api;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Thread f11902a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ k c;

    public l(k kVar, Thread thread, Throwable th) {
        this.c = kVar;
        this.f11902a = thread;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.a(this.f11902a, this.b);
    }
}
