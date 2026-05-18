package com.vivo.push.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class w extends t {

    /* renamed from: a, reason: collision with root package name */
    private String f11624a;
    private long b;

    public w(int i) {
        super(i);
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT", this.f11624a);
        dVar.a("notify_id", this.b);
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.f11624a = dVar.a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT");
        this.b = dVar.b("notify_id", -1L);
    }

    public final long h() {
        return this.b;
    }

    public final String k() {
        return this.f11624a;
    }
}
