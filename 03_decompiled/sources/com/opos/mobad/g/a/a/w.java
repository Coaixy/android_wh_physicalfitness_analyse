package com.opos.mobad.g.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w extends a {

    /* renamed from: a, reason: collision with root package name */
    private String f8278a;

    public w(String str, int i, long j) {
        super(str, j);
        this.f8278a = 3 == i ? "sdk_bidding" : "sdk_dsp";
    }

    @Override // com.opos.mobad.g.a.a.a
    public void a(String str, long j, String str2, int i, long j2, String str3, String str4) {
        com.opos.mobad.c.b.f().a(str, str2, i, j2, str3, this.f8278a, j, str4);
    }

    @Override // com.opos.mobad.g.a.a.a
    public void b(String str, long j, String str2, int i, long j2, String str3, String str4) {
        com.opos.mobad.c.b.f().b(str, str2, i, j2, str3, this.f8278a, j, str4);
    }
}
