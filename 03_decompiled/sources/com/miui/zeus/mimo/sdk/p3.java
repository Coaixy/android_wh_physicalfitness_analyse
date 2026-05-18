package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class p3 {

    /* renamed from: a, reason: collision with root package name */
    public p3 f6831a;

    public void a() {
        p3 p3Var = this.f6831a;
        if (p3Var != null) {
            p3Var.a();
        }
    }

    public abstract void a(MimoAdInfo mimoAdInfo, ClickAreaType clickAreaType, q3 q3Var, boolean z);

    public void a(p3 p3Var) {
        this.f6831a = p3Var;
    }
}
