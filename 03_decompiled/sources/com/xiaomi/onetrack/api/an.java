package com.xiaomi.onetrack.api;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class an implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11883a;
    public final /* synthetic */ am b;

    public an(am amVar, int i) {
        this.b = amVar;
        this.f11883a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.i.b() && this.f11883a == 2) {
            com.xiaomi.onetrack.c.s.a().a(0, true);
            com.xiaomi.onetrack.c.s.a().a(1, true);
            com.xiaomi.onetrack.a.c.b.a().b();
        }
    }
}
