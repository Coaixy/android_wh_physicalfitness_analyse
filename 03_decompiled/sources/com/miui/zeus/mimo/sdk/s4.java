package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.b5;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.t4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s4 implements b5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f6867a;
    public final /* synthetic */ int b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ t4.b d;
    public final /* synthetic */ MimoAdInfo e;
    public final /* synthetic */ z4 f;
    public final /* synthetic */ AtomicInteger g;
    public final /* synthetic */ t4 h;

    public s4(t4 t4Var, List list, int i, AtomicInteger atomicInteger, t4.b bVar, MimoAdInfo mimoAdInfo, z4 z4Var, AtomicInteger atomicInteger2) {
        this.h = t4Var;
        this.f6867a = list;
        this.b = i;
        this.c = atomicInteger;
        this.d = bVar;
        this.e = mimoAdInfo;
        this.f = z4Var;
        this.g = atomicInteger2;
    }

    @Override // com.miui.zeus.mimo.sdk.b5.b
    public void a(String str) {
        if (this.h.c || !this.f6867a.contains(str)) {
            return;
        }
        if (this.b == 1 || this.g.incrementAndGet() == this.b - 1) {
            t4.a(this.h, this);
            t4.b bVar = this.d;
            if (bVar != null) {
                ((l3) bVar).a(this.e, new v6(MimoAdError.ERROR_3000));
            }
        }
    }

    @Override // com.miui.zeus.mimo.sdk.b5.b
    public void b(String str) {
        if (this.h.c || !this.f6867a.contains(str)) {
            return;
        }
        if (this.b == 1 || this.c.incrementAndGet() == 2) {
            t4.a(this.h, this);
            t4.b bVar = this.d;
            if (bVar != null) {
                ((l3) bVar).f6786a.a();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.e.A);
            this.h.a(arrayList, this.e.F0, this.f, (b5.b) null);
        }
    }
}
