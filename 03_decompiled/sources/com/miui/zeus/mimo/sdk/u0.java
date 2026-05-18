package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.j7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class u0 implements j7.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j7 f6895a;
    public final /* synthetic */ t0 b;

    public u0(t0 t0Var, j7 j7Var) {
        this.b = t0Var;
        this.f6895a = j7Var;
    }

    @Override // com.miui.zeus.mimo.sdk.j7.d
    public void a(ClickAreaType clickAreaType, i6 i6Var) {
        t0 t0Var = this.b;
        int i = t0.h;
        t0Var.mViewEventInfo = i6Var;
        t0Var.onClick(this.f6895a, clickAreaType);
    }
}
