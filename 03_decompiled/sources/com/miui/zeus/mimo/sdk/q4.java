package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.b5;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.t4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q4 implements b5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6845a;
    public final /* synthetic */ t4.b b;
    public final /* synthetic */ z4 c;
    public final /* synthetic */ List d;
    public final /* synthetic */ t4 e;

    public q4(t4 t4Var, MimoAdInfo mimoAdInfo, t4.b bVar, z4 z4Var, List list) {
        this.e = t4Var;
        this.f6845a = mimoAdInfo;
        this.b = bVar;
        this.c = z4Var;
        this.d = list;
    }

    @Override // com.miui.zeus.mimo.sdk.b5.b
    public void a(String str) {
        t4.b bVar;
        t4.a(this.e, this);
        if (this.e.c || !this.f6845a.B.equals(str) || (bVar = this.b) == null) {
            return;
        }
        ((l3) bVar).a(this.f6845a, new v6(MimoAdError.ERROR_3000));
    }

    @Override // com.miui.zeus.mimo.sdk.b5.b
    public void b(String str) {
        t4.a(this.e, this);
        if (this.e.c || !this.f6845a.B.equals(str)) {
            return;
        }
        t4.b bVar = this.b;
        if (bVar != null) {
            ((l3) bVar).f6786a.a();
        }
        this.c.getClass();
        this.e.a(this.d, this.f6845a.F0, this.c, (b5.b) null);
    }
}
