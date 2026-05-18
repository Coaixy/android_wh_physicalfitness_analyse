package com.opos.mobad.template.c;

import android.content.Context;
import com.opos.mobad.template.a;
import com.opos.mobad.template.i.v;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements d {
    @Override // com.opos.mobad.template.c.d
    public com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a, com.opos.mobad.d.a aVar2) {
        com.opos.mobad.template.a a2;
        if (i != 21) {
            if (i == 25) {
                a2 = v.b(context, i, aVar.a(context), a(i), aVar2);
            } else if (i != 56) {
                if (i == 59) {
                    a2 = com.opos.mobad.template.i.f.b(context, i, a(i), aVar2);
                } else if (i == 62) {
                    a2 = com.opos.mobad.template.i.f.c(context, i, a(i), aVar2);
                } else if (i == 68) {
                    a2 = com.opos.mobad.template.i.f.e(context, i, a(i), aVar2);
                } else if (i == 71) {
                    a2 = v.a(context, i, aVar.a(context), a(i), aVar2);
                } else {
                    if (i != 76) {
                        return null;
                    }
                    a2 = v.c(context, i, aVar.a(context), a(i), aVar2);
                }
            }
            a2.a(interfaceC0977a);
            return a2;
        }
        a2 = com.opos.mobad.template.i.f.a(context, i, a(i), aVar2);
        a2.a(interfaceC0977a);
        return a2;
    }

    private static final com.opos.mobad.template.i.j a(int i) {
        return i != 76 ? com.opos.mobad.template.i.j.NONE : com.opos.mobad.template.i.j.BREATH;
    }
}
