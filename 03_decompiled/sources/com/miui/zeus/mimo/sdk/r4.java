package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.b5;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.t4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r4 implements b5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6852a;
    public final /* synthetic */ t4.b b;
    public final /* synthetic */ t4 c;

    public r4(t4 t4Var, MimoAdInfo mimoAdInfo, t4.b bVar) {
        this.c = t4Var;
        this.f6852a = mimoAdInfo;
        this.b = bVar;
    }

    @Override // com.miui.zeus.mimo.sdk.b5.b
    public void a(String str) {
        t4.b bVar;
        t4.a(this.c, this);
        if (this.c.c || !this.f6852a.A.equals(str) || (bVar = this.b) == null) {
            return;
        }
        ((l3) bVar).a(this.f6852a, new v6(MimoAdError.ERROR_3000));
    }

    @Override // com.miui.zeus.mimo.sdk.b5.b
    public void b(String str) {
        t4.b bVar;
        t4.a(this.c, this);
        if (this.c.c || !this.f6852a.A.equals(str) || (bVar = this.b) == null) {
            return;
        }
        ((l3) bVar).f6786a.a();
    }
}
