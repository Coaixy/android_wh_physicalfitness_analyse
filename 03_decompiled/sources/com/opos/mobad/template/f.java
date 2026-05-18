package com.opos.mobad.template;

import android.content.Context;
import com.opos.mobad.template.a;
import com.opos.mobad.template.c.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.d.a f8915a;
    private j b;

    public f(j jVar, com.opos.mobad.d.a aVar) {
        this.f8915a = aVar;
        this.b = jVar;
    }

    public final a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.d.a aVar2;
        j jVar = this.b;
        if (jVar == null || (aVar2 = this.f8915a) == null) {
            return null;
        }
        return jVar.a(context, i, aVar, interfaceC0977a, aVar2);
    }
}
