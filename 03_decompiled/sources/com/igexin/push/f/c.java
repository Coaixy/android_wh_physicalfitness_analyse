package com.igexin.push.f;

import com.igexin.push.core.e.c.AnonymousClass1;
import com.igexin.push.core.e.c.AnonymousClass2;
import com.igexin.push.g.k;
import com.igexin.sdk.main.FeedbackImpl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c implements com.igexin.push.f.b.c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6275a = "com.igexin.push.f.c";
    private static final long c = 3600000;
    private long b = 0;

    @Override // com.igexin.push.f.b.c
    public final void a(long j) {
        this.b = j;
    }

    @Override // com.igexin.push.f.b.c
    public final void b() {
        com.igexin.c.a.c.a.a("start cron-keep task", new Object[0]);
        FeedbackImpl.getInstance().clearFeedbackMessage();
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.c.a().new AnonymousClass2(), false, true);
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.c.a().new AnonymousClass1(), false, true);
        com.igexin.push.core.a.b.d();
        com.igexin.push.core.a.b.j();
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.f.c.1
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                k.h();
                k.i();
            }
        }, false, true);
    }

    @Override // com.igexin.push.f.b.c
    public final boolean d() {
        return System.currentTimeMillis() - this.b > 3600000;
    }
}
