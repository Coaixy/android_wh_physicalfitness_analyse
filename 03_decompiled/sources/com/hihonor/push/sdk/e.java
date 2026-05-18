package com.hihonor.push.sdk;

import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f5174a;
    public final /* synthetic */ l b;

    public e(l lVar, v vVar) {
        this.b = lVar;
        this.f5174a = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.b) {
            return;
        }
        this.b.b = true;
        this.b.getClass();
        this.b.f5189a = new WeakReference<>(this.f5174a.f5209a);
        this.b.c = this.f5174a.b;
        this.b.d = new s(this.f5174a.f5209a);
        if (this.b.c) {
            l lVar = this.b;
            lVar.a(new f(lVar, null, true), (HonorPushCallback<?>) null);
        }
    }
}
