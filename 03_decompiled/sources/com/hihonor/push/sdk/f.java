package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HonorPushCallback f5176a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l c;

    public f(l lVar, HonorPushCallback honorPushCallback, boolean z) {
        this.c = lVar;
        this.f5176a = honorPushCallback;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.c.d;
        sVar.a(new m(sVar, this.b), this.f5176a);
    }
}
