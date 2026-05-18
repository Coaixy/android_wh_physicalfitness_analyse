package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HonorPushCallback f5184a;
    public final /* synthetic */ l b;

    public i(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.f5184a = honorPushCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        sVar.a(new p(sVar), this.f5184a);
    }
}
