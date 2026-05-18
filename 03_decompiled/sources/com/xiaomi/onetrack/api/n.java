package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.Configuration;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11904a;

    public n(m mVar) {
        this.f11904a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar;
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        Configuration configuration4;
        Configuration configuration5;
        try {
            c a2 = c.a();
            jVar = this.f11904a.b;
            a2.a(jVar);
            com.xiaomi.onetrack.b.a a3 = com.xiaomi.onetrack.b.a.a();
            configuration = this.f11904a.f;
            a3.a(configuration.getAppId());
            configuration2 = this.f11904a.f;
            if (com.xiaomi.onetrack.util.z.b(configuration2.getAdEventAppId())) {
                c.a().c();
                com.xiaomi.onetrack.b.a a4 = com.xiaomi.onetrack.b.a.a();
                configuration5 = this.f11904a.f;
                a4.a(configuration5.getAdEventAppId());
            }
            if (com.xiaomi.onetrack.util.aa.B() == 0) {
                com.xiaomi.onetrack.util.aa.n(System.currentTimeMillis());
            }
            configuration3 = this.f11904a.f;
            if (!TextUtils.isEmpty(configuration3.getInstanceId())) {
                com.xiaomi.onetrack.util.o a5 = com.xiaomi.onetrack.util.o.a();
                configuration4 = this.f11904a.f;
                a5.a(configuration4.getInstanceId());
            }
            this.f11904a.m();
            com.xiaomi.onetrack.util.d.a();
            com.xiaomi.onetrack.c.i.c(false);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{43, 93, 82, 49, 67, 81, 2, 14, 123, 93, 71}, "d37e10"), ijiami_1011.s.s.s.d(new byte[]{13, 12, 81, 71, 68, 100, 14, Ascii.ETB, 89, 85, 69, 35, Ascii.FS, 7, 91, 70, 16, 92, 19, 69, 87, 72, 82, 5, 17, Ascii.SYN, 93, 19, 16, 91, 19, 10, 69, 81, 85, 10, 1, 88}, "db83d3") + th.getMessage());
        }
    }
}
