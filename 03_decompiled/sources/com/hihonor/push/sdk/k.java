package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HonorPushCallback f5188a;
    public final /* synthetic */ l b;

    public k(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.f5188a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        HonorPushCallback honorPushCallback = this.f5188a;
        sVar.getClass();
        if (honorPushCallback == null) {
            return;
        }
        a1 a2 = b.a(new p0(sVar.f5202a));
        C1260r c1260r = new C1260r(sVar, honorPushCallback);
        a2.getClass();
        a2.a(new t0(o0.c.f5195a, c1260r));
    }
}
