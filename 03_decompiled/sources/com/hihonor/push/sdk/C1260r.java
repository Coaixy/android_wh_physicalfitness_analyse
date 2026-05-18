package com.hihonor.push.sdk;

import java.util.List;

/* renamed from: com.hihonor.push.sdk.r, reason: case insensitive filesystem */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class C1260r implements k0<List<HonorPushDataMsg>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HonorPushCallback f5200a;
    public final /* synthetic */ s b;

    public C1260r(s sVar, HonorPushCallback honorPushCallback) {
        this.b = sVar;
        this.f5200a = honorPushCallback;
    }

    @Override // com.hihonor.push.sdk.k0
    public void a(a1<List<HonorPushDataMsg>> a1Var) {
        if (!a1Var.e()) {
            s.a(this.b, this.f5200a, -1, a1Var.b().toString());
            return;
        }
        s sVar = this.b;
        HonorPushCallback honorPushCallback = this.f5200a;
        List<HonorPushDataMsg> c = a1Var.c();
        sVar.getClass();
        b1.a(new t(sVar, honorPushCallback, c));
    }
}
