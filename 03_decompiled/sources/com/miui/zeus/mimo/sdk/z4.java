package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class z4 {

    /* renamed from: a, reason: collision with root package name */
    public String f7000a;
    public boolean b = true;
    public n3 c;

    public static z4 a(MimoAdInfo mimoAdInfo) {
        z4 z4Var = new z4();
        if (mimoAdInfo != null) {
            z4Var.f7000a = mimoAdInfo.u;
            z4Var.b = mimoAdInfo.F0;
            z4Var.c = mimoAdInfo.e0;
        }
        return z4Var;
    }
}
