package com.igexin.push.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class f implements com.igexin.push.f.b.c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6280a = "SilentTask";
    private static f b;
    private boolean c = com.igexin.push.g.c.a(System.currentTimeMillis());

    private f() {
    }

    public static f a() {
        if (b == null) {
            b = new f();
        }
        return b;
    }

    @Override // com.igexin.push.f.b.c
    public final void b() {
        c();
    }

    public final void c() {
        boolean z = this.c;
        boolean a2 = com.igexin.push.g.c.a(System.currentTimeMillis());
        this.c = a2;
        if (!z || a2) {
            return;
        }
        com.igexin.c.a.c.a.b(f6280a, "out silence time");
        a.a().a(false);
    }

    @Override // com.igexin.push.f.b.c
    public final boolean d() {
        return com.igexin.push.config.d.c != 0;
    }

    @Override // com.igexin.push.f.b.c
    public final void a(long j) {
    }
}
