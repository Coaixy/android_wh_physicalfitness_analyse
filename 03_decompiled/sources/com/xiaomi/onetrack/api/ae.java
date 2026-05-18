package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ae implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11874a;
    public final /* synthetic */ m b;

    public ae(m mVar, boolean z) {
        this.b = mVar;
        this.f11874a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.util.v vVar;
        Configuration configuration;
        vVar = this.b.i;
        vVar.a(this.f11874a);
        configuration = this.b.f;
        com.xiaomi.onetrack.util.aa.a(com.xiaomi.onetrack.util.r.a(configuration), this.f11874a);
    }
}
