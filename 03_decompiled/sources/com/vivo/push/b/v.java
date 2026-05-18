package com.vivo.push.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class v extends w {

    /* renamed from: a, reason: collision with root package name */
    private long f11623a;
    private int b;

    public v() {
        super(20);
        this.f11623a = -1L;
    }

    @Override // com.vivo.push.b.w, com.vivo.push.b.t, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("undo_msg_v1", this.f11623a);
        dVar.a("undo_msg_type_v1", this.b);
    }

    @Override // com.vivo.push.b.w, com.vivo.push.b.t, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.f11623a = dVar.b("undo_msg_v1", this.f11623a);
        this.b = dVar.b("undo_msg_type_v1", 0);
    }

    public final long e() {
        return this.f11623a;
    }

    public final String f() {
        long j = this.f11623a;
        if (j != -1) {
            return String.valueOf(j);
        }
        return null;
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public final String toString() {
        return "OnUndoMsgCommand";
    }
}
