package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class x implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11914a;

    public x(m mVar) {
        this.f11914a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        configuration = this.f11914a.f;
        com.xiaomi.onetrack.util.k.b(com.xiaomi.onetrack.util.r.a(configuration));
    }
}
