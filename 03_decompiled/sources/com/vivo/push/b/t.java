package com.vivo.push.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t extends com.vivo.push.v {

    /* renamed from: a, reason: collision with root package name */
    private String f11621a;
    private int b;

    public t(int i) {
        super(i);
        this.f11621a = null;
        this.b = 0;
    }

    @Override // com.vivo.push.v
    public void c(com.vivo.push.d dVar) {
        dVar.a("req_id", this.f11621a);
        dVar.a("status_msg_code", this.b);
    }

    @Override // com.vivo.push.v
    public void d(com.vivo.push.d dVar) {
        this.f11621a = dVar.a("req_id");
        this.b = dVar.b("status_msg_code", this.b);
    }

    public final String i() {
        return this.f11621a;
    }

    public final int j() {
        return this.b;
    }

    @Override // com.vivo.push.v
    public String toString() {
        return "OnReceiveCommand";
    }
}
