package com.miui.zeus.mimo.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6727a;
    public final /* synthetic */ long b;
    public final /* synthetic */ f2 c;

    public h2(f2 f2Var, int i, long j) {
        this.c = f2Var;
        this.f6727a = i;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.a(this.f6727a, this.b)) {
            return;
        }
        f2 f2Var = this.c;
        f2Var.y = true;
        r3 r3Var = f2Var.g;
        if (r3Var != null) {
            r3Var.onGetReward();
        }
        this.c.a(this.f6727a);
    }
}
